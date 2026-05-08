// src/app/components/login/login.component.ts
// Composant Angular pour gérer la page de connexion des utilisateurs.

import { Component } from '@angular/core'; // Import du décorateur Component pour définir un composant Angular.
import { CommonModule } from '@angular/common'; // Import de CommonModule pour les directives communes comme *ngIf.
import { FormsModule } from '@angular/forms'; // Import de FormsModule pour le support des formulaires template-driven avec ngModel.
import { Router } from '@angular/router'; // Import de Router pour la navigation programmatique après login réussi.
import { AuthService } from '../../services'; // Import du service AuthService pour gérer l'authentification.
import { MatFormFieldModule } from '@angular/material/form-field'; // Import de modules Material pour les champs de formulaire.
import { MatInputModule } from '@angular/material/input'; // Import pour les inputs Material.
import { MatButtonModule } from '@angular/material/button'; // Import pour les boutons Material.
import { MatCardModule } from '@angular/material/card'; // Import pour les cartes Material qui contiennent le formulaire.

@Component({
    selector: 'app-login', // Sélecteur HTML pour utiliser ce composant : <app-login></app-login>.
    standalone: true, // Indique que ce composant est standalone, pas besoin de module parent.
    imports: [
        CommonModule, // Ajoute les directives communes.
        FormsModule, // Active le binding bidirectionnel avec ngModel.
        MatFormFieldModule, // Pour les champs de formulaire stylisés.
        MatInputModule, // Pour les inputs.
        MatButtonModule, // Pour les boutons.
        MatCardModule // Pour la carte contenant le formulaire.
    ],
    template: `
        <div class="login-page"> <!-- Conteneur principal pour centrer le formulaire sur la page. -->
            <mat-card class="login-card"> <!-- Carte Material pour encapsuler le formulaire de login. -->
                <mat-card-header> <!-- En-tête de la carte. -->
                    <mat-card-title>Connexion</mat-card-title> <!-- Titre de la carte. -->
                </mat-card-header>
                <mat-card-content> <!-- Contenu de la carte. -->
                    <form (ngSubmit)="submit()" #f="ngForm" class="login-form"> <!-- Formulaire avec soumission sur ngSubmit, référence #f pour validation. -->
                        <mat-form-field appearance="outline" class="form-field"> <!-- Champ pour l'email. -->
                            <mat-label>Email</mat-label> <!-- Label du champ. -->
                            <input matInput type="email" [(ngModel)]="email" name="email" required autocomplete="email" /> <!-- Input bindé à la variable email, requis. -->
                        </mat-form-field>

                        <mat-form-field appearance="outline" class="form-field"> <!-- Champ pour le mot de passe. -->
                            <mat-label>Mot de passe</mat-label> <!-- Label du champ. -->
                            <input matInput type="password" [(ngModel)]="password" name="password" required autocomplete="current-password" /> <!-- Input bindé à password, requis. -->
                        </mat-form-field>

                        <div class="error" *ngIf="error">{{ error }}</div> <!-- Affichage d'erreur si présente. -->

                        <div class="action-buttons"> <!-- Conteneur pour les boutons d'action. -->
                            <button mat-raised-button color="primary" type="submit" [disabled]="!f.form.valid"> <!-- Bouton de soumission, désactivé si formulaire invalide. -->
                                Se connecter
                            </button>
                        </div>
                    </form>
                </mat-card-content>
            </mat-card>
        </div>
    `,
    styles: [`
        .login-page { /* Styles pour la page entière, centrage vertical et horizontal. */
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            background-color: #f5f5f5;
        }

        .login-card { /* Styles pour la carte de login, largeur maximale. */
            width: 100%;
            max-width: 400px;
            margin: 20px;
        }

        mat-card-header { /* Marge sous l'en-tête. */
            margin-bottom: 20px;
        }

        mat-card-title { /* Styles pour le titre. */
            margin: 0;
            font-size: 24px;
            color: rgba(0, 0, 0, 0.87);
        }

        .login-form { /* Styles pour le formulaire, flex column avec espacement. */
            display: flex;
            flex-direction: column;
            gap: 16px;
        }

        .form-field { /* Champs prennent toute la largeur. */
            width: 100%;
        }

        .error { /* Styles pour les messages d'erreur, couleur rouge. */
            color: #d32f2f;
            font-size: 14px;
            margin-bottom: 8px;
        }

        .action-buttons { /* Alignement des boutons à droite. */
            display: flex;
            justify-content: flex-end;
            margin-top: 8px;
        }

        @media (max-width: 599px) { /* Responsive pour petits écrans. */
            .login-card {
                margin: 16px;
            }
        }
        `
    ]
})
export class LoginComponent {
    email = ''; // Variable pour stocker l'email saisi par l'utilisateur.
    password = ''; // Variable pour stocker le mot de passe saisi.
    error = ''; // Variable pour afficher les messages d'erreur.

    constructor(private authService: AuthService, private router: Router) { } // Injection du service d'auth et du router.

    submit() {
        this.error = '';
        if (!this.email || !this.password) {
            this.error = 'Email et mot de passe requis.';
            return;
        }

        this.authService.login(this.email, this.password).subscribe({
            next: (user) => {
                console.log('Login réussi pour:', user);  // Debug
                this.router.navigate(['/dashboard']);
            },
            error: (err) => {
                this.error = err.message || 'Erreur lors de la connexion';
                console.error('Erreur login:', err);
            }
        });
    }
}