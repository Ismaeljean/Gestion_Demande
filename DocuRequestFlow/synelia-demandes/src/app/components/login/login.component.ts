import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';

@Component({
    selector: 'app-login',
    standalone: true,
    imports: [
        CommonModule,
        FormsModule,
        MatFormFieldModule,
        MatInputModule,
        MatButtonModule,
        MatCardModule,
        MatIconModule,
        MatProgressSpinnerModule
    ],
    template: `
        <div class="login-page">
            <div class="login-brand">
                <mat-icon class="brand-icon">description</mat-icon>
                <h1>Synelia</h1>
                <p>Gestion des Demandes</p>
            </div>
            <mat-card class="login-card">
                <div class="card-accent"></div>
                <mat-card-header>
                    <mat-card-title>Connexion</mat-card-title>
                    <mat-card-subtitle>Accédez à votre espace</mat-card-subtitle>
                </mat-card-header>
                <mat-card-content>
                    <form (ngSubmit)="submit()" #f="ngForm" class="login-form">
                        <mat-form-field appearance="outline" class="form-field">
                            <mat-label>Email</mat-label>
                            <mat-icon matPrefix>email</mat-icon>
                            <input matInput type="email" [(ngModel)]="email" name="email" required autocomplete="email"
                                placeholder="exemple@email.com" />
                        </mat-form-field>

                        <mat-form-field appearance="outline" class="form-field">
                            <mat-label>Mot de passe</mat-label>
                            <mat-icon matPrefix>lock</mat-icon>
                            <input matInput [type]="showPassword ? 'text' : 'password'"
                                [(ngModel)]="password" name="password" required autocomplete="current-password"
                                placeholder="Votre mot de passe" />
                            <button mat-icon-button matSuffix type="button" (click)="showPassword = !showPassword"
                                [attr.aria-label]="showPassword ? 'Masquer' : 'Afficher'" tabindex="-1">
                                <mat-icon>{{showPassword ? 'visibility_off' : 'visibility'}}</mat-icon>
                            </button>
                        </mat-form-field>

                        <div class="error" *ngIf="error">
                            <mat-icon>error</mat-icon>
                            <span>{{ error }}</span>
                        </div>

                        <div class="action-buttons">
                            <button mat-raised-button color="primary" type="submit" [disabled]="!f.form.valid || loading">
                                <mat-icon *ngIf="!loading">login</mat-icon>
                                <mat-spinner *ngIf="loading" diameter="20" class="btn-spinner"></mat-spinner>
                                <span>{{loading ? 'Connexion...' : 'Se connecter'}}</span>
                            </button>
                        </div>
                    </form>
                </mat-card-content>
            </mat-card>
        </div>
    `,
    styles: [`
        .login-page {
            min-height: 100vh;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            background: #f8f9fc;
            padding: 20px;
        }

        .login-brand {
            text-align: center;
            margin-bottom: 32px;
        }

        .brand-icon {
            font-size: 52px;
            width: 52px;
            height: 52px;
            color: #7c3aed;
            margin-bottom: 8px;
        }

        .login-brand h1 {
            margin: 0;
            font-size: 30px;
            font-weight: 700;
            color: #1e1b4b;
            letter-spacing: 1px;
        }

        .login-brand p {
            margin: 4px 0 0;
            font-size: 14px;
            color: #7c3aed;
            font-weight: 500;
        }

        .login-card {
            width: 100%;
            max-width: 420px;
            border-radius: 16px;
            box-shadow: 0 4px 24px rgba(124, 58, 237, 0.08);
            overflow: hidden;
            position: relative;
        }

        .card-accent {
            height: 4px;
            background: linear-gradient(90deg, #7c3aed, #a78bfa);
        }

        mat-card-header {
            padding-top: 24px;
            margin-bottom: 24px;
        }

        mat-card-title {
            margin: 0;
            font-size: 20px;
            color: #1e1b4b;
            font-weight: 600;
        }

        mat-card-subtitle {
            margin-top: 4px;
            color: #94a3b8;
        }

        .login-form {
            display: flex;
            flex-direction: column;
            gap: 16px;
        }

        .form-field {
            width: 100%;
        }

        .error {
            display: flex;
            align-items: center;
            gap: 8px;
            color: #dc2626;
            font-size: 14px;
            padding: 10px 12px;
            background: #fef2f2;
            border-radius: 8px;
            margin-bottom: 4px;
            border: 1px solid #fecaca;
        }

        .error mat-icon {
            font-size: 20px;
            width: 20px;
            height: 20px;
            flex-shrink: 0;
        }

        .action-buttons {
            display: flex;
            justify-content: stretch;
            margin-top: 8px;
        }

        .action-buttons button {
            width: 100%;
            padding: 6px 0;
            display: flex;
            align-items: center;
            justify-content: center;
            gap: 8px;
            border-radius: 8px;
        }

        .btn-spinner {
            display: inline-block;
        }

        @media (max-width: 599px) {
            .login-card {
                max-width: 100%;
            }
        }
    `]
})
export class LoginComponent {
    email = '';
    password = '';
    error = '';
    loading = false;
    showPassword = false;

    constructor(private authService: AuthService, private router: Router) { }

    submit() {
        this.error = '';
        if (!this.email || !this.password) {
            this.error = 'Veuillez remplir tous les champs.';
            return;
        }

        this.loading = true;
        this.authService.login(this.email, this.password).subscribe({
            next: () => {
                this.router.navigate(['/dashboard']);
            },
            error: (err) => {
                this.error = err.message || 'Email ou mot de passe incorrect';
                this.loading = false;
            }
        });
    }
}
