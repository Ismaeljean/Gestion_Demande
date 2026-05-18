// admin-type-documents.component.ts
// Page Admin pour gérer les types de documents
// Permet de créer, modifier et supprimer des types documents avec leurs champs, étapes et pièces requises

import { Component, OnInit, Inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule, Router } from '@angular/router';
import { FormBuilder, FormGroup, FormArray, Validators, ReactiveFormsModule } from '@angular/forms';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatTableModule } from '@angular/material/table';
import { MatChipsModule } from '@angular/material/chips';
import { MatDialogModule, MatDialog, MatDialogRef, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { MatTabsModule } from '@angular/material/tabs';
import { MatListModule } from '@angular/material/list';
import { HttpClient } from '@angular/common/http';
import { Observable, of, forkJoin } from 'rxjs';
import { map, catchError, switchMap, take } from 'rxjs/operators';

import { TypeDocument, ChampFormulaire, EtapeWorkflow, TypeChamp, Request, Response, PieceRequise } from '../../models';
import { AuthService } from '../../services/auth.service';
import { environment } from '../../../environments/environment';
import { ConfirmDialogComponent } from './confirm-dialog.component';

// Modal pour les champs de formulaire
@Component({
    selector: 'app-champ-formulaire-modal',
    standalone: true,
    imports: [
        CommonModule,
        ReactiveFormsModule,
        MatFormFieldModule,
        MatInputModule,
        MatSelectModule,
        MatButtonModule,
        MatIconModule,
        MatCheckboxModule,
        MatDialogModule
    ],
    template: `
        <h2 mat-dialog-title>{{data.champ ? 'Modifier' : 'Ajouter'}} un champ</h2>
        <mat-dialog-content>
            <form [formGroup]="form" class="champ-form">
                <mat-form-field appearance="outline" class="full-width">
                    <mat-label>Nom du champ</mat-label>
                    <input matInput formControlName="nom" placeholder="Ex: Nom, Prénom, Date de naissance...">
                </mat-form-field>

                <mat-form-field appearance="outline" class="full-width">
                    <mat-label>Type de champ</mat-label>
                    <mat-select formControlName="typeChamp">
                        <mat-option *ngFor="let type of typeChamps" [value]="type.value">
                            {{type.label}}
                        </mat-option>
                    </mat-select>
                </mat-form-field>

                <mat-form-field appearance="outline" class="full-width">
                    <mat-label>Valeur par défaut</mat-label>
                    <input matInput formControlName="valeurDefaut" placeholder="Valeur par défaut (optionnel)">
                </mat-form-field>

                <mat-form-field appearance="outline" class="full-width">
                    <mat-label>Format de validation (regex)</mat-label>
                    <input matInput formControlName="formatValidation" placeholder="Ex: ^[a-zA-Z]+$">
                </mat-form-field>

                <mat-checkbox formControlName="obligatoire">Champ obligatoire</mat-checkbox>
            </form>
        </mat-dialog-content>
        <mat-dialog-actions align="end">
            <button mat-button (click)="cancel()">Annuler</button>
            <button mat-raised-button color="primary" (click)="save()" [disabled]="!form.valid">
                <mat-icon>save</mat-icon>
                Enregistrer
            </button>
        </mat-dialog-actions>
    `,
    styles: [`
        .champ-form { display: flex; flex-direction: column; gap: 8px; min-width: 400px; }
        .full-width { width: 100%; }
    `]
})
export class ChampFormulaireModalComponent {
    form: FormGroup;
    typeChamps = [
        { value: 'texte', label: 'Texte' },
        { value: 'nombre', label: 'Nombre' },
        { value: 'date', label: 'Date' },
        { value: 'select', label: 'Liste déroulante' },
        { value: 'email', label: 'Email' },
        { value: 'telephone', label: 'Téléphone' }
    ];

    constructor(
        private fb: FormBuilder,
        public dialogRef: MatDialogRef<ChampFormulaireModalComponent>,
        @Inject(MAT_DIALOG_DATA) public data: { champ?: ChampFormulaire; typeDocumentId: number }
    ) {
        this.form = this.fb.group({
            id: [data.champ?.id || null],
            nom: [data.champ?.nom || '', Validators.required],
            typeChamp: [data.champ?.typeChamp || 'texte', Validators.required],
            valeurDefaut: [data.champ?.valeurDefaut || ''],
            formatValidation: [data.champ?.formatValidation || ''],
            obligatoire: [data.champ?.obligatoire || false],
            typeDocumentId: [data.typeDocumentId]
        });
    }

    save() {
        this.dialogRef.close(this.form.value);
    }

    cancel() {
        this.dialogRef.close();
    }
}

// Modal pour les étapes de workflow
@Component({
    selector: 'app-etape-workflow-modal',
    standalone: true,
    imports: [
        CommonModule,
        ReactiveFormsModule,
        MatFormFieldModule,
        MatInputModule,
        MatSelectModule,
        MatButtonModule,
        MatIconModule,
        MatDialogModule
    ],
    template: `
        <h2 mat-dialog-title>{{data.etape ? 'Modifier' : 'Ajouter'}} une étape</h2>
        <mat-dialog-content>
            <form [formGroup]="form" class="etape-form">
                <mat-form-field appearance="outline" class="full-width">
                    <mat-label>Nom de l'étape</mat-label>
                    <input matInput formControlName="nom" placeholder="Ex: Validation chef de service">
                </mat-form-field>

                <mat-form-field appearance="outline" class="full-width">
                    <mat-label>Niveau</mat-label>
                    <input matInput type="number" formControlName="niveau" min="1">
                </mat-form-field>

                <mat-form-field appearance="outline" class="full-width">
                    <mat-label>Délai max (jours)</mat-label>
                    <input matInput type="number" formControlName="delaiMaxJours" min="1">
                </mat-form-field>

                <mat-form-field appearance="outline" class="full-width">
                    <mat-label>Rôle du validateur</mat-label>
                    <mat-select formControlName="roleValidateur">
                        <mat-option value="ADMIN">Administrateur</mat-option>
                        <mat-option value="VALIDATEUR">Validateur</mat-option>
                        <mat-option value="CHEF_SERVICE">Chef de service</mat-option>
                        <mat-option value="SUPERVISEUR">Superviseur</mat-option>
                        <mat-option value="GESTIONNAIRE">Gestionnaire</mat-option>
                        <mat-option value="AUTRE">Autre...</mat-option>
                    </mat-select>
                </mat-form-field>
                <mat-form-field appearance="outline" class="full-width" *ngIf="form.get('roleValidateur')?.value === 'AUTRE'">
                    <mat-label>Rôle personnalisé</mat-label>
                    <input matInput formControlName="roleValidateurCustom" placeholder="Saisissez le rôle">
                </mat-form-field>
            </form>
        </mat-dialog-content>
        <mat-dialog-actions align="end">
            <button mat-button (click)="cancel()">Annuler</button>
            <button mat-raised-button color="primary" (click)="save()" [disabled]="!form.valid">
                <mat-icon>save</mat-icon>
                Enregistrer
            </button>
        </mat-dialog-actions>
    `,
    styles: [`
        .etape-form { display: flex; flex-direction: column; gap: 8px; min-width: 400px; }
        .full-width { width: 100%; }
    `]
})
export class EtapeWorkflowModalComponent {
    form: FormGroup;

    constructor(
        private fb: FormBuilder,
        public dialogRef: MatDialogRef<EtapeWorkflowModalComponent>,
        @Inject(MAT_DIALOG_DATA) public data: { etape?: EtapeWorkflow; typeDocumentId: number }
    ) {
        const initialRole = data.etape?.roleValidateur || 'VALIDATEUR';
        const predefinedRoles = ['ADMIN', 'VALIDATEUR', 'DEMANDEUR', 'CHEF_SERVICE', 'SUPERVISEUR', 'GESTIONNAIRE'];
        const isCustomRole = !predefinedRoles.includes(initialRole);
        this.form = this.fb.group({
            id: [data.etape?.id || null],
            nom: [data.etape?.nom || '', Validators.required],
            niveau: [data.etape?.niveau || 1, Validators.required],
            delaiMaxJours: [data.etape?.delaiMaxJours || 5],
            roleValidateur: [isCustomRole ? 'AUTRE' : initialRole],
            roleValidateurCustom: [isCustomRole ? initialRole : ''],
            typeDocumentId: [data.typeDocumentId]
        });
    }

    save() {
        const value = { ...this.form.value };
        if (value.roleValidateur === 'AUTRE') {
            value.roleValidateur = value.roleValidateurCustom?.trim() || 'AUTRE';
        }
        delete value.roleValidateurCustom;
        this.dialogRef.close(value);
    }

    cancel() {
        this.dialogRef.close();
    }
}

// Modal pour les pièces requises
@Component({
    selector: 'app-piece-requise-modal',
    standalone: true,
    imports: [
        CommonModule,
        ReactiveFormsModule,
        MatFormFieldModule,
        MatInputModule,
        MatSelectModule,
        MatButtonModule,
        MatIconModule,
        MatCheckboxModule,
        MatDialogModule
    ],
    template: `
        <h2 mat-dialog-title>{{data.piece ? 'Modifier' : 'Ajouter'}} une pièce requise</h2>
        <mat-dialog-content>
            <form [formGroup]="form" class="piece-form">
                <mat-form-field appearance="outline" class="full-width">
                    <mat-label>Nom de la pièce</mat-label>
                    <input matInput formControlName="nom" placeholder="Ex: Photo d'identité, Relevé de compte...">
                </mat-form-field>

                <mat-form-field appearance="outline" class="full-width">
                    <mat-label>Description</mat-label>
                    <textarea matInput formControlName="description" rows="2"></textarea>
                </mat-form-field>

                <mat-form-field appearance="outline" class="full-width">
                    <mat-label>Formats autorisés</mat-label>
                    <input matInput formControlName="formatAutorise" placeholder="Ex: PDF, JPEG, PNG">
                </mat-form-field>

                <mat-form-field appearance="outline" class="full-width">
                    <mat-label>Taille max (Mo)</mat-label>
                    <input matInput type="number" formControlName="tailleMaxMo" min="1">
                </mat-form-field>

                <mat-checkbox formControlName="obligatoire">Pièce obligatoire</mat-checkbox>
            </form>
        </mat-dialog-content>
        <mat-dialog-actions align="end">
            <button mat-button (click)="cancel()">Annuler</button>
            <button mat-raised-button color="primary" (click)="save()" [disabled]="!form.valid">
                <mat-icon>save</mat-icon>
                Enregistrer
            </button>
        </mat-dialog-actions>
    `,
    styles: [`
        .piece-form { display: flex; flex-direction: column; gap: 8px; min-width: 400px; }
        .full-width { width: 100%; }
    `]
})
export class PieceRequiseModalComponent {
    form: FormGroup;

    constructor(
        private fb: FormBuilder,
        public dialogRef: MatDialogRef<PieceRequiseModalComponent>,
        @Inject(MAT_DIALOG_DATA) public data: { piece?: any; typeDocumentId: number }
    ) {
        this.form = this.fb.group({
            id: [data.piece?.id || null],
            nom: [data.piece?.nom || '', Validators.required],
            description: [data.piece?.description || ''],
            formatAutorise: [data.piece?.formatAutorise || ''],
            tailleMaxMo: [data.piece?.tailleMaxMo || 10],
            obligatoire: [data.piece?.obligatoire || false],
            typeDocumentId: [data.typeDocumentId]
        });
    }

    save() {
        this.dialogRef.close(this.form.value);
    }

    cancel() {
        this.dialogRef.close();
    }
}

// Page principale admin type documents
@Component({
    selector: 'app-admin-type-documents',
    standalone: true,
    imports: [
        CommonModule,
        RouterModule,
        ReactiveFormsModule,
        MatCardModule,
        MatButtonModule,
        MatIconModule,
        MatFormFieldModule,
        MatInputModule,
        MatSelectModule,
        MatTableModule,
        MatChipsModule,
        MatDialogModule,
        MatCheckboxModule,
        MatTabsModule,
        MatListModule,
        MatSnackBarModule,
        ConfirmDialogComponent
    ],
    template: `
        <div class="container">
            <div class="header">
                <h1>Gestion des Types de Documents</h1>
                <button mat-raised-button color="primary" (click)="openCreateDialog()">
                    <mat-icon>add</mat-icon>
                    Nouveau type document
                </button>
            </div>

            <div class="types-list" *ngIf="!selectedType">
                <mat-card class="type-card" *ngFor="let type of typesDocuments" (click)="selectType(type)">
                    <mat-card-header>
                        <mat-card-title>{{type.libelle}}</mat-card-title>
                        <mat-card-subtitle>{{type.categorie}} - {{type.service}}</mat-card-subtitle>
                    </mat-card-header>
                    <mat-card-content>
                        <p>{{type.description}}</p>
                        <div class="type-stats">
                            <mat-chip-set>
                                <mat-chip>{{type.champsFormulaire?.length || 0}} champs</mat-chip>
                                <mat-chip>{{type.etapesWorkflow?.length || 0}} étapes</mat-chip>
                            </mat-chip-set>
                        </div>
                    </mat-card-content>
                </mat-card>

                <div *ngIf="typesDocuments.length === 0" class="empty-state">
                    <mat-icon>folder_open</mat-icon>
                    <p>Aucun type de document défini</p>
                    <p>Cliquez sur "Nouveau type document" pour commencer</p>
                </div>
            </div>

            <!-- Détails du type document sélectionné -->
            <div class="type-details" *ngIf="selectedType">
                <div class="header">
                    <button mat-icon-button (click)="selectedType = null">
                        <mat-icon>arrow_back</mat-icon>
                    </button>
                    <div class="header-content">
                        <h1>{{selectedType.libelle}}</h1>
                        <p>{{selectedType.description}}</p>
                    </div>
                    <button mat-raised-button color="warn" (click)="deleteType()" *ngIf="selectedType?.id != null && selectedType.id > 0">
                        <mat-icon>delete</mat-icon>
                        Supprimer
                    </button>
                </div>

                <mat-tab-group>
                    <mat-tab label="Informations">
                        <div class="tab-content">
                            <form [formGroup]="editForm" class="info-form">
                                <mat-form-field appearance="outline">
                                    <mat-label>Libellé</mat-label>
                                    <input matInput formControlName="libelle">
                                </mat-form-field>

                                <mat-form-field appearance="outline">
                                    <mat-label>Description</mat-label>
                                    <textarea matInput formControlName="description" rows="3"></textarea>
                                </mat-form-field>

                                <mat-form-field appearance="outline">
                                    <mat-label>Catégorie</mat-label>
                                    <mat-select formControlName="categorie">
                                        <mat-option value="Administratif">Administratif</mat-option>
                                        <mat-option value="Technique">Technique</mat-option>
                                        <mat-option value="Ressources Humaines">Ressources Humaines</mat-option>
                                        <mat-option value="Finance">Finance</mat-option>
                                    </mat-select>
                                </mat-form-field>

                                <mat-form-field appearance="outline">
                                    <mat-label>Service</mat-label>
                                    <input matInput formControlName="service">
                                </mat-form-field>

                                <button mat-raised-button color="primary" (click)="saveType()">
                                    <mat-icon>save</mat-icon>
                                    Enregistrer
                                </button>

                                <hr class="section-divider">

                                <h3>Modèle de document PDF</h3>
                                <p class="template-hint" *ngIf="editForm.get('modelePdf')?.value">
                                    Fichier actuel : {{editForm.get('modelePdf')?.value | slice:editForm.get('modelePdf')?.value?.lastIndexOf('/') + 1}}
                                </p>
                                <div class="template-upload">
                                    <input type="file" #fileInput
                                           accept=".docx"
                                           (change)="onTemplateSelected($event)"
                                           style="display: none">
                                    <button mat-stroked-button color="primary" type="button" (click)="fileInput.click()">
                                        <mat-icon>upload_file</mat-icon>
                                        {{editForm.get('modelePdf')?.value ? 'Remplacer le modèle' : 'Uploader un modèle .docx'}}
                                    </button>
                                    <span class="upload-status" *ngIf="uploadingTemplate">
                                        <mat-icon class="spin">sync</mat-icon>
                                        Upload en cours...
                                    </span>
                                </div>
                            </form>
                        </div>
                    </mat-tab>

                    <mat-tab label="Champs du formulaire">
                        <div class="tab-content">
                            <div class="section-header">
                                <h3>Champs de formulaire</h3>
                                <button mat-button color="primary" (click)="openChampModal()">
                                    <mat-icon>add</mat-icon>
                                    Ajouter
                                </button>
                            </div>

                            <mat-list>
                                <mat-list-item *ngFor="let champ of selectedType.champsFormulaire || []">
                                    <mat-icon matListItemIcon>text_fields</mat-icon>
                                    <div matListItemTitle>{{champ.nom}}</div>
                                    <div matListItemLine>
                                        {{champ.typeChamp}} {{champ.obligatoire ? '(Obligatoire)' : ''}}
                                    </div>
                                    <button mat-icon-button (click)="openChampModal(champ)">
                                        <mat-icon>edit</mat-icon>
                                    </button>
                                </mat-list-item>
                                <p *ngIf="!selectedType.champsFormulaire?.length" class="empty-list">
                                    Aucun champ défini. Cliquez sur "Ajouter".
                                </p>
                            </mat-list>
                        </div>
                    </mat-tab>

                    <mat-tab label="Étapes de validation">
                        <div class="tab-content">
                            <div class="section-header">
                                <h3>Étapes de workflow</h3>
                                <button mat-button color="primary" (click)="openEtapeModal()">
                                    <mat-icon>add</mat-icon>
                                    Ajouter
                                </button>
                            </div>

                            <mat-list>
                                <mat-list-item *ngFor="let etape of selectedType.etapesWorkflow || []">
                                    <mat-icon matListItemIcon>linear_scale</mat-icon>
                                    <div matListItemTitle>{{etape.nom}} (Niveau {{etape.niveau}})</div>
                                    <div matListItemLine>
                                        {{etape.roleValidateur}} - {{etape.delaiMaxJours}} jours
                                    </div>
                                    <button mat-icon-button (click)="openEtapeModal(etape)">
                                        <mat-icon>edit</mat-icon>
                                    </button>
                                </mat-list-item>
                                <p *ngIf="!selectedType.etapesWorkflow?.length" class="empty-list">
                                    Aucune étape définie. Cliquez sur "Ajouter".
                                </p>
                            </mat-list>
                        </div>
                    </mat-tab>

                    <mat-tab label="Pièces requises">
                        <div class="tab-content">
                            <div class="section-header">
                                <h3>Pièces requises</h3>
                                <button mat-button color="primary" (click)="openPieceRequiseModal()">
                                    <mat-icon>add</mat-icon>
                                    Ajouter
                                </button>
                            </div>

                            <mat-list>
                                <mat-list-item *ngFor="let piece of selectedType.piecesRequises || []">
                                    <mat-icon matListItemIcon>attach_file</mat-icon>
                                    <div matListItemTitle>{{piece.nom}}</div>
                                    <div matListItemLine>
                                        {{piece.formatAutorise}} - {{piece.tailleMaxMo}} Mo
                                        {{piece.obligatoire ? '(Obligatoire)' : ''}}
                                    </div>
                                    <button mat-icon-button (click)="openPieceRequiseModal(piece)">
                                        <mat-icon>edit</mat-icon>
                                    </button>
                                </mat-list-item>
                                <p *ngIf="!selectedType.piecesRequises?.length" class="empty-list">
                                    Aucune pièce requise définie. Cliquez sur "Ajouter".
                                </p>
                            </mat-list>
                        </div>
                    </mat-tab>
                </mat-tab-group>
            </div>
        </div>
    `,
    styles: [`
        .container { padding: 20px; }
        .header { display: flex; align-items: center; justify-content: space-between; margin-bottom: 20px; }
        .header h1 { margin: 0; }
        .types-list { display: grid; grid-template-columns: repeat(auto-fill, minmax(300px, 1fr)); gap: 16px; }
        .type-card { cursor: pointer; transition: transform 0.2s; }
        .type-card:hover { transform: translateY(-4px); }
        .type-stats { margin-top: 12px; }
        .empty-state { text-align: center; padding: 60px 20px; color: #666; }
        .empty-state mat-icon { font-size: 64px; width: 64px; height: 64px; }
        .type-details { background: white; border-radius: 8px; padding: 20px; }
        .tab-content { padding: 20px 0; }
        .info-form { display: flex; flex-direction: column; gap: 16px; max-width: 500px; }
        .section-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 16px; }
        .section-header h3 { margin: 0; }
        .empty-list { color: #999; font-style: italic; padding: 16px; }
        .section-divider { margin: 24px 0; border: none; border-top: 1px solid #e0e0e0; }
        .template-hint { color: #666; font-size: 0.85rem; margin: 8px 0; }
        .template-upload { display: flex; align-items: center; gap: 12px; margin-top: 8px; }
        .upload-status { display: flex; align-items: center; gap: 6px; color: #7c3aed; font-size: 0.9rem; }
        .spin { animation: spin 1s linear infinite; }
        @keyframes spin { from { transform: rotate(0deg); } to { transform: rotate(360deg); } }
    `]
})
export class AdminTypeDocumentsComponent implements OnInit {
    typesDocuments: TypeDocument[] = [];
    selectedType: TypeDocument | null = null;
    editForm: FormGroup;

    private apiUrl = environment.apiUrl;

    private currentUserId = '1';

    uploadingTemplate = false;

    constructor(
        private http: HttpClient,
        private authService: AuthService,
        private fb: FormBuilder,
        private dialog: MatDialog,
        private snackBar: MatSnackBar,
        private router: Router
    ) {
        this.editForm = this.fb.group({
            id: [null],
            libelle: ['', Validators.required],
            description: [''],
            categorie: [''],
            service: [''],
            modelePdf: ['']
        });
    }

    ngOnInit() {
        this.authService.getCurrentUser().pipe(take(1)).subscribe(user => {
            this.currentUserId = user?.id?.toString() || '1';
        });
        this.loadTypesDocuments();
    }

    loadTypesDocuments() {
        const request: Request<Partial<TypeDocument>> = {
            user: this.currentUserId,
            isSimpleLoading: false,
            data: { id: undefined } as any
        };
        
        console.log('Loading types with request:', request);
        
        this.http.post<Response<TypeDocument>>(`${this.apiUrl}/typeDocument/getByCriteria`, request)
            .pipe(
                map(response => {
                    console.log('Types response:', response);
                    return response.items || [];
                }),
                catchError(err => {
                    console.error('Load error:', err);
                    return of([]);
                })
            )
            .subscribe(types => {
                console.log('Found types:', types.length);
                const detailedRequests = types.map(type => 
                    forkJoin({
                        champs: this.getChamps(type.id),
                        etapes: this.getEtapes(type.id),
                        pieces: this.getPieces(type.id)
                    }).pipe(
                        map(({ champs, etapes, pieces }) => ({
                            ...type,
                            champsFormulaire: champs,
                            etapesWorkflow: etapes,
                            piecesRequises: pieces
                        }))
                    )
                );
                forkJoin(detailedRequests).subscribe(detailedTypes => {
                    this.typesDocuments = detailedTypes;
                });
            });
    }

    private getChamps(typeDocumentId: number): Observable<ChampFormulaire[]> {
        const request = {
            user: this.currentUserId,
            isSimpleLoading: false,
            data: { typeDocumentId }
        };
        return this.http.post<Response<ChampFormulaire>>(`${this.apiUrl}/champFormulaire/getByCriteria`, request)
            .pipe(map(r => r.items || []));
    }

    private getEtapes(typeDocumentId: number): Observable<EtapeWorkflow[]> {
        const request = {
            user: this.currentUserId,
            isSimpleLoading: false,
            data: { typeDocumentId }
        };
        return this.http.post<Response<EtapeWorkflow>>(`${this.apiUrl}/etapeWorkflow/getByCriteria`, request)
            .pipe(map(r => r.items || []));
    }

    private getPieces(typeDocumentId: number): Observable<any[]> {
        const request = {
            user: this.currentUserId,
            isSimpleLoading: false,
            data: { typeDocumentId }
        };
        return this.http.post<Response<any>>(`${this.apiUrl}/pieceRequise/getByCriteria`, request)
            .pipe(map(r => r.items || []));
    }

    selectType(type: TypeDocument) {
        this.selectedType = type;
        this.editForm.patchValue({
            id: type.id,
            libelle: type.libelle,
            description: type.description,
            categorie: type.categorie,
            service: type.service,
            modelePdf: type.modelePdf || ''
        });
    }

    openCreateDialog() {
        this.selectedType = {
            id: 0,
            libelle: '',
            description: '',
            categorie: '',
            service: '',
            modelePdf: '',
            champsFormulaire: [],
            etapesWorkflow: [],
            piecesRequises: []
        } as TypeDocument;
        this.editForm.reset({ id: null, libelle: '', description: '', categorie: '', service: '', modelePdf: '' });
    }

    onTemplateSelected(event: Event) {
        const input = event.target as HTMLInputElement;
        if (!input.files || input.files.length === 0 || !this.selectedType?.id) return;

        const file = input.files[0];
        if (!file.name.toLowerCase().endsWith('.docx')) {
            this.snackBar.open('Seuls les fichiers .docx sont acceptés', 'Fermer', { duration: 3000 });
            return;
        }

        this.uploadingTemplate = true;
        const formData = new FormData();
        formData.append('file', file);

        this.http.post(`${this.apiUrl}/typeDocument/upload-template/${this.selectedType.id}`, formData)
            .subscribe({
                next: (response: any) => {
                    this.uploadingTemplate = false;
                    if (!response.hasError) {
                        this.snackBar.open('Modèle uploadé avec succès!', 'Fermer', { duration: 3000 });
                        if (this.selectedType) {
                            this.selectedType.modelePdf = response.filePath;
                            this.editForm.patchValue({ modelePdf: response.filePath });
                        }
                    } else {
                        this.snackBar.open('Erreur: ' + (response.message || 'Erreur'), 'Fermer', { duration: 5000 });
                    }
                },
                error: (err) => {
                    this.uploadingTemplate = false;
                    this.snackBar.open('Erreur serveur lors de l\'upload', 'Fermer', { duration: 3000 });
                    console.error('Upload error:', err);
                }
            });
    }

    saveType() {
        const data = this.editForm.value;
        const isNew = !data.id || data.id === 0;
        
        // Le backend attend un tableau "datas", pas un objet "data"
        const request: Request<any> = {
            user: this.currentUserId,
            isSimpleLoading: false,
            datas: [{
                ...data,
                id: isNew ? null : data.id
            }]
        };

        const endpoint = isNew ? 'create' : 'update';
        console.log('Saving typeDocument:', endpoint, request);
        
        this.http.post<Response<any>>(`${this.apiUrl}/typeDocument/${endpoint}`, request)
            .subscribe({
                next: (response) => {
                    console.log('Save response:', response);
                    if (!response.hasError) {
                        this.snackBar.open('Type document enregistré!', 'Fermer', { duration: 3000 });
                        if (isNew) {
                            this.selectedType = null;
                        } else {
                            const typeId = data.id;
                            this.loadTypesDocuments();
                            setTimeout(() => {
                                const updated = this.typesDocuments.find(t => t.id === typeId);
                                if (updated) this.selectType(updated);
                            }, 100);
                        }
                    } else {
                        this.snackBar.open('Erreur: ' + (response.status?.message || 'Erreur desconocida'), 'Fermer', { duration: 5000 });
                    }
                },
                error: (err) => {
                    console.error('Save error:', err);
                    this.snackBar.open('Erreur serveur: ' + (err.message || ''), 'Fermer', { duration: 3000 });
                }
            });
    }

    deleteType() {
        if (!this.selectedType?.id) return;
        
        const dialogRef = this.dialog.open(ConfirmDialogComponent, {
            data: {
                title: 'Supprimer le type document',
                message: `Êtes-vous sûr de vouloir supprimer "${this.selectedType.libelle}" ?`,
                subMessage: 'Cette action supprimera également toutes les étapes et champs associés.',
                confirmText: 'Supprimer',
                icon: 'warning'
            }
        });

        dialogRef.afterClosed().subscribe(confirmed => {
            if (!confirmed) return;
            
            this.http.post<Response<any>>(`${this.apiUrl}/typeDocument/delete`, {
                user: this.currentUserId,
                isSimpleLoading: false,
                datas: [{ id: this.selectedType!.id }]
            }).subscribe({
                next: (response) => {
                    console.log('Delete response:', response);
                    this.snackBar.open('Type document supprimé', 'Fermer', { duration: 3000 });
                    this.selectedType = null;
                    this.loadTypesDocuments();
                },
                error: (err) => {
                    console.error('Delete error:', err);
                    this.snackBar.open('Erreur serveur', 'Fermer', { duration: 3000 });
                }
            });
        });
    }

    openChampModal(champ?: ChampFormulaire) {
        const dialogRef = this.dialog.open(ChampFormulaireModalComponent, {
            data: { champ, typeDocumentId: this.selectedType?.id }
        });

        dialogRef.afterClosed().subscribe(result => {
            if (result && this.selectedType?.id) {
                this.saveEntity('champFormulaire', { ...result, typeDocumentId: this.selectedType.id });
            }
        });
    }

    openEtapeModal(etape?: EtapeWorkflow) {
        const dialogRef = this.dialog.open(EtapeWorkflowModalComponent, {
            data: { etape, typeDocumentId: this.selectedType?.id }
        });

        dialogRef.afterClosed().subscribe(result => {
            if (result && this.selectedType?.id) {
                this.saveEntity('etapeWorkflow', { ...result, typeDocumentId: this.selectedType.id });
            }
        });
    }

    openPieceRequiseModal(piece?: any) {
        const dialogRef = this.dialog.open(PieceRequiseModalComponent, {
            data: { piece, typeDocumentId: this.selectedType?.id }
        });

        dialogRef.afterClosed().subscribe(result => {
            if (!result) return;
            
            if (!this.selectedType?.id) {
                this.snackBar.open('Erreur: Sélectionnez d\'abord un type document', 'Fermer', { duration: 3000 });
                return;
            }
            
            const pieceData = {
                id: piece?.id || null,
                nom: result.nom,
                description: result.description,
                formatAutorise: result.formatAutorise,
                tailleMaxMo: result.tailleMaxMo,
                obligatoire: result.obligatoire === true,
                typeDocumentId: this.selectedType.id
            };
            
            const isNew = !pieceData.id;
            const request: Request<any> = {
                user: this.currentUserId,
                isSimpleLoading: false,
                datas: [pieceData]
            };
            
            console.log('Saving pieceRequise:', isNew ? 'create' : 'update', request);
            
            this.http.post<Response<any>>(`${this.apiUrl}/pieceRequise/${isNew ? 'create' : 'update'}`, request)
                .subscribe({
                    next: (response) => {
                        console.log('PieceRequise save response:', response);
                        if (!response.hasError) {
                            this.snackBar.open('Pièce requise enregistrée!', 'Fermer', { duration: 3000 });
                            this.loadTypesDocuments();
                            const typeId = this.selectedType?.id;
                            setTimeout(() => {
                                const updated = this.typesDocuments.find(t => t.id === typeId);
                                if (updated) this.selectType(updated);
                            }, 100);
                        } else {
                            this.snackBar.open('Erreur: ' + (response.status?.message || 'Erreur'), 'Fermer', { duration: 5000 });
                        }
                    },
                    error: (err) => {
                        console.error('PieceRequise save error:', err);
                        this.snackBar.open('Erreur serveur', 'Fermer', { duration: 3000 });
                    }
                });
        });
    }

    private saveEntity(type: string, data: any, callback?: () => void) {
        const isNew = !data.id;
        const request: Request<any> = {
            user: this.currentUserId,
            isSimpleLoading: false,
            datas: [data]
        };
        
        console.log('Saving entity:', type, isNew, request);
        
        this.http.post<Response<any>>(`${this.apiUrl}/${type}/${isNew ? 'create' : 'update'}`, request)
            .subscribe({
                next: (response) => {
                    console.log('Entity save response:', response);
                    if (!response.hasError) {
                        this.snackBar.open('Élément enregistré!', 'Fermer', { duration: 3000 });
                        this.loadTypesDocuments();
                        const typeId = data.typeDocumentId;
                        setTimeout(() => {
                            const updated = this.typesDocuments.find(t => t.id === typeId);
                            if (updated) this.selectType(updated);
                            if (callback) callback();
                        }, 100);
                    } else {
                        this.snackBar.open('Erreur: ' + (response.status?.message || 'Erreur'), 'Fermer', { duration: 3000 });
                    }
                },
                error: (err) => {
                    console.error('Entity save error:', err);
                    this.snackBar.open('Erreur serveur', 'Fermer', { duration: 3000 });
                }
            });
    }
}