import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatSnackBar } from '@angular/material/snack-bar';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { environment } from '../../../environments/environment';
import { AuthService } from '../../services/auth.service';
import { User } from '../../models';
import { finalize } from 'rxjs/operators';

interface Response<T> {
    items: T[];
    hasError: boolean;
    status: { code: string; message: string };
}

interface Request<T> {
    user?: string;
    isSimpleLoading?: boolean;
    datas: T[];
}

interface UserDto {
    id?: number;
    nom?: string;
    prenom?: string;
    email?: string;
    telephone?: string;
    service?: string;
    role?: string;
}

@Component({
    selector: 'app-profil',
    standalone: true,
    imports: [
        CommonModule, RouterModule,
        MatCardModule, MatFormFieldModule, MatInputModule,
        MatButtonModule, MatIconModule, FormsModule
    ],
    template: `
        <div class="container">
            <mat-card>
                <mat-card-header>
                    <div matCardAvatar class="header-icon"><mat-icon>person</mat-icon></div>
                    <mat-card-title>Mon profil</mat-card-title>
                    <mat-card-subtitle>Modifier vos informations personnelles</mat-card-subtitle>
                </mat-card-header>
                <mat-card-content>
                    <div class="profile-form">
                        <mat-form-field appearance="fill" class="full-width">
                            <mat-label>Nom</mat-label>
                            <input matInput [(ngModel)]="form.nom" name="nom" required>
                        </mat-form-field>
                        <mat-form-field appearance="fill" class="full-width">
                            <mat-label>Prénom</mat-label>
                            <input matInput [(ngModel)]="form.prenom" name="prenom" required>
                        </mat-form-field>
                        <mat-form-field appearance="fill" class="full-width">
                            <mat-label>Email</mat-label>
                            <input matInput [(ngModel)]="form.email" name="email" type="email" required>
                        </mat-form-field>
                        <mat-form-field appearance="fill" class="full-width">
                            <mat-label>Téléphone</mat-label>
                            <input matInput [(ngModel)]="form.telephone" name="telephone" required>
                        </mat-form-field>
                        <mat-form-field appearance="fill" class="full-width">
                            <mat-label>Service</mat-label>
                            <input matInput [(ngModel)]="form.service" name="service">
                        </mat-form-field>
                        <mat-form-field appearance="fill" class="full-width">
                            <mat-label>Rôle</mat-label>
                            <input matInput [value]="form.role" disabled>
                        </mat-form-field>
                    </div>
                </mat-card-content>
                <mat-card-actions align="end">
                    <button mat-raised-button color="primary" (click)="save()" [disabled]="saving">
                        <mat-icon>save</mat-icon>
                        {{saving ? 'Enregistrement...' : 'Enregistrer'}}
                    </button>
                </mat-card-actions>
            </mat-card>
        </div>
    `,
    styles: [`
        .container { max-width: 600px; margin: 0 auto; padding: 20px; }
        .header-icon { display: flex; align-items: center; justify-content: center; color: #7c3aed; }
        .profile-form { display: flex; flex-direction: column; gap: 16px; margin-top: 16px; }
        .full-width { width: 100%; }
        mat-card-actions { padding: 16px; }
    `]
})
export class ProfilComponent implements OnInit {
    private apiUrl = `${environment.apiUrl}/user`;
    saving = false;

    form: UserDto = {
        nom: '', prenom: '', email: '', telephone: '', service: '', role: ''
    };

    constructor(
        private http: HttpClient,
        private authService: AuthService,
        private snackBar: MatSnackBar
    ) {}

    ngOnInit(): void {
        this.authService.getCurrentUser().subscribe(user => {
            if (user) {
                this.form.id = user.id;
                this.form.nom = user.nom || '';
                this.form.prenom = user.prenom || '';
                this.form.email = user.email || '';
                this.form.telephone = user.telephone || '';
                this.form.service = user.service || '';
                this.form.role = user.role || '';
            }
        });
    }

    save(): void {
        if (!this.form.id) return;
        this.saving = true;
        const request: Request<UserDto> = {
            user: this.form.id.toString(),
            isSimpleLoading: false,
            datas: [{
                id: this.form.id,
                nom: this.form.nom,
                prenom: this.form.prenom,
                email: this.form.email,
                telephone: this.form.telephone,
                service: this.form.service,
            }]
        };
        this.http.post<Response<UserDto>>(`${this.apiUrl}/update`, request).pipe(
            finalize(() => this.saving = false)
        ).subscribe({
            next: res => {
                if (res.hasError) {
                    this.snackBar.open(res.status?.message || 'Erreur', 'Fermer', { duration: 5000 });
                } else {
                    this.snackBar.open('Profil mis à jour avec succès', 'Fermer', { duration: 3000 });
                    this.authService.refreshCurrentUser(this.form.id!);
                }
            },
            error: (err: HttpErrorResponse) => {
                this.snackBar.open(err.error?.status?.message || 'Erreur serveur', 'Fermer', { duration: 5000 });
            }
        });
    }
}
