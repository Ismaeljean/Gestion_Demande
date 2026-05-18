import { Component, OnInit, ViewChild, TemplateRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule, Router } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatChipsModule } from '@angular/material/chips';
import { MatDialogModule, MatDialog } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { FormsModule } from '@angular/forms';
import { MatSnackBar } from '@angular/material/snack-bar';
import { of } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { EtapeValidation } from '../../models/demande.model';
import { ValidationService } from '../../services/validation.service';

@Component({
    selector: 'app-validation',
    standalone: true,
    imports: [
        CommonModule, RouterModule,
        MatCardModule, MatButtonModule, MatIconModule, MatChipsModule,
        MatDialogModule, MatFormFieldModule, MatInputModule, FormsModule
    ],
    template: `
        <div class="container">
            <div class="header">
                <h1>Validation des demandes</h1>
                <p>Gérez les demandes en attente de validation</p>
            </div>

            <div class="pending-section">
                <mat-card>
                    <mat-card-header>
                        <mat-card-title>En attente de validation</mat-card-title>
                        <mat-card-subtitle>{{validations.length}} demande(s) en attente</mat-card-subtitle>
                    </mat-card-header>
                    <mat-card-content>
                        <div class="validation-list" *ngIf="validations.length > 0">
                            <div class="validation-item" *ngFor="let v of validations">
                                <div class="item-header">
                                    <div class="item-ref" (click)="goToDemande(v.demandeId)">
                                        {{v.demandeNumeroReference || ('Demande #' + v.demandeId)}}
                                    </div>
                                    <mat-chip class="status-pending">En attente</mat-chip>
                                </div>
                                <div class="item-body">
                                    <div class="item-row">
                                        <span class="label">Étape :</span>
                                        <span>{{v.etapeWorkflowNom || ('Niveau ' + v.niveau)}}</span>
                                    </div>
                                    <div class="item-row">
                                        <span class="label">Niveau :</span>
                                        <span>{{v.niveau}}</span>
                                    </div>
                                    <div class="item-row" *ngIf="v.demandeurNom || v.demandeurPrenom">
                                        <span class="label">Demandeur :</span>
                                        <span>{{v.demandeurNom}} {{v.demandeurPrenom}}</span>
                                    </div>
                                    <div class="item-row" *ngIf="v.dateDebut">
                                        <span class="label">Date début :</span>
                                        <span>{{v.dateDebut | date:'dd/MM/yyyy HH:mm'}}</span>
                                    </div>
                                </div>
                                <div class="item-actions">
                                    <button mat-raised-button color="primary" (click)="openApproveDialog(v)">
                                        <mat-icon>check_circle</mat-icon>
                                        Approuver
                                    </button>
                                    <button mat-raised-button color="warn" (click)="openRejectDialog(v)">
                                        <mat-icon>cancel</mat-icon>
                                        Rejeter
                                    </button>
                                </div>
                            </div>
                        </div>
                        <div class="empty-state" *ngIf="validations.length === 0">
                            <mat-icon class="empty-icon">check_circle</mat-icon>
                            <div class="empty-title">Aucune validation en attente</div>
                            <div class="empty-description">Toutes les demandes ont été traitées.</div>
                        </div>
                    </mat-card-content>
                </mat-card>
            </div>
        </div>

        <ng-template #dialogTemplate>
            <h2 mat-dialog-title>{{dialogTitle}}</h2>
            <mat-dialog-content>
                <p>{{dialogMessage}}</p>
                <mat-form-field appearance="fill" class="full-width" *ngIf="dialogShowComment">
                    <mat-label>Commentaire</mat-label>
                    <textarea matInput [(ngModel)]="dialogComment" rows="3" placeholder="Saisissez votre commentaire"></textarea>
                </mat-form-field>
            </mat-dialog-content>
            <mat-dialog-actions align="end">
                <button mat-button (click)="cancelDialog()">Annuler</button>
                <button mat-raised-button [color]="dialogColor" [disabled]="dialogShowComment && !dialogComment.trim()" (click)="confirmDialog()">
                    {{dialogConfirmLabel}}
                </button>
            </mat-dialog-actions>
        </ng-template>
    `,
    styles: [`
        .container { max-width: 1200px; margin: 0 auto; padding: 20px; }
        .header { margin-bottom: 30px; }
        .header h1 { margin: 0 0 8px 0; color: #333; }
        .header p { margin: 0; color: #666; }
        .validation-list { display: flex; flex-direction: column; gap: 16px; }
        .validation-item {
            border: 1px solid #e0e0e0; border-radius: 8px; padding: 16px;
        }
        .item-header {
            display: flex; justify-content: space-between; align-items: center; margin-bottom: 12px;
        }
        .item-ref {
            font-weight: 600; cursor: pointer; color: #2196f3; font-size: 15px;
        }
        .item-ref:hover { text-decoration: underline; }
        .item-body { margin-bottom: 12px; }
        .item-row { margin-bottom: 4px; color: #666; font-size: 14px; }
        .label { font-weight: 500; color: #333; margin-right: 8px; }
        .item-actions { display: flex; gap: 12px; }
        .status-pending {
            background-color: #fff3e0 !important; color: #e65100 !important;
        }
        .full-width { width: 100%; }
        .empty-state { text-align: center; padding: 60px 20px; }
        .empty-icon { font-size: 64px; color: #e0e0e0; margin-bottom: 16px; }
        .empty-title { font-size: 18px; font-weight: 500; margin-bottom: 8px; color: #666; }
        .empty-description { color: #999; margin-bottom: 24px; }
    `]
})
export class ValidationComponent implements OnInit {
    @ViewChild('dialogTemplate') dialogTemplate!: TemplateRef<any>;

    validations: EtapeValidation[] = [];

    dialogTitle = '';
    dialogMessage = '';
    dialogConfirmLabel = '';
    dialogShowComment = false;
    dialogColor: 'primary' | 'warn' = 'primary';
    dialogComment = '';
    private currentValidation?: EtapeValidation;
    private dialogAction: 'approve' | 'reject' = 'approve';

    constructor(
        private validationService: ValidationService,
        private snackBar: MatSnackBar,
        private dialog: MatDialog,
        private router: Router
    ) {}

    ngOnInit(): void {
        this.loadPendingValidations();
    }

    private loadPendingValidations(): void {
        this.validationService.getPending().pipe(
            catchError(err => {
                this.snackBar.open(`Erreur: ${err.message}`, 'Fermer', { duration: 5000 });
                return of([]);
            })
        ).subscribe(validations => {
            this.validations = validations;
        });
    }

    openApproveDialog(validation: EtapeValidation): void {
        this.currentValidation = validation;
        this.dialogAction = 'approve';
        this.dialogTitle = 'Approuver la validation';
        this.dialogMessage = `Confirmez-vous l'approbation de l'étape de validation pour la demande ${validation.demandeNumeroReference || ('#' + validation.demandeId)} ?`;
        this.dialogConfirmLabel = 'Approuver';
        this.dialogColor = 'primary';
        this.dialogShowComment = false;
        this.dialogComment = '';
        this.dialog.open(this.dialogTemplate, { width: '450px' });
    }

    openRejectDialog(validation: EtapeValidation): void {
        this.currentValidation = validation;
        this.dialogAction = 'reject';
        this.dialogTitle = 'Rejeter la validation';
        this.dialogMessage = `Voulez-vous rejeter l'étape de validation pour la demande ${validation.demandeNumeroReference || ('#' + validation.demandeId)} ? Un commentaire est obligatoire.`;
        this.dialogConfirmLabel = 'Rejeter';
        this.dialogColor = 'warn';
        this.dialogShowComment = true;
        this.dialogComment = '';
        this.dialog.open(this.dialogTemplate, { width: '450px' });
    }

    cancelDialog(): void {
        this.dialog.closeAll();
    }

    confirmDialog(): void {
        if (!this.currentValidation) return;
        const id = this.currentValidation.id;
        if (!id) return;

        if (this.dialogAction === 'approve') {
            this.validationService.approve(id, this.dialogComment || undefined).pipe(
                catchError(err => {
                    this.snackBar.open(`Erreur: ${err.message}`, 'Fermer', { duration: 5000 });
                    return of(null);
                })
            ).subscribe(() => {
                this.snackBar.open('Validation approuvée avec succès', 'Fermer', { duration: 3000 });
                this.dialog.closeAll();
                this.loadPendingValidations();
            });
        } else if (this.dialogAction === 'reject') {
            if (!this.dialogComment.trim()) {
                this.snackBar.open('Le commentaire est obligatoire pour le rejet', 'Fermer', { duration: 3000 });
                return;
            }
            this.validationService.reject(id, this.dialogComment).pipe(
                catchError(err => {
                    this.snackBar.open(`Erreur: ${err.message}`, 'Fermer', { duration: 5000 });
                    return of(null);
                })
            ).subscribe(() => {
                this.snackBar.open('Validation rejetée', 'Fermer', { duration: 3000 });
                this.dialog.closeAll();
                this.loadPendingValidations();
            });
        }
    }

    goToDemande(demandeId?: number): void {
        if (demandeId) {
            this.router.navigate(['/request', demandeId]);
        }
    }
}

