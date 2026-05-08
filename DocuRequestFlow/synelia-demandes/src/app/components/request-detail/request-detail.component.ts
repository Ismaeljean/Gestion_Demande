// src/app/components/request-detail/request-detail.component.ts
// Composant Angular pour afficher les détails d'une demande spécifique, y compris son historique d'actions.
// Utilise des composants Material pour une interface utilisateur riche et réactive.

import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatChipsModule } from '@angular/material/chips';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Observable, of } from 'rxjs';
import { switchMap, catchError, map } from 'rxjs/operators';
import { Demande, StatutDemande } from '../../models';
import { DemandeService } from '../../services/demande.service';

@Component({
    selector: 'app-request-detail',
    standalone: true,
    imports: [
        CommonModule,
        RouterModule,
        MatCardModule,
        MatButtonModule,
        MatIconModule,
        MatChipsModule
    ],
    template: `
        <div class="container">
            <mat-card *ngIf="demande$ | async as demande; else loading">
                <mat-card-header>
                    <div matCardAvatar class="header-icon">
                        <mat-icon>description</mat-icon>
                    </div>
                    <mat-card-title>Demande {{demande.numeroReference}}</mat-card-title>
                    <mat-card-subtitle>
                        Statut: {{getStatutLabel(demande.statut)}}
                    </mat-card-subtitle>
                </mat-card-header>
                <mat-card-content>
                    <div class="request-details">
                        <div class="detail-item">
                            <mat-icon>tag</mat-icon>
                            <span>Référence: {{demande.numeroReference}}</span>
                        </div>
                        <div class="detail-item">
                            <mat-icon>calendar_today</mat-icon>
                            <span>Date de création: {{demande.createdAt | date:'dd/MM/yyyy à HH:mm'}}</span>
                        </div>
                        <div class="detail-item">
                            <mat-icon>update</mat-icon>
                            <span>Dernière mise à jour: {{demande.updatedAt | date:'dd/MM/yyyy à HH:mm'}}</span>
                        </div>
                        <div class="detail-item">
                            <mat-icon>info</mat-icon>
                            <span>Statut: {{getStatutLabel(demande.statut)}}</span>
                        </div>
                    </div>

                    <div class="timeline-section" *ngIf="demande.historiqueAction?.length">
                        <h3>Historique des actions</h3>
                        <div class="timeline">
                            <div class="timeline-item" *ngFor="let action of demande.historiqueAction">
                                <div class="timeline-date">{{action.dateAction | date:'dd/MM/yyyy à HH:mm'}}</div>
                                <div class="timeline-content">
                                    <div class="action-type">{{action.action}}</div>
                                    <div class="action-comment" *ngIf="action.commentaire">{{action.commentaire}}</div>
                                </div>
                            </div>
                        </div>
                    </div>
                </mat-card-content>
                <mat-card-actions>
                    <button mat-stroked-button routerLink="/dashboard">
                        <mat-icon>arrow_back</mat-icon>
                        Retour
                    </button>
                </mat-card-actions>
            </mat-card>

            <ng-template #loading>
                <div class="loading-state">
                    <mat-icon class="loading-icon">hourglass_empty</mat-icon>
                    <p>Chargement de la demande...</p>
                </div>
            </ng-template>
        </div>
    `,
    styles: [`
        .container {
            max-width: 800px;
            margin: 0 auto;
            padding: 20px;
        }

        .header-icon {
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .request-details {
            display: flex;
            flex-direction: column;
            gap: 16px;
            margin-bottom: 24px;
        }

        .detail-item {
            display: flex;
            align-items: center;
            gap: 8px;
        }

        .timeline-section {
            margin-top: 24px;
        }

        .timeline {
            display: flex;
            flex-direction: column;
            gap: 16px;
        }

        .timeline-item {
            display: flex;
            gap: 16px;
            padding: 12px;
            border-left: 4px solid #2196f3;
        }

        .timeline-date {
            font-weight: 500;
            color: #666;
            min-width: 150px;
        }

        .timeline-content {
            flex: 1;
        }

        .action-type {
            font-weight: 500;
        }

        .action-comment {
            color: #666;
            font-size: 0.9rem;
        }

        .loading-state {
            text-align: center;
            padding: 40px;
        }

        .loading-icon {
            font-size: 48px;
            color: #e0e0e0;
        }
    `]
})
export class RequestDetailComponent implements OnInit {
    demande$: Observable<Demande | null>;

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

    getStatutLabel(statut: StatutDemande | undefined): string {
        if (!statut) return 'Inconnu';
        const labels: { [key in StatutDemande]: string } = {
            [StatutDemande.BROUILLON]: 'Brouillon',
            [StatutDemande.SOUMISE]: 'Soumise',
            [StatutDemande.EN_VALIDATION]: 'En validation',
            [StatutDemande.VALIDE]: 'Validée',
            [StatutDemande.A_CORRIGER]: 'À corriger',
            [StatutDemande.REJETEE]: 'Rejetée',
            [StatutDemande.A_IMPRIMER]: 'À imprimer'
        };
        return labels[statut] || 'Inconnu';
    }
}