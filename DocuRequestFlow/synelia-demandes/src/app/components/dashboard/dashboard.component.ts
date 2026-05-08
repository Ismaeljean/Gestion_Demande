// dashboard.component.ts
// Composant Angular pour afficher le tableau de bord de l'utilisateur avec un aperçu de ses demandes.
// Utilise des services pour récupérer les données et afficher des statistiques.
// Permet également d'accéder rapidement à la création de nouvelles demandes ou à la validation.

import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule, Router } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatChipsModule } from '@angular/material/chips';
import { MatTableModule } from '@angular/material/table';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Observable, of } from 'rxjs';
import { map, catchError, switchMap } from 'rxjs/operators';
import { Demande, StatutDemande } from '../../models';
import { User, UserRole } from '../../models/user.model';
import { DemandeService } from '../../services/demande.service';
import { AuthService } from '../../services/auth.service';

interface Response<T> {
    items: T[];
    hasError: boolean;
    status: { code: string; message: string };
}

@Component({
    selector: 'app-dashboard',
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
            <div class="header">
                <h1>Tableau de bord</h1>
                <p *ngIf="currentUser$ | async as user">
                    Bonjour {{user.prenom}} {{user.nom}}, voici un aperçu de vos demandes
                </p>
            </div>

            <div class="stats-cards">
                <mat-card class="stat-card">
                    <mat-card-content>
                        <div class="stat-number">{{demandesStats.total}}</div>
                        <div class="stat-label">Total des demandes</div>
                    </mat-card-content>
                </mat-card>
                
                <mat-card class="stat-card">
                    <mat-card-content>
                        <div class="stat-number">{{demandesStats.enCours}}</div>
                        <div class="stat-label">En cours</div>
                    </mat-card-content>
                </mat-card>
                
                <mat-card class="stat-card">
                    <mat-card-content>
                        <div class="stat-number">{{demandesStats.validees}}</div>
                        <div class="stat-label">Validées</div>
                    </mat-card-content>
                </mat-card>
                
                <mat-card class="stat-card">
                    <mat-card-content>
                        <div class="stat-number">{{demandesStats.brouillons}}</div>
                        <div class="stat-label">Brouillons</div>
                    </mat-card-content>
                </mat-card>
            </div>

            <div class="actions-section">
                <mat-card>
                    <mat-card-header>
                        <mat-card-title>Actions rapides</mat-card-title>
                    </mat-card-header>
                    <mat-card-content>
                        <div class="quick-actions">
                            <button mat-raised-button color="primary" routerLink="/documents">
                                <mat-icon>add</mat-icon>
                                Nouvelle demande
                            </button>
                            <button mat-stroked-button routerLink="/validation" 
                                    *ngIf="(currentUser$ | async)?.role === 'VALIDATEUR' || (currentUser$ | async)?.role === 'ADMIN'">
                                <mat-icon>check_circle</mat-icon>
                                Demandes à valider
                            </button>
                        </div>
                    </mat-card-content>
                </mat-card>
            </div>

            <div class="recent-requests">
                <mat-card>
                    <mat-card-header>
                        <mat-card-title>Mes demandes récentes</mat-card-title>
                    </mat-card-header>
                    <mat-card-content>
                        <div class="demandes-list" *ngIf="demandes$ | async as demandes">
                            <div class="demande-item" *ngFor="let demande of demandes" 
                                (click)="onDemandeClick(demande)">
                                <div class="demande-info">
                                    <div class="demande-reference">{{demande.numeroReference}}</div>
                                    <div class="demande-date">{{demande.createdAt | date:'dd/MM/yyyy'}}</div>
                                </div>
                                <div class="demande-status">
                                    <mat-chip [class]="'status-' + demande.statut.toLowerCase().replace('_', '-')">
                                        {{getStatutLabel(demande.statut)}}
                                    </mat-chip>
                                </div>
                                <div class="demande-action">
                                    <mat-icon>{{demande.statut === StatutDemande.BROUILLON ? 'edit' : 'chevron_right'}}</mat-icon>
                                </div>
                            </div>
                            
                            <div class="empty-state" *ngIf="demandes.length === 0">
                                <mat-icon class="empty-icon">description</mat-icon>
                                <div class="empty-title">Aucune demande</div>
                                <div class="empty-description">
                                    Vous n'avez pas encore créé de demande. 
                                    Commencez par créer votre première demande.
                                </div>
                                <button mat-raised-button color="primary" routerLink="/documents">
                                    Créer une demande
                                </button>
                            </div>
                        </div>
                    </mat-card-content>
                </mat-card>
            </div>
        </div>
    `,
    styles: [`
        .container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 20px;
        }

        .header {
            margin-bottom: 30px;
        }

        .header h1 {
            margin: 0 0 8px 0;
            color: #333;
        }

        .header p {
            margin: 0;
            color: #666;
        }

        .stats-cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 20px;
            margin-bottom: 30px;
        }

        .stat-card {
            text-align: center;
        }

        .stat-number {
            font-size: 2.5rem;
            font-weight: bold;
            color: #2196f3;
            margin-bottom: 8px;
        }

        .stat-label {
            color: #666;
            font-size: 0.9rem;
        }

        .actions-section {
            margin-bottom: 30px;
        }

        .quick-actions {
            display: flex;
            gap: 16px;
        }

        .recent-requests {
            margin-bottom: 30px;
        }

        .demandes-list {
            display: flex;
            flex-direction: column;
            gap: 12px;
        }

        .demande-item {
            display: flex;
            align-items: center;
            padding: 16px;
            border: 1px solid #e0e0e0;
            border-radius: 8px;
            cursor: pointer;
            transition: all 0.2s ease;
        }

        .demande-item:hover {
            background-color: #f5f5f5;
            border-color: #2196f3;
        }

        .demande-info {
            flex: 1;
        }

        .demande-reference {
            font-weight: 500;
            margin-bottom: 4px;
        }

        .demande-date {
            color: #666;
            font-size: 0.9rem;
        }

        .demande-status {
            margin-right: 16px;
        }

        .demande-action {
            color: #666;
        }

        .empty-state {
            text-align: center;
            padding: 40px;
        }

        .empty-icon {
            font-size: 64px;
            color: #e0e0e0;
            margin-bottom: 16px;
        }

        .empty-title {
            font-size: 18px;
            font-weight: 500;
            margin-bottom: 8px;
            color: #666;
        }

        .empty-description {
            color: #999;
            margin-bottom: 24px;
        }
    `]
})

// DashboardComponent
// Cette classe est utilisée pour afficher le tableau de bord de l'utilisateur avec un aperçu de ses demandes.
export class DashboardComponent implements OnInit {
    demandes$: Observable<Demande[]>;
    // currentUser$
    // Cette observable est utilisée pour récupérer l'utilisateur connecté.
    currentUser$: Observable<User | null>;
    // demandesStats
    // Cette objet est utilisée pour stocker les statistiques des demandes.
    demandesStats = {
        total: 0,
        enCours: 0,
        validees: 0,
        brouillons: 0
    };

    // StatutDemande
    // Cette propriété expose l'enum StatutDemande au template.
    StatutDemande = StatutDemande;

    // constructor
    // Cette méthode est utilisée pour initialiser le composant.
    constructor(
        private demandeService: DemandeService,
        private authService: AuthService,
        private snackBar: MatSnackBar,
        private router: Router
    ) {
        this.currentUser$ = this.authService.getCurrentUser();
        this.demandes$ = of([]);
    }

    // ngOnInit
    // Cette méthode est utilisée pour initialiser le composant.
    ngOnInit(): void {
        this.currentUser$.pipe(
            switchMap(user => {
                if (!user) {
                    console.log('Aucun utilisateur connecté');
                    return of([] as Demande[]);
                }
                console.log('Récupération des demandes pour userId:', user.id);
                return this.demandeService.searchDemandes({ userId: user.id }).pipe(
                    map((demandes: Demande[] | any) => {
                        console.log('Réponse searchDemandes (demandes):', demandes);
                        if (!Array.isArray(demandes)) return [] as Demande[];
                        // Conversion des dates en format ISO
                        return demandes.map(d => ({
                            ...d,
                            dateBrouillon: this.convertToIso(d.dateBrouillon),
                            dateEnCours: this.convertToIso(d.dateEnCours),
                            dateSoumission: this.convertToIso(d.dateSoumission),
                            dateApprouve: this.convertToIso(d.dateApprouve),
                            dateRejet: this.convertToIso(d.dateRejet),
                            createdAt: this.convertToIso(d.createdAt), // Ajout de la conversion pour createdAt
                        })) as Demande[];
                    }),
                    catchError(err => {
                        const message = err?.message || err?.toString() || 'Erreur inconnue';
                        this.snackBar.open(`Erreur lors du chargement des demandes: ${message}`, 'Fermer', { duration: 5000 });
                        console.error('Erreur lors du chargement des demandes:', err);
                        return of([] as Demande[]);
                    })
                );
            })
        ).subscribe(demandes => {
            console.log('Demandes reçues:', demandes);
            this.demandes$ = of(demandes);
            this.calculateStats(demandes);
        });
    }

    // convertToIso
    // Cette méthode est utilisée pour convertir les dates DD/MM/YYYY en YYYY-MM-DD
    private convertToIso(dateStr?: string): string | undefined {
        if (!dateStr) return undefined;
        
        // Si c'est déjà au format ISO, le retourner tel quel
        if (dateStr.match(/^\d{4}-\d{2}-\d{2}/)) return dateStr;
        
        // Si c'est au format DD/MM/YYYY
        const parts = dateStr.split('/');
        if (parts.length === 3) {
            const [day, month, year] = parts;
            return `${year}-${month.padStart(2,'0')}-${day.padStart(2,'0')}`;
        }
        
        // Si c'est au format DD-MM-YYYY
        const partsDash = dateStr.split('-');
        if (partsDash.length === 3 && partsDash[0].length <= 2) {
            const [day, month, year] = partsDash;
            return `${year}-${month.padStart(2,'0')}-${day.padStart(2,'0')}`;
        }
        
        // Fallback : essayer de parser avec Date
        try {
            const date = new Date(dateStr);
            if (!isNaN(date.getTime())) {
                return date.toISOString().split('T')[0];
            }
        } catch (e) {
            console.warn('Impossible de convertir la date:', dateStr);
        }
        
        return dateStr; // Retourner la chaîne originale si aucune conversion n'a fonctionné
    }


    // calculateStats
    // Cette méthode est utilisée pour calculer les statistiques des demandes.
    private calculateStats(demandes: Demande[]): void {
        this.demandesStats = {
            total: demandes.length,
            enCours: demandes.filter(d =>
                d.statut === StatutDemande.SOUMISE ||
                d.statut === StatutDemande.EN_VALIDATION
            ).length,
            validees: demandes.filter(d =>
                d.statut === StatutDemande.VALIDE ||
                d.statut === StatutDemande.A_IMPRIMER
            ).length,
            brouillons: demandes.filter(d => d.statut === StatutDemande.BROUILLON).length
        };
    }

    // getStatutLabel
    // Cette méthode est utilisée pour obtenir le label du statut de la demande.
    getStatutLabel(statut: StatutDemande): string {
        const labels: { [key in StatutDemande]: string } = {
            [StatutDemande.BROUILLON]: 'Brouillon',
            [StatutDemande.SOUMISE]: 'Soumise',
            [StatutDemande.EN_VALIDATION]: 'En validation',
            [StatutDemande.VALIDE]: 'Validée',
            [StatutDemande.A_CORRIGER]: 'À corriger',
            [StatutDemande.REJETEE]: 'Rejetée',
            [StatutDemande.A_IMPRIMER]: 'À imprimer',
          };
          
        return labels[statut] || 'Inconnu';
    }

    // getDemandeRoute
    // Cette méthode détermine la route selon le statut de la demande.
    getDemandeRoute(demande: Demande): string[] {
        if (demande.statut === StatutDemande.BROUILLON && demande.id) {
            // Pour les brouillons, rediriger vers la page de modification
            return ['/edit-request', demande.id.toString()];
        } else if (demande.id) {
            // Pour les autres statuts, rediriger vers la page de détail
            return ['/request', demande.id.toString()];
        } else {
            // Fallback vers le dashboard si pas d'ID
            return ['/dashboard'];
        }
    }

    // onDemandeClick
    // Cette méthode gère le clic sur une demande.
    onDemandeClick(demande: Demande): void {
        if (demande.statut === StatutDemande.BROUILLON && demande.id) {
          this.router.navigate(['/edit-request', demande.id]);
        } else if (demande.id) {
          this.router.navigate(['/request', demande.id]);
        }
      }
          
}