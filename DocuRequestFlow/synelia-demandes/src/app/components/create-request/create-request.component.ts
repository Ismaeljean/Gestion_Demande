import { Component, OnInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatProgressBarModule } from '@angular/material/progress-bar';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { ErrorStateMatcher } from '@angular/material/core';
import { Observable, Subject, combineLatest } from 'rxjs';
import { takeUntil, switchMap } from 'rxjs/operators';
import { TypeDocument, ChampFormulaire, TypeChamp, Demande, DemandeDto, ValeurChamp, PieceJointe, StatutDemande, PieceRequise } from '../../models';
import { User } from '../../models/user.model';
import { TypeDocumentService, DemandeService, AuthService } from '../../services';

// Classe pour gérer les erreurs de validation des champs de date
class DateErrorStateMatcher implements ErrorStateMatcher {
    isErrorState(control: any, form: any): boolean {
        // Ne pas afficher d'erreur pour les champs de date sauf si c'est vraiment nécessaire
        return false;
    }
}

@Component({
    selector: 'app-create-request',
    standalone: true,
    imports: [
        CommonModule,
        ReactiveFormsModule,
        MatCardModule,
        MatButtonModule,
        MatIconModule,
        MatFormFieldModule,
        MatInputModule,
        MatSelectModule,
        MatDatepickerModule,
        MatNativeDateModule,
        MatProgressBarModule,
        MatCheckboxModule
    ],
    template: `
        <div class="container" *ngIf="typeDocument">
            <div class="header">
                <button mat-icon-button (click)="goBack()">
                    <mat-icon>arrow_back</mat-icon>
                </button>
                <div class="header-content">
                    <h1>{{typeDocument.libelle}}</h1>
                    <p>{{typeDocument.description}}</p>
                </div>
            </div>

            <div class="form-container">
                <form [formGroup]="demandeForm" (ngSubmit)="onSubmit()">
                    <!-- Formulaire dynamique -->
                    <mat-card class="form-section">
                        <mat-card-header>
                            <mat-card-title>{{isEditMode ? 'Modifier le brouillon' : 'Informations requises'}}</mat-card-title>
                            <mat-card-subtitle *ngIf="isEditMode">Modifiez les informations et soumettez votre demande</mat-card-subtitle>
                        </mat-card-header>
                        <mat-card-content>

                            <!-- Commentaire demandeur (champ libre) -->
                            <mat-form-field appearance="outline" class="full-width" style="width:100%; margin-bottom:16px;">
                                <mat-label>Commentaire</mat-label>
                                <textarea matInput rows="3" formControlName="commentaireDemandeur" placeholder="Commentaires supplémentaires...">
                                </textarea>
                            </mat-form-field>

                            <div class="form-fields">
                                <div *ngFor="let champ of typeDocument.champsFormulaire ?? []" class="form-field">
                                    <!-- Champ texte -->
                                    <mat-form-field *ngIf="champ.typeChamp === TypeChamp.TEXTE" appearance="outline">
                                        <mat-label>{{champ.nom}}</mat-label>
                                        <input matInput 
                                               [formControlName]="champ.nom"
                                               [placeholder]="'Saisissez ' + champ.nom.toLowerCase()">
                                        <mat-icon matSuffix *ngIf="champ.obligatoire" class="required-icon" style="color: red;">star</mat-icon>
                                        <mat-error *ngIf="demandeForm.get(champ.nom)?.errors?.['required']">
                                            Ce champ est obligatoire
                                        </mat-error>
                                        <mat-error *ngIf="demandeForm.get(champ.nom)?.errors?.['pattern']">
                                            Format invalide
                                        </mat-error>
                                    </mat-form-field>

                                    <!-- Champ nombre -->
                                    <mat-form-field *ngIf="champ.typeChamp === TypeChamp.NOMBRE" appearance="outline">
                                        <mat-label>{{champ.nom}}</mat-label>
                                        <input matInput 
                                               type="number"
                                               [formControlName]="champ.nom"
                                               [min]="champ.min ?? 0"
                                               [max]="champ.max ?? 999999">
                                        <mat-icon matSuffix *ngIf="champ.obligatoire" class="required-icon" style="color: red;">star</mat-icon>
                                        <mat-error *ngIf="demandeForm.get(champ.nom)?.errors?.['required']">
                                            Ce champ est obligatoire
                                        </mat-error>
                                        <mat-error *ngIf="demandeForm.get(champ.nom)?.errors?.['min']">
                                            Valeur minimale : {{champ.min ?? 'N/A'}}
                                        </mat-error>
                                        <mat-error *ngIf="demandeForm.get(champ.nom)?.errors?.['max']">
                                            Valeur maximale : {{champ.max ?? 'N/A'}}
                                        </mat-error>
                                    </mat-form-field>

                                    <!-- Champ date -->
                                    <mat-form-field *ngIf="champ.typeChamp === TypeChamp.DATE" appearance="outline">
                                        <mat-label>{{champ.nom}}</mat-label>
                                        <input matInput 
                                               [matDatepicker]="picker" 
                                               [formControlName]="champ.nom"
                                               [matDatepickerFilter]="dateFilter"
                                               [errorStateMatcher]="dateErrorStateMatcher">
                                        <mat-datepicker-toggle matSuffix [for]="picker"></mat-datepicker-toggle>
                                        <mat-datepicker #picker></mat-datepicker>
                                        <mat-icon matSuffix *ngIf="champ.obligatoire" class="required-icon" style="color: red;">star</mat-icon>
                                        <mat-error *ngIf="demandeForm.get(champ.nom)?.errors?.['required']">
                                            Ce champ est obligatoire
                                        </mat-error>
                                    </mat-form-field>

                    <!-- Champ select -->
                    <mat-form-field *ngIf="isSelectField(champ)" appearance="outline">
                        <mat-label>{{champ.nom}}</mat-label>
                        <mat-select [formControlName]="champ.nom">
                            <mat-option *ngFor="let option of getOptionsForTemplate(champ)" [value]="option">
                                {{option}}
                            </mat-option>
                        </mat-select>
                        <mat-icon matSuffix *ngIf="champ.obligatoire" class="required-icon" style="color: red;">star</mat-icon>
                        <mat-error *ngIf="demandeForm.get(champ.nom)?.errors?.['required']">
                            Ce champ est obligatoire
                        </mat-error>
                    </mat-form-field>

                                    <!-- Champ checkbox -->
                                    <mat-checkbox *ngIf="champ.typeChamp === TypeChamp.CHECKBOX" [formControlName]="champ.nom">
                                        {{champ.nom}}
                                        <mat-icon *ngIf="champ.obligatoire" class="required-icon" style="color: red;">star</mat-icon>
                                    </mat-checkbox>

                                    <!-- Champ email -->
                                    <mat-form-field *ngIf="champ.typeChamp === TypeChamp.EMAIL" appearance="outline">
                                        <mat-label>{{champ.nom}}</mat-label>
                                        <input matInput 
                                               type="email"
                                               [formControlName]="champ.nom"
                                               [placeholder]="'Saisissez ' + champ.nom.toLowerCase()">
                                        <mat-icon matSuffix *ngIf="champ.obligatoire" class="required-icon" style="color: red;">star</mat-icon>
                                        <mat-error *ngIf="demandeForm.get(champ.nom)?.errors?.['required']">
                                            Ce champ est obligatoire
                                        </mat-error>
                                        <mat-error *ngIf="demandeForm.get(champ.nom)?.errors?.['pattern']">
                                            Adresse email invalide
                                        </mat-error>
                                    </mat-form-field>

                                    <!-- Champ téléphone -->
                                    <mat-form-field *ngIf="champ.typeChamp === TypeChamp.TELEPHONE" appearance="outline">
                                        <mat-label>{{champ.nom}}</mat-label>
                                        <input matInput 
                                               type="tel"
                                               [formControlName]="champ.nom"
                                               [placeholder]="'Saisissez ' + champ.nom.toLowerCase()">
                                        <mat-icon matSuffix *ngIf="champ.obligatoire" class="required-icon" style="color: red;">star</mat-icon>
                                        <mat-error *ngIf="demandeForm.get(champ.nom)?.errors?.['required']">
                                            Ce champ est obligatoire
                                        </mat-error>
                                        <mat-error *ngIf="demandeForm.get(champ.nom)?.errors?.['pattern']">
                                            Numéro de téléphone invalide
                                        </mat-error>
                                    </mat-form-field>
                                </div>
                            </div>
                        </mat-card-content>
                    </mat-card>

                    <!-- Pièces jointes -->
                    <mat-card class="form-section" *ngIf="typeDocument.piecesRequises && typeDocument.piecesRequises.length > 0">
                        <mat-card-header>
                            <mat-card-title>Pièces jointes</mat-card-title>
                            <mat-card-subtitle>
                                {{getPiecesRequiredCount()}} pièce(s) obligatoire(s) 
                                • {{typeDocument.piecesRequises.length - getPiecesRequiredCount()}} pièce(s) facultative(s)
                            </mat-card-subtitle>
                        </mat-card-header>
                        <mat-card-content>
                            <div class="pieces-container">
                                <div *ngFor="let pieceRequise of typeDocument.piecesRequises" 
                                     class="piece-upload-section">
                                    <div class="piece-header">
                                        <div class="piece-info">
                                            <h4>{{pieceRequise.nom}}
                                                <mat-icon *ngIf="pieceRequise.obligatoire && pieceRequise.obligatoire.toString().toLowerCase() === 'true'" class="required-icon" style="color: red;">star</mat-icon>
                                            </h4>
                                            <p>{{pieceRequise.description ?? 'Aucune description'}}</p>
                                            <div class="piece-constraints">
                                                <span>Formats acceptés: {{pieceRequise.formatAutorise ?? 'pdf,jpeg,png'}}</span>
                                                <span>Taille max: {{pieceRequise.tailleMaxMo ?? 5}}Mo</span>
                                            </div>
                                        </div>
                                        <div class="piece-status">
                                            <mat-icon *ngIf="getPieceJointe(pieceRequise.id)" class="status-icon uploaded">
                                                check_circle
                                            </mat-icon>
                                            <mat-icon *ngIf="!getPieceJointe(pieceRequise.id) && pieceRequise.obligatoire === 'true'" 
                                                      class="status-icon required">
                                                warning
                                            </mat-icon>
                                        </div>
                                    </div>

                                    <!-- Zone de drop file -->
                                    <div class="file-upload-area" 
                                        (click)="triggerFileInput(pieceRequise.id)"
                                        (dragover)="onDragOver($event)"
                                        (dragleave)="onDragLeave($event)"
                                        (drop)="onFileDrop($event, pieceRequise)">
                                        <div *ngIf="!getPieceJointe(pieceRequise.id)" class="upload-prompt">
                                            <mat-icon>cloud_upload</mat-icon>
                                            <p>Cliquez pour sélectionner un fichier ou glissez-déposez</p>
                                        </div>

                                        <div *ngIf="getPieceJointe(pieceRequise.id) as piece" class="uploaded-file">
                                            <mat-icon>attach_file</mat-icon>
                                            <div class="file-info">
                                                <span class="file-name">{{piece.nomFichier}}</span>
                                                <!-- Afficher la taille uniquement si ce n'est pas en mode édition -->
                                                <span class="file-size" *ngIf="!isEditMode && piece.tailleOctets">{{formatFileSize(piece.tailleOctets)}}</span>
                                            </div>
                                            <button mat-icon-button 
                                                    type="button"
                                                    (click)="removePieceJointe(pieceRequise.id, $event)">
                                                <mat-icon>delete</mat-icon>
                                            </button>
                                        </div>
                                    </div>

                                    <input type="file" 
                                           #fileInput
                                           [id]="'file-input-' + pieceRequise.id"
                                           style="display: none"
                                           [accept]="getAcceptedTypes(pieceRequise.formatAutorise)"
                                           (change)="onFileSelected($event, pieceRequise)">
                                    <div *ngIf="fileErrors[pieceRequise.id]" class="error-message">
                                        {{fileErrors[pieceRequise.id]}}
                                    </div>
                                </div>
                            </div>
                        </mat-card-content>
                    </mat-card>

                    <!-- Actions -->
                    <div class="form-actions">
                        <div class="validation-status">
                            <div *ngIf="showValidationErrors && formValidationErrors.length > 0" class="validation-errors">
                                <mat-icon>error</mat-icon>
                                <div>
                                    <strong>Erreurs de validation :</strong>
                                    <ul>
                                        <li *ngFor="let error of formValidationErrors">{{error}}</li>
                                    </ul>
                                </div>
                            </div>
                            <div *ngIf="isFormValid() && allRequiredPiecesUploaded()" class="validation-success">
                                <mat-icon>check_circle</mat-icon>
                                <span>Formulaire complet, prêt pour soumission</span>
                            </div>
                        </div>

                        <div class="action-buttons">
                            <!-- Boutons en mode création -->
                            <ng-container *ngIf="!isEditMode">
                                <button mat-stroked-button 
                                        type="button" 
                                        (click)="saveAsDraft()"
                                        [disabled]="isLoading">
                                    <mat-icon>save</mat-icon>
                                    Enregistrer brouillon
                                </button>
                                <button mat-raised-button 
                                        color="primary" 
                                        type="submit"
                                        [disabled]="!canSubmit() || isLoading">
                                    <mat-icon>send</mat-icon>
                                    Soumettre la demande
                                </button>
                            </ng-container>
                            
                            <!-- Boutons en mode édition -->
                            <ng-container *ngIf="isEditMode">
                                <button mat-raised-button 
                                        color="primary" 
                                        type="submit"
                                        [disabled]="!canSubmit() || isLoading">
                                    <mat-icon>send</mat-icon>
                                    Soumettre le brouillon
                                </button>
                            </ng-container>
                        </div>
                    </div>

                    <mat-progress-bar *ngIf="isLoading" mode="indeterminate"></mat-progress-bar>
                </form>
            </div>
        </div>
    `,
    styles: [`
        .container {
            max-width: 800px;
            margin: 0 auto;
            padding: 20px;
        }

        .header {
            display: flex;
            align-items: flex-start;
            margin-bottom: 30px;
        }

        .header-content {
            margin-left: 8px;
        }

        .header h1 {
            margin: 0 0 8px 0;
            color: #333;
        }

        .header p {
            margin: 0;
            color: #666;
        }

        .form-container {
            display: flex;
            flex-direction: column;
            gap: 24px;
        }

        .form-section {
            margin-bottom: 24px;
        }

        .form-fields {
            display: flex;
            flex-direction: column;
            gap: 16px;
        }

        .form-field {
            width: 100%;
        }

        .required-icon {
            color: #f44336;
            font-size: 16px;
        }

        .pieces-container {
            display: flex;
            flex-direction: column;
            gap: 24px;
        }

        .piece-upload-section {
            border: 1px solid #e0e0e0;
            border-radius: 8px;
            padding: 16px;
        }

        .piece-header {
            display: flex;
            justify-content: space-between;
            align-items: flex-start;
            margin-bottom: 16px;
        }

        .piece-info h4 {
            margin: 0 0 8px 0;
            display: flex;
            align-items: center;
            gap: 8px;
        }

        .piece-info p {
            margin: 0 0 8px 0;
            color: #666;
            font-size: 0.9rem;
        }

        .piece-constraints {
            display: flex;
            gap: 16px;
            font-size: 0.8rem;
            color: #999;
        }

        .piece-status .status-icon {
            font-size: 24px;
        }

        .status-icon.uploaded {
            color: #4caf50;
        }

        .status-icon.required {
            color: #ff9800;
        }

        .file-upload-area {
            border: 2px dashed #ccc;
            border-radius: 8px;
            padding: 24px;
            text-align: center;
            cursor: pointer;
            transition: all 0.3s ease;
        }

        .file-upload-area:hover {
            border-color: #2196f3;
            background-color: #f5f5f5;
        }

        .file-upload-area.dragover {
            border-color: #2196f3;
            background-color: #e3f2fd;
        }

        .upload-prompt {
            display: flex;
            flex-direction: column;
            align-items: center;
            gap: 12px;
            color: #666;
        }

        .upload-prompt mat-icon {
            font-size: 48px;
            width: 48px;
            height: 48px;
        }

        .uploaded-file {
            display: flex;
            align-items: center;
            gap: 12px;
            padding: 8px;
            background-color: #f5f5f5;
            border-radius: 4px;
        }

        .file-info {
            flex: 1;
            display: flex;
            flex-direction: column;
        }

        .file-name {
            font-weight: 500;
        }

        .file-size {
            font-size: 0.8rem;
            color: #666;
        }

        .error-message {
            color: #f44336;
            font-size: 0.8rem;
            margin-top: 8px;
        }

        .form-actions {
            position: sticky;
            bottom: 0;
            background: white;
            padding: 20px 0;
            border-top: 1px solid #e0e0e0;
            margin-top: 24px;
        }

        .validation-status {
            margin-bottom: 16px;
        }

        .validation-errors {
            display: flex;
            align-items: flex-start;
            gap: 8px;
            color: #f44336;
            background-color: #ffebee;
            padding: 12px;
            border-radius: 4px;
            margin-bottom: 12px;
        }

        .validation-errors ul {
            margin: 4px 0 0 0;
            padding-left: 16px;
        }

        .validation-success {
            display: flex;
            align-items: center;
            gap: 8px;
            color: #4caf50;
            background-color: #e8f5e8;
            padding: 12px;
            border-radius: 4px;
        }

        .action-buttons {
            display: flex;
            gap: 12px;
            justify-content: flex-end;
        }

        .action-buttons button {
            min-width: 160px;
        }
    `]
})
export class CreateRequestComponent implements OnInit, OnDestroy {
    private destroy$ = new Subject<void>();

    typeDocument: TypeDocument | null = null;
    demandeForm: FormGroup;
    currentDemande: Demande | null = null;
    currentUser: User | null = null;
    piecesJointes: PieceJointe[] = [];
    fileErrors: { [key: number]: string } = {};
    formValidationErrors: string[] = [];
    isLoading = false;
    showValidationErrors = false; // Contrôle l'affichage des erreurs de validation
    isEditMode = false; // Indique si on est en mode édition de brouillon
    demandeId: number | null = null; // ID de la demande en cours d'édition

    // Cache pour les options des champs select
    private optionsCache: { [champId: number]: string[] } = {};

    TypeChamp = TypeChamp;
    dateErrorStateMatcher = new DateErrorStateMatcher();

    constructor(
        private route: ActivatedRoute,
        private router: Router,
        private fb: FormBuilder,
        private typeDocumentService: TypeDocumentService,
        private demandeService: DemandeService,
        private authService: AuthService,
        private snackBar: MatSnackBar
    ) {
        this.demandeForm = this.fb.group({});
    }

    ngOnInit(): void {
        combineLatest([
            this.route.params,
            this.authService.getCurrentUser()
        ]).pipe(
            takeUntil(this.destroy$)
        ).subscribe(([params, user]) => {
            this.currentUser = user;

            // Détecter le mode (création ou édition)
            if (params['typeId']) {
                // Mode création : /create-request/:typeId
                this.isEditMode = false;
                const typeId = +params['typeId'];
                this.loadTypeDocument(typeId);
            } else if (params['demandeId']) {
                // Mode édition : /edit-request/:demandeId
                this.isEditMode = true;
                this.demandeId = +params['demandeId'];
                this.loadDemandeForEdit(this.demandeId);
            }
        });
    }

    ngOnDestroy(): void {
        this.destroy$.next();
        this.destroy$.complete();
    }

    private loadTypeDocument(typeId: number): void {
        this.typeDocumentService.getTypeDocumentById(typeId)
            .pipe(takeUntil(this.destroy$))
            .subscribe(typeDoc => {
                if (typeDoc) {
                    this.typeDocument = typeDoc;
                    console.log('Champs du typeDocument chargé:', this.typeDocument.champsFormulaire);

                    // Vider le cache des options
                    this.optionsCache = {};

                    // Debug pour les champs select (une seule fois)
                    const selectFields = this.typeDocument.champsFormulaire?.filter(champ =>
                        this.isSelectField(champ)
                    );
                    console.log('Champs select trouvés:', selectFields);
                    selectFields?.forEach(champ => {
                        const foundOptions = this.findOptionsInChamp(champ);
                        console.log(`Champ "${champ.nom}":`, {
                            typeChamp: champ.typeChamp,
                            options: champ.options,
                            contraintes: champ.contraintes,
                            valeurDefaut: champ.valeurDefaut,
                            formatValidation: champ.formatValidation,
                            foundOptions: foundOptions,
                            hasValidOptions: foundOptions.length > 0,
                            // Debug complet de l'objet champ
                            champComplet: champ
                        });
                        if (foundOptions.length === 0) {
                            console.warn(`⚠️ Le champ "${champ.nom}" de type "${champ.typeChamp}" n'a pas d'options valides`);
                            console.log('🔍 Toutes les propriétés du champ:', Object.keys(champ));
                            console.log('🔍 Valeur de chaque propriété:', champ);
                        } else {
                            console.log(`✅ Options trouvées pour "${champ.nom}":`, foundOptions);
                        }
                    });

                    this.buildForm();
                } else {
                    this.snackBar.open('Type de document non trouvé', 'Fermer', { duration: 3000 });
                    this.router.navigate(['/documents']);
                }
            });
    }

    private loadDemandeForEdit(demandeId: number): void {
        this.demandeService.getDemandeById(demandeId, false)
            .pipe(takeUntil(this.destroy$))
            .subscribe({
                next: (demande) => {
                    if (!demande) {
                        this.snackBar.open('Demande non trouvée', 'Fermer', { duration: 3000 });
                        this.router.navigate(['/dashboard']);
                        return;
                    }

                    if (demande.statut !== StatutDemande.BROUILLON) {
                        this.snackBar.open('Cette demande ne peut pas être modifiée', 'Fermer', { duration: 3000 });
                        this.router.navigate(['/request', demande.id]);
                        return;
                    }

                    this.currentDemande = demande;
                    // Load valeursChamps for form (use valeursChamps from DTO)
                    if (demande.valeursChamps && demande.valeursChamps.length > 0) {
                        console.log('Valeurs champs chargées:', demande.valeursChamps);
                    }
                    // Load piecesJointes (note: DTO uses piecesJointes not piecesJointes)
                    this.piecesJointes = demande.piecesJointes ? [...demande.piecesJointes] : [];
                    console.log('Demande chargée:', demande);
                    console.log('Valeurs champs:', demande.valeursChamps);
                    console.log('Pièces jointes initialisées:', this.piecesJointes);
                    this.loadTypeDocument(demande.typeDocumentId);
                },
                error: (error) => {
                    console.error('Erreur lors du chargement de la demande:', error);
                    this.snackBar.open('Erreur lors du chargement de la demande', 'Fermer', { duration: 3000 });
                    this.router.navigate(['/dashboard']);
                }
            });
    }

    private buildForm(): void {
        if (!this.typeDocument || !this.typeDocument.champsFormulaire) return;

        const formControls: { [key: string]: any } = {};

        formControls['commentaireDemandeur'] = [this.currentDemande?.commentaireDemandeur ?? '', []];

        this.typeDocument.champsFormulaire.forEach(champ => {
            const validators = [];

            if (champ.obligatoire) validators.push(Validators.required);

            if (champ.formatValidation && champ.typeChamp !== TypeChamp.DATE && !this.isSelectField(champ) && champ.typeChamp !== TypeChamp.CHECKBOX) {
                validators.push(Validators.pattern(champ.formatValidation));
            }

            if (champ.typeChamp === TypeChamp.NOMBRE) {
                if (champ.min !== undefined) validators.push(Validators.min(champ.min));
                if (champ.max !== undefined) validators.push(Validators.max(champ.max));
            }

            let initialValue: any = champ.valeurDefaut ?? '';

            if (this.isEditMode && this.currentDemande?.valeursChamps) {
                const existingValue = this.currentDemande.valeursChamps.find((vc: ValeurChamp) => +vc.champFormulaireId === +champ.id);
                if (existingValue) {
                    initialValue = existingValue.valeur;
                }
            }

            if (champ.typeChamp === TypeChamp.DATE && initialValue) {
                if (typeof initialValue === 'string') {
                    const parts = initialValue.includes('/') ? initialValue.split('/') : initialValue.split('-');
                    if (parts.length === 3) {
                        const year = +parts[0];
                        const month = +parts[1] - 1;
                        const day = +parts[2];
                        const date = new Date(year, month, day);
                        if (!isNaN(date.getTime())) {
                            initialValue = date;
                        } else {
                            initialValue = null;
                        }
                    } else {
                        initialValue = null;
                    }
                }
            } else if (champ.typeChamp === TypeChamp.CHECKBOX) {
                initialValue = initialValue === 'true' || initialValue === true;
            } else if (this.isSelectField(champ)) {
                const options = this.findOptionsInChamp(champ);
                initialValue = initialValue && options.includes(initialValue) ? initialValue : options[0] || '';
            }

            formControls[champ.nom] = [initialValue, validators];
        });

        this.demandeForm = this.fb.group(formControls);

        this.demandeForm.valueChanges
            .pipe(takeUntil(this.destroy$))
            .subscribe(() => {
                if (this.showValidationErrors) {
                    this.updateValidationErrors();
                }
            });
    }

    public isSelectField(champ: ChampFormulaire): boolean {
        const typeChamp = champ.typeChamp as string;
        return typeChamp === 'select' ||
            typeChamp === 'SELECT' ||
            typeChamp === 'LISTE' ||
            typeChamp === 'liste' ||
            typeChamp === TypeChamp.SELECT;
    }

    public parseOptions(options: string[] | string | undefined): string[] {
        if (!options) {
            return [];
        }

        // Si c'est déjà un tableau de chaînes, le retourner directement
        if (Array.isArray(options)) {
            return options.filter(option => option && option.trim() !== '');
        }

        // Si c'est une chaîne JSON, essayer de la parser
        if (typeof options === 'string') {
            try {
                const parsed = JSON.parse(options);

                // Structure: {"options":["Homme","Femme","Autre"]}
                if (parsed && typeof parsed === 'object' && parsed.options && Array.isArray(parsed.options)) {
                    return parsed.options.filter((option: string) => option && option.trim() !== '');
                }

                // Si c'est directement un tableau dans la chaîne
                if (Array.isArray(parsed)) {
                    return parsed.filter((option: string) => option && option.trim() !== '');
                }

                // Si c'est un objet avec d'autres propriétés, chercher un tableau
                if (parsed && typeof parsed === 'object') {
                    for (const key in parsed) {
                        if (Array.isArray(parsed[key])) {
                            return parsed[key].filter((option: string) => option && option.trim() !== '');
                        }
                    }
                }
            } catch (e) {
                console.warn('Erreur lors du parsing des options:', e, 'Options originales:', options);
            }
        }

        return [];
    }

    // Nouvelle méthode pour chercher les options dans toutes les propriétés possibles du champ
    public findOptionsInChamp(champ: ChampFormulaire): string[] {
        // Vérifier le cache d'abord
        if (this.optionsCache[champ.id]) {
            return this.optionsCache[champ.id];
        }

        let foundOptions: string[] = [];

        // Essayer d'abord la propriété contraintes (où sont réellement stockées les options)
        if (champ.contraintes) {
            const parsed = this.parseOptions(champ.contraintes);
            if (parsed.length > 0) {
                foundOptions = parsed;
                console.log(`📋 Options trouvées dans contraintes pour "${champ.nom}":`, parsed);
            }
        }

        // Si pas trouvé, essayer la propriété options
        if (foundOptions.length === 0 && champ.options) {
            const parsed = this.parseOptions(champ.options);
            if (parsed.length > 0) {
                foundOptions = parsed;
                console.log(`📋 Options trouvées dans options pour "${champ.nom}":`, parsed);
            }
        }

        // Si pas trouvé, essayer valeurDefaut (mais seulement si c'est du JSON valide)
        if (foundOptions.length === 0 && champ.valeurDefaut && this.isJsonString(champ.valeurDefaut)) {
            const parsed = this.parseOptions(champ.valeurDefaut);
            if (parsed.length > 0) {
                foundOptions = parsed;
                console.log(`📋 Options trouvées dans valeurDefaut pour "${champ.nom}":`, parsed);
            }
        }

        // Si pas trouvé, essayer formatValidation (mais seulement si c'est du JSON valide)
        if (foundOptions.length === 0 && champ.formatValidation && this.isJsonString(champ.formatValidation)) {
            const parsed = this.parseOptions(champ.formatValidation);
            if (parsed.length > 0) {
                foundOptions = parsed;
                console.log(`📋 Options trouvées dans formatValidation pour "${champ.nom}":`, parsed);
            }
        }

        // Mettre en cache le résultat
        this.optionsCache[champ.id] = foundOptions;
        return foundOptions;
    }

    // Méthode utilitaire pour vérifier si une chaîne est du JSON valide
    private isJsonString(str: string): boolean {
        try {
            JSON.parse(str);
            return true;
        } catch (e) {
            return false;
        }
    }

    // Méthode optimisée pour le template (utilise le cache, pas de logs)
    public getOptionsForTemplate(champ: ChampFormulaire): string[] {
        // Vérifier le cache d'abord
        if (this.optionsCache[champ.id]) {
            return this.optionsCache[champ.id];
        }

        // Si pas en cache, utiliser findOptionsInChamp qui va mettre en cache
        return this.findOptionsInChamp(champ);
    }

    

    private updateValidationErrors(): void {
        if (!this.showValidationErrors) return;

        this.formValidationErrors = [];

        if (!this.typeDocument || !this.typeDocument.champsFormulaire) return;

        this.typeDocument.champsFormulaire.forEach(champ => {
            const control = this.demandeForm.get(champ.nom);
            if (control?.errors && control.touched) {
                if (control.errors['required']) {
                    this.formValidationErrors.push(`${champ.nom} est obligatoire`);
                }
                if (control.errors['pattern']) {
                    const errorMsg = champ.typeChamp === TypeChamp.EMAIL ? 'Adresse email invalide' :
                        champ.typeChamp === TypeChamp.TELEPHONE ? 'Numéro de téléphone invalide' :
                            `Format invalide pour ${champ.nom}`;
                    this.formValidationErrors.push(errorMsg);
                }
                if (control.errors['min']) {
                    this.formValidationErrors.push(`${champ.nom} doit être supérieur à ${champ.min ?? 'N/A'}`);
                }
                if (control.errors['max']) {
                    this.formValidationErrors.push(`${champ.nom} doit être inférieur à ${champ.max ?? 'N/A'}`);
                }
            }
        });

        if (this.typeDocument.piecesRequises) {
            this.typeDocument.piecesRequises.forEach(piece => {
                if (this.isPieceObligatoire(piece) && !this.getPieceJointe(piece.id)) {
                    this.formValidationErrors.push(`La pièce "${piece.nom}" est obligatoire`);
                }
            });
        }
    }

    onFileSelected(event: Event, pieceRequise: PieceRequise): void {
        const input = event.target as HTMLInputElement;
        const file = input.files?.[0];
        if (file) {
            this.handleFileUpload(file, pieceRequise);
        }
    }

    onFileDrop(event: DragEvent, pieceRequise: PieceRequise): void {
        event.preventDefault();
        event.stopPropagation();

        const files = event.dataTransfer?.files;
        if (files && files.length > 0) {
            this.handleFileUpload(files[0], pieceRequise);
        }
    }

    onDragOver(event: DragEvent): void {
        event.preventDefault();
        event.stopPropagation();
        (event.target as HTMLElement).classList.add('dragover');
    }

    onDragLeave(event: DragEvent): void {
        event.preventDefault();
        event.stopPropagation();
        (event.target as HTMLElement).classList.remove('dragover');
    }

    private handleFileUpload(file: File, pieceRequise: PieceRequise): void {
        const validation = this.validateFile(file, pieceRequise);
        if (!validation.isValid) {
            this.fileErrors[pieceRequise.id] = validation.error || 'Erreur de validation';
            return;
        }

        delete this.fileErrors[pieceRequise.id];

        const pieceJointe: PieceJointe = {
            id: 0,
            nomFichier: file.name,
            tailleOctets: file.size,
            pieceRequiseId: pieceRequise.id,
            file: file
        };

        this.piecesJointes = this.piecesJointes.filter(p => p.pieceRequiseId !== pieceRequise.id);
        this.piecesJointes.push(pieceJointe);

        this.updateValidationErrors();
    }

    private validateFile(file: File, pieceRequise: PieceRequise): { isValid: boolean; error?: string } {
        const maxSizeBytes = (pieceRequise.tailleMaxMo ?? 5) * 1024 * 1024;
        if (file.size > maxSizeBytes) {
            return {
                isValid: false,
                error: `Le fichier est trop volumineux. Taille maximale: ${pieceRequise.tailleMaxMo ?? 5}Mo`
            };
        }

        const allowedFormats = (pieceRequise.formatAutorise ?? 'pdf,jpeg,png').split(',').map((f: string) => f.trim().toLowerCase());
        const fileExtension = file.name.split('.').pop()?.toLowerCase() || '';
        const isFormatValid = allowedFormats.some((format: string) => {
            if (format === 'pdf') return file.type === 'application/pdf' || fileExtension === 'pdf';
            if (format === 'jpeg' || format === 'jpg') return file.type.startsWith('image/jpeg') || fileExtension === 'jpg' || fileExtension === 'jpeg';
            if (format === 'png') return file.type === 'image/png' || fileExtension === 'png';
            return fileExtension === format.toLowerCase();
        });

        if (!isFormatValid) {
            return {
                isValid: false,
                error: `Format non autorisé. Formats acceptés: ${pieceRequise.formatAutorise ?? 'pdf,jpeg,png'}`
            };
        }

        return { isValid: true };
    }

    triggerFileInput(pieceRequiseId: number): void {
        const input = document.getElementById(`file-input-${pieceRequiseId}`) as HTMLInputElement;
        input?.click();
    }

    removePieceJointe(pieceRequiseId: number, event: Event): void {
        event.stopPropagation();
        this.piecesJointes = this.piecesJointes.filter(p => p.pieceRequiseId !== pieceRequiseId);
        delete this.fileErrors[pieceRequiseId];
        this.updateValidationErrors();
    }

    getPieceJointe(pieceRequiseId: number): PieceJointe | undefined {
        return this.piecesJointes.find(p => p.pieceRequiseId === pieceRequiseId);
    }

    getPiecesRequiredCount(): number {
        return this.typeDocument?.piecesRequises?.filter(p => this.isPieceObligatoire(p)).length ?? 0;
    }

    getAcceptedTypes(formatAutorise: string | undefined): string {
        const formats = (formatAutorise ?? 'pdf,jpeg,png').split(',').map(f => f.trim().toLowerCase());
        const mimeTypes: string[] = [];

        formats.forEach(format => {
            switch (format) {
                case 'pdf':
                    mimeTypes.push('application/pdf');
                    break;
                case 'jpeg':
                case 'jpg':
                    mimeTypes.push('image/jpeg');
                    break;
                case 'png':
                    mimeTypes.push('image/png');
                    break;
            }
        });

        return mimeTypes.join(',');
    }

    formatFileSize(tailleOctets: number | undefined): string {
        if (!tailleOctets || tailleOctets <= 0) {
            return ''; // Retourner une chaîne vide si la taille est undefined ou 0
        }
        const k = 1024;
        const sizes = ['octets', 'Ko', 'Mo', 'Go'];
        const i = Math.floor(Math.log(tailleOctets) / Math.log(k));
        return parseFloat((tailleOctets / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i];
    }

    isFormValid(): boolean {
        // Ne vérifier que les champs obligatoires
        if (!this.typeDocument?.champsFormulaire) return this.demandeForm.valid;
        
        const requiredFields = this.typeDocument.champsFormulaire
            .filter(champ => champ.obligatoire)
            .map(champ => champ.nom);
        
        // Vérifier seulement les champs obligatoires + commentaire
        const fieldsToCheck = ['commentaireDemandeur', ...requiredFields];
        
        for (const fieldName of fieldsToCheck) {
            const control = this.demandeForm.get(fieldName);
            if (control && control.invalid) {
                return false;
            }
        }
        return true;
    }

    allRequiredPiecesUploaded(): boolean {
        if (!this.typeDocument || !this.typeDocument.piecesRequises) return true;
        const requiredPieces = this.typeDocument.piecesRequises.filter(p => this.isPieceObligatoire(p));
        return requiredPieces.every(piece => this.getPieceJointe(piece.id));
    }

    canSubmit(): boolean {
        return this.isFormValid() && this.allRequiredPiecesUploaded() && this.formValidationErrors.length === 0;
    }

    onSubmit(): void {
        this.showValidationErrors = true;
        this.updateValidationErrors();

        if (!this.canSubmit() || !this.currentUser || !this.typeDocument) {
            if (!this.canSubmit()) {
                this.snackBar.open('Veuillez corriger les erreurs de validation avant de soumettre', 'OK', { duration: 5000 });
            }
            return;
        }

        this.isLoading = true;
        const valeursChamps = this.buildValeursChamps();

        const baseDto = {
            userId: this.currentUser.id,
            typeDocumentId: this.typeDocument.id,
            statut: StatutDemande.SOUMISE,
            valeursChamps,
            piecesJointes: this.piecesJointes,
            commentaireDemandeur: this.demandeForm.get('commentaireDemandeur')?.value ?? ''
        };

        if (!this.isEditMode) {
            // CRÉATION DIRECTE → pas d'id !
            const dtoForCreate: DemandeDto = { ...baseDto };

            this.demandeService.createDemande(dtoForCreate)
                .pipe(takeUntil(this.destroy$))
                .subscribe({
                    next: (demande) => {
                        this.isLoading = false;
                        this.snackBar.open('Demande soumise avec succès !', 'OK', { duration: 5000 });
                        this.router.navigate(['/request', demande.id]);
                    },
                    error: (err) => {
                        this.isLoading = false;
                        console.error('Erreur création directe:', err);
                        this.snackBar.open('Erreur lors de la soumission', 'OK', { duration: 6000 });
                    }
                });

        } else {
            // ÉDITION D'UN BROUILLON → on garde l'id + on utilise sendBrouillon
            if (!this.currentDemande?.id) {
                this.isLoading = false;
                this.snackBar.open('ID du brouillon manquant', 'OK');
                return;
            }

            const dtoForSubmit: DemandeDto = {
                ...baseDto,
                id: this.currentDemande.id
            };

            this.demandeService.submitDemande(this.currentDemande.id, dtoForSubmit)
                .pipe(takeUntil(this.destroy$))
                .subscribe({
                    next: (demande) => {
                        this.isLoading = false;
                        this.snackBar.open('Brouillon soumis avec succès !', 'OK', { duration: 5000 });
                        this.router.navigate(['/request', demande.id]);
                    },
                    error: (err) => {
                        this.isLoading = false;
                        console.error('Erreur soumission brouillon:', err);
                        this.snackBar.open('Erreur lors de la soumission du brouillon', 'OK', { duration: 6000 });
                    }
                });
        }
    }

    saveAsDraft(): void {
        if (!this.currentUser || !this.typeDocument) return;

        this.showValidationErrors = true;
        this.updateValidationErrors();

        this.isLoading = true;
        const valeursChamps = this.buildValeursChamps();

        const dto: DemandeDto = {
            id: this.currentDemande?.id,
            userId: this.currentUser.id,
            typeDocumentId: this.typeDocument.id,
            statut: StatutDemande.BROUILLON,
            valeursChamps,
            piecesJointes: this.piecesJointes,
            commentaireDemandeur: this.demandeForm.get('commentaireDemandeur')?.value ?? ''
        };

        const obs$ = this.currentDemande?.id
            ? this.demandeService.updateDraft(dto)
            : this.demandeService.saveAsDraft(dto);

        obs$.pipe(takeUntil(this.destroy$)).subscribe({
            next: (demande) => {
                this.currentDemande = demande;
                this.isEditMode = true;
                this.isLoading = false;
                this.snackBar.open('Brouillon enregistré !', 'OK', { duration: 4000 });
            },
            error: (err) => {
                this.isLoading = false;
                console.error('Erreur sauvegarde brouillon:', err);
                this.snackBar.open('Erreur lors de l\'enregistrement', 'OK', { duration: 5000 });
            }
        });
    }



    private buildValeursChamps(): ValeurChamp[] {
        const valeursChamps: ValeurChamp[] = [];

        if (!this.typeDocument || !this.typeDocument.champsFormulaire) return valeursChamps;

        this.typeDocument.champsFormulaire.forEach(champ => {
            const value = this.demandeForm.get(champ.nom)?.value;

            let valeurFinale: string;

            if (champ.typeChamp === TypeChamp.DATE) {
                let date: Date;

                if (value instanceof Date) {
                    date = value;
                } else if (typeof value === 'string') {
                    date = new Date(value);
                } else {
                    date = new Date(value);
                }

                if (!isNaN(date.getTime())) {
                    valeurFinale = `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`;
                } else {
                    valeurFinale = String(value);
                }
            } else if (champ.typeChamp === TypeChamp.CHECKBOX) {
                valeurFinale = value ? 'true' : 'false';
            } else if (value === null || value === undefined || value === '') {
                valeurFinale = '';
            } else {
                valeurFinale = typeof value === 'object' ? JSON.stringify(value) : String(value);
            }

            // En mode édition, récupérer le vrai ID depuis les valeurs existantes
            let existingId = 0;
            if (this.isEditMode && this.currentDemande?.valeursChamps) {
                const existing = this.currentDemande.valeursChamps.find(
                    (vc: ValeurChamp) => +vc.champFormulaireId === +champ.id
                );
                if (existing && existing.id) {
                    existingId = existing.id;
                }
            }

            valeursChamps.push({
                id: existingId,
                champFormulaireId: champ.id,
                valeur: valeurFinale
            });
        });

        return valeursChamps;
    }

    goBack(): void {
        this.router.navigate(['/documents']);
    }

    isPieceObligatoire(piece: PieceRequise): boolean {
        const val = String(piece.obligatoire).toLowerCase();
        return val === 'true' || val === '1' || val === 'yes';
    }

    dateFilter = (date: Date | null): boolean => {
        return true;
    }
}