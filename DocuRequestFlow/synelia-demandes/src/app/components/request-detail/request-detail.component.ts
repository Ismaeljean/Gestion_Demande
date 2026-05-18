import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatChipsModule } from '@angular/material/chips';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MatTableModule } from '@angular/material/table';
import { Observable, of } from 'rxjs';
import { switchMap, catchError, map } from 'rxjs/operators';
import { Demande, StatutDemande, ValeurChamp, PieceJointe, EtapeValidation, HistoriqueAction } from '../../models';
import { DemandeService } from '../../services/demande.service';
import { environment } from '../../../environments/environment';

@Component({
    selector: 'app-request-detail',
    standalone: true,
    imports: [
        CommonModule,
        RouterModule,
        MatCardModule,
        MatButtonModule,
        MatIconModule,
        MatChipsModule,
        MatTableModule
    ],
    template: `
        <div class="container">
            <ng-container *ngIf="demande$ | async as demande; else loading">
                <button mat-stroked-button class="back-btn" routerLink="/dashboard">
                    <mat-icon>arrow_back</mat-icon>
                    Retour
                </button>

                <mat-card class="header-card">
                    <mat-card-header>
                        <div matCardAvatar class="header-icon">
                            <mat-icon>description</mat-icon>
                        </div>
                        <mat-card-title>Demande {{demande.numeroReference}}</mat-card-title>
                        <mat-card-subtitle>
                            <mat-chip [class]="'chip-' + (demande.statut || '').toLowerCase()">
                                {{getStatutLabel(demande.statut)}}
                            </mat-chip>
                        </mat-card-subtitle>
                    </mat-card-header>
                    <mat-card-actions align="end" class="header-actions">
                        <button *ngIf="demande.statut === 'VALIDE'"
                                mat-raised-button color="accent"
                                (click)="downloadPdf(demande.id)">
                            <mat-icon>picture_as_pdf</mat-icon>
                            Télécharger le document
                        </button>
                    </mat-card-actions>
                </mat-card>

                <div class="info-grid">
                    <mat-card class="info-card">
                        <mat-card-header><mat-card-title>Informations générales</mat-card-title></mat-card-header>
                        <mat-card-content>
                            <div class="info-row"><span class="label">Type document</span><span>{{demande.typeDocumentLibelle || 'N/A'}}</span></div>
                            <div class="info-row"><span class="label">Demandeur</span><span>{{demande.userNom || ''}} {{demande.userPrenom || ''}}</span></div>
                            <div class="info-row"><span class="label">Référence</span><span>{{demande.numeroReference}}</span></div>
                            <div class="info-row"><span class="label">Date création</span><span>{{demande.createdAt | date:'dd/MM/yyyy à HH:mm'}}</span></div>
                            <div class="info-row"><span class="label">Dernière màj</span><span>{{demande.updatedAt | date:'dd/MM/yyyy à HH:mm'}}</span></div>
                            <div class="info-row" *ngIf="demande.dateSoumission"><span class="label">Date soumission</span><span>{{demande.dateSoumission | date:'dd/MM/yyyy à HH:mm'}}</span></div>
                            <div class="info-row" *ngIf="demande.dateApprouve"><span class="label">Date validation</span><span>{{demande.dateApprouve | date:'dd/MM/yyyy à HH:mm'}}</span></div>
                            <div class="info-row" *ngIf="demande.dateRejet"><span class="label">Date rejet</span><span>{{demande.dateRejet | date:'dd/MM/yyyy à HH:mm'}}</span></div>
                            <div class="info-row" *ngIf="demande.commentaireDemandeur"><span class="label">Commentaire</span><span>{{demande.commentaireDemandeur}}</span></div>
                        </mat-card-content>
                    </mat-card>

                    <mat-card class="info-card" *ngIf="demande.valeursChamps && demande.valeursChamps.length > 0">
                        <mat-card-header><mat-card-title>Champs du formulaire</mat-card-title></mat-card-header>
                        <mat-card-content>
                            <div class="info-row" *ngFor="let vc of demande.valeursChamps">
                                <span class="label">{{vc.champFormulaireNom || 'Champ #' + vc.champFormulaireId}}</span>
                                <span>{{vc.valeur}}</span>
                            </div>
                        </mat-card-content>
                    </mat-card>
                </div>

                <mat-card class="section-card" *ngIf="demande.piecesJointes && demande.piecesJointes.length > 0">
                    <mat-card-header><mat-card-title>Pièces jointes</mat-card-title></mat-card-header>
                    <mat-card-content>
                        <div class="pj-list">
                            <div class="pj-item" *ngFor="let pj of demande.piecesJointes">
                                <mat-icon>insert_drive_file</mat-icon>
                                <a class="pj-link" [href]="apiUrl + '/pieceJointe/download/' + pj.id" target="_blank" rel="noopener">
                                    <span class="pj-name">{{pj.nomFichier}}</span>
                                </a>
                                <span class="pj-size" *ngIf="pj.tailleOctets">{{(pj.tailleOctets / 1024).toFixed(1)}} Ko</span>
                            </div>
                        </div>
                    </mat-card-content>
                </mat-card>

                <mat-card class="section-card" *ngIf="demande.etapeValidations && demande.etapeValidations.length > 0">
                    <mat-card-header><mat-card-title>Étapes de validation</mat-card-title></mat-card-header>
                    <mat-card-content>
                        <table mat-table [dataSource]="demande.etapeValidations" class="full-width">
                            <ng-container matColumnDef="niveau">
                                <th mat-header-cell *matHeaderCellDef>Niveau</th>
                                <td mat-cell *matCellDef="let e">N°{{e.niveau}}</td>
                            </ng-container>
                            <ng-container matColumnDef="etape">
                                <th mat-header-cell *matHeaderCellDef>Étape</th>
                                <td mat-cell *matCellDef="let e">{{e.etapeWorkflowNom || e.etapeWorkflowId}}</td>
                            </ng-container>
                            <ng-container matColumnDef="statut">
                                <th mat-header-cell *matHeaderCellDef>Statut</th>
                                <td mat-cell *matCellDef="let e">
                                    <mat-chip [class]="'chip-' + (e.statut || '').toLowerCase()">{{getValidationStatutLabel(e.statut)}}</mat-chip>
                                </td>
                            </ng-container>
                            <ng-container matColumnDef="validateur">
                                <th mat-header-cell *matHeaderCellDef>Validateur</th>
                                <td mat-cell *matCellDef="let e">{{e.userNom || e.userPrenom ? (e.userNom + ' ' + e.userPrenom) : 'N/A'}}</td>
                            </ng-container>
                            <ng-container matColumnDef="commentaire">
                                <th mat-header-cell *matHeaderCellDef>Commentaire</th>
                                <td mat-cell *matCellDef="let e">{{e.commentaire || '-'}}</td>
                            </ng-container>
                            <ng-container matColumnDef="date">
                                <th mat-header-cell *matHeaderCellDef>Date fin</th>
                                <td mat-cell *matCellDef="let e">{{(e.dateFin | date:'dd/MM/yyyy') || '-'}}</td>
                            </ng-container>

                            <tr mat-header-row *matHeaderRowDef="validationColumns"></tr>
                            <tr mat-row *matRowDef="let row; columns: validationColumns;"></tr>
                        </table>
                    </mat-card-content>
                </mat-card>

                <mat-card class="section-card" *ngIf="demande.historiqueAction && demande.historiqueAction.length > 0">
                    <mat-card-header><mat-card-title>Historique des actions</mat-card-title></mat-card-header>
                    <mat-card-content>
                        <div class="timeline">
                            <div class="timeline-item" *ngFor="let action of demande.historiqueAction">
                                <div class="timeline-bullet"></div>
                                <div class="timeline-body">
                                    <div class="timeline-date">{{action.dateAction | date:'dd/MM/yyyy à HH:mm'}}</div>
                                    <div class="timeline-action">
                                        <mat-chip [class]="'chip-action-' + (action.action || '').toLowerCase()">{{getActionLabel(action.action)}}</mat-chip>
                                    </div>
                                    <div class="timeline-comment" *ngIf="action.commentaire">{{action.commentaire}}</div>
                                </div>
                            </div>
                        </div>
                    </mat-card-content>
                </mat-card>
            </ng-container>

            <ng-template #loading>
                <div class="loading-state">
                    <mat-icon class="loading-icon">hourglass_empty</mat-icon>
                    <p>Chargement de la demande...</p>
                </div>
            </ng-template>
        </div>
    `,
    styles: [`
        .container { max-width: 900px; margin: 0 auto; padding: 20px; }
        .back-btn { margin-bottom: 16px; }
        .full-width { width: 100%; }

        .header-card { margin-bottom: 20px; }
        .header-card mat-card-actions { padding: 0 16px 16px; margin: 0; }
        .header-icon { display: flex; align-items: center; justify-content: center; color: #7c3aed; }

        .info-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 20px; margin-bottom: 20px; }
        @media (max-width: 768px) { .info-grid { grid-template-columns: 1fr; } }

        .info-card mat-card-header { padding-bottom: 0; }
        .info-row { display: flex; justify-content: space-between; padding: 8px 0; border-bottom: 1px solid #f1f5f9; }
        .info-row:last-child { border-bottom: none; }
        .info-row .label { font-weight: 500; color: #64748b; min-width: 140px; }
        .info-row span:last-child { text-align: right; color: #1e293b; }

        .section-card { margin-bottom: 20px; }

        .pj-list { display: flex; flex-direction: column; gap: 8px; }
        .pj-item { display: flex; align-items: center; gap: 12px; padding: 8px 12px; border-radius: 8px; background: #f8fafc; }
        .pj-item mat-icon { color: #7c3aed; }
        .pj-link { flex: 1; text-decoration: none; color: #1e293b; display: flex; align-items: center; }
        .pj-link:hover { color: #7c3aed; text-decoration: underline; }
        .pj-name { font-weight: 500; }
        .pj-size { color: #94a3b8; font-size: 0.85rem; }

        .timeline { position: relative; padding-left: 24px; }
        .timeline::before { content: ''; position: absolute; left: 8px; top: 0; bottom: 0; width: 2px; background: #e2e8f0; }
        .timeline-item { position: relative; padding: 0 0 24px 16px; }
        .timeline-item:last-child { padding-bottom: 0; }
        .timeline-bullet { position: absolute; left: -20px; top: 4px; width: 12px; height: 12px; border-radius: 50%; background: #7c3aed; border: 2px solid white; box-shadow: 0 0 0 2px #7c3aed; }
        .timeline-date { font-size: 0.85rem; color: #94a3b8; margin-bottom: 4px; }
        .timeline-action { margin-bottom: 4px; }
        .timeline-comment { color: #64748b; font-size: 0.9rem; }

        .loading-state { text-align: center; padding: 80px 20px; }
        .loading-icon { font-size: 48px; color: #e0e0e0; }

        .chip-valide, .chip-approuve { background: #dcfce7 !important; color: #166534 !important; }
        .chip-rejetee, .chip-rejete { background: #fef2f2 !important; color: #dc2626 !important; }
        .chip-en_attente, .chip-en-validation { background: #fef9c3 !important; color: #854d0e !important; }
        .chip-soumise, .chip-brouillon { background: #e0e7ff !important; color: #3730a3 !important; }
        .chip-a_corriger, .chip-a_imprimer { background: #f3e8ff !important; color: #6b21a8 !important; }
    `]
})
export class RequestDetailComponent implements OnInit {
    demande$: Observable<Demande | null>;
    validationColumns = ['niveau', 'etape', 'statut', 'validateur', 'commentaire', 'date'];
    apiUrl = environment.apiUrl;

    constructor(
        private route: ActivatedRoute,
        private demandeService: DemandeService,
        private snackBar: MatSnackBar
    ) {
        this.demande$ = of(null);
    }

    ngOnInit(): void {
        this.demande$ = this.route.paramMap.pipe(
            switchMap(params => {
                const id = params.get('id');
                if (!id) {
                    this.snackBar.open('ID de demande invalide', 'Fermer', { duration: 3000 });
                    return of(null);
                }
                return this.demandeService.getDemandeById(+id).pipe(
                    map(demande => demande ?? null),
                    catchError(err => {
                        this.snackBar.open('Erreur lors du chargement de la demande', 'Fermer', { duration: 3000 });
                        console.error('Erreur:', err.message);
                        return of(null);
                    })
                );
            })
        );
    }

    downloadPdf(id?: number): void {
        if (id) {
            window.open(`${this.apiUrl}/demande/${id}/download-document`, '_blank');
        }
    }

    getStatutLabel(statut: StatutDemande | string | undefined): string {
        if (!statut) return 'Inconnu';
        const labels: Record<string, string> = {
            [StatutDemande.BROUILLON]: 'Brouillon',
            [StatutDemande.SOUMISE]: 'En cours',
            [StatutDemande.EN_VALIDATION]: 'En validation',
            [StatutDemande.VALIDE]: 'Validée',
            [StatutDemande.A_CORRIGER]: 'À corriger',
            [StatutDemande.REJETEE]: 'Rejetée',
            [StatutDemande.A_IMPRIMER]: 'À imprimer',
            'SOUMIS': 'En cours'
        };
        return labels[statut] || 'Inconnu';
    }

    getValidationStatutLabel(statut: string): string {
        const labels: Record<string, string> = {
            'EN_ATTENTE': 'En attente',
            'APPROUVE': 'Approuvé',
            'REJETE': 'Rejeté'
        };
        return labels[statut] || statut;
    }

    getActionLabel(action: string): string {
        const labels: Record<string, string> = {
            'CREATION': 'Création',
            'MISE_A_JOUR': 'Modification',
            'SOUMISSION': 'Soumission',
            'SOUMISE': 'Soumission',
            'SOUMIS': 'Soumission',
            'BROUILLON': 'Brouillon',
            'SUPPRESSION': 'Suppression',
            'VALIDATION': 'Validation',
            'APPROUVE': 'Approbation',
            'REJET': 'Rejet',
            'REJETE': 'Rejet',
            'CORRECTION': 'Correction'
        };
        return labels[action] || action;
    }
}
