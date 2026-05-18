import { Component, OnInit, ViewChild, TemplateRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatTableModule } from '@angular/material/table';
import { MatDialogModule, MatDialog } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { FormsModule } from '@angular/forms';
import { MatSnackBar } from '@angular/material/snack-bar';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, of } from 'rxjs';
import { catchError, map, switchMap } from 'rxjs/operators';
import { environment } from '../../../environments/environment';
import { AuthService } from '../../services/auth.service';
import { User, UserRole } from '../../models/user.model';

interface Response<T> {
    items: T[];
    hasError: boolean;
    status: { code: string; message: string };
}

interface Request<T> {
    user?: string;
    isSimpleLoading?: boolean;
    datas?: T[];
    data?: T;
}

interface UserDto {
    id?: number;
    nom?: string;
    prenom?: string;
    email?: string;
    password?: string;
    telephone?: string;
    service?: string;
    role?: string;
    actif?: boolean;
}

@Component({
    selector: 'app-admin-users',
    standalone: true,
    imports: [
        CommonModule,
        RouterModule,
        MatCardModule,
        MatButtonModule,
        MatIconModule,
        MatTableModule,
        MatDialogModule,
        MatFormFieldModule,
        MatInputModule,
        MatSelectModule,
        FormsModule
    ],
    template: `
        <div class="container">
            <div class="header">
                <h1>Gestion des comptes utilisateurs</h1>
                <p>Créez et gérez les comptes utilisateurs de la plateforme</p>
            </div>

            <div class="actions-section">
                <button mat-raised-button color="primary" (click)="openCreateDialog()">
                    <mat-icon>person_add</mat-icon>
                    Nouvel utilisateur
                </button>
            </div>

            <div class="users-list">
                <mat-card>
                    <mat-card-header>
                        <mat-card-title>Liste des utilisateurs</mat-card-title>
                        <mat-card-subtitle>{{users.length}} utilisateur(s)</mat-card-subtitle>
                    </mat-card-header>
                    <mat-card-content>
                        <table mat-table [dataSource]="users" class="full-width" *ngIf="users.length > 0">
                            <ng-container matColumnDef="nom">
                                <th mat-header-cell *matHeaderCellDef>Nom</th>
                                <td mat-cell *matCellDef="let user">{{user.nom}} {{user.prenom}}</td>
                            </ng-container>
                            <ng-container matColumnDef="email">
                                <th mat-header-cell *matHeaderCellDef>Email</th>
                                <td mat-cell *matCellDef="let user">{{user.email}}</td>
                            </ng-container>
                            <ng-container matColumnDef="role">
                                <th mat-header-cell *matHeaderCellDef>Rôle</th>
                                <td mat-cell *matCellDef="let user">
                                    <span [class]="'role-' + (user.role || '').toLowerCase()">{{user.role}}</span>
                                </td>
                            </ng-container>
                            <ng-container matColumnDef="service">
                                <th mat-header-cell *matHeaderCellDef>Service</th>
                                <td mat-cell *matCellDef="let user">{{user.service}}</td>
                            </ng-container>
                            <ng-container matColumnDef="actions">
                                <th mat-header-cell *matHeaderCellDef>Actions</th>
                                <td mat-cell *matCellDef="let user">
                                    <button mat-icon-button color="primary" (click)="editUser(user)" matTooltip="Modifier">
                                        <mat-icon>edit</mat-icon>
                                    </button>
                                    <button mat-icon-button color="warn" (click)="deleteUser(user)" matTooltip="Supprimer">
                                        <mat-icon>delete</mat-icon>
                                    </button>
                                </td>
                            </ng-container>

                            <tr mat-header-row *matHeaderRowDef="displayedColumns"></tr>
                            <tr mat-row *matRowDef="let row; columns: displayedColumns;"></tr>
                        </table>
                        <div class="empty-state" *ngIf="users.length === 0">
                            <mat-icon class="empty-icon">people</mat-icon>
                            <div class="empty-title">Aucun utilisateur</div>
                            <div class="empty-description">Créez le premier utilisateur.</div>
                        </div>
                    </mat-card-content>
                </mat-card>
            </div>
        </div>

        <ng-template #userDialog>
            <h2 mat-dialog-title>{{editingUser ? 'Modifier' : 'Créer'}} un utilisateur</h2>
            <mat-dialog-content>
                <div class="dialog-form">
                    <mat-form-field appearance="fill">
                        <mat-label>Nom</mat-label>
                        <input matInput [(ngModel)]="form.nom" required>
                    </mat-form-field>
                    <mat-form-field appearance="fill">
                        <mat-label>Prénom</mat-label>
                        <input matInput [(ngModel)]="form.prenom" required>
                    </mat-form-field>
                    <mat-form-field appearance="fill">
                        <mat-label>Email</mat-label>
                        <input matInput type="email" [(ngModel)]="form.email" required>
                    </mat-form-field>
                    <mat-form-field appearance="fill" *ngIf="!editingUser">
                        <mat-label>Mot de passe</mat-label>
                        <input matInput type="password" [(ngModel)]="form.password" required>
                    </mat-form-field>
                    <mat-form-field appearance="fill">
                        <mat-label>Téléphone</mat-label>
                        <input matInput [(ngModel)]="form.telephone">
                    </mat-form-field>
                    <mat-form-field appearance="fill">
                        <mat-label>Service</mat-label>
                        <mat-select [(ngModel)]="form.service" required>
                            <mat-option *ngFor="let s of services" [value]="s">{{s}}</mat-option>
                            <mat-option value="AUTRE">Autre...</mat-option>
                        </mat-select>
                    </mat-form-field>
                    <mat-form-field appearance="fill" *ngIf="form.service === 'AUTRE'">
                        <mat-label>Service personnalisé</mat-label>
                        <input matInput [(ngModel)]="otherService" name="otherService" placeholder="Saisissez le service">
                    </mat-form-field>
                    <mat-form-field appearance="fill">
                        <mat-label>Rôle</mat-label>
                        <mat-select [(ngModel)]="form.role" required>
                            <mat-option *ngFor="let r of roles" [value]="r">{{r}}</mat-option>
                            <mat-option value="AUTRE">Autre...</mat-option>
                        </mat-select>
                    </mat-form-field>
                    <mat-form-field appearance="fill" *ngIf="form.role === 'AUTRE'">
                        <mat-label>Rôle personnalisé</mat-label>
                        <input matInput [(ngModel)]="otherRole" name="otherRole" placeholder="Saisissez le rôle">
                    </mat-form-field>
                </div>
            </mat-dialog-content>
            <mat-dialog-actions align="end">
                <button mat-button mat-dialog-close>Annuler</button>
                <button mat-raised-button color="primary" [disabled]="!isFormValid()" (click)="saveUser()">
                    {{editingUser ? 'Modifier' : 'Créer'}}
                </button>
            </mat-dialog-actions>
        </ng-template>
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

        .actions-section {
            margin-bottom: 20px;
        }

        .full-width {
            width: 100%;
        }

        .dialog-form {
            display: flex;
            flex-direction: column;
            gap: 16px;
            min-width: 400px;
        }

        .role-demandeur { color: #1976d2; font-weight: 500; }
        .role-validateur { color: #f57c00; font-weight: 500; }
        .role-admin { color: #c62828; font-weight: 500; }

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
export class AdminUsersComponent implements OnInit {
    users: User[] = [];
    displayedColumns: string[] = ['nom', 'email', 'role', 'service', 'actions'];

    @ViewChild('userDialog') userDialogTemplate!: TemplateRef<any>;

    editingUser: User | null = null;
    form: UserDto = {};
    otherRole = '';
    otherService = '';

    readonly services = [
        'INFORMATIQUE', 'RH', 'FINANCE', 'JURIDIQUE',
        'COMMERCIAL', 'DIRECTION', 'COMPTABILITE', 'LOGISTIQUE'
    ];

    readonly roles = [
        'ADMIN', 'VALIDATEUR', 'DEMANDEUR',
        'CHEF_SERVICE', 'SUPERVISEUR', 'GESTIONNAIRE'
    ];

    private userApiUrl = `${environment.apiUrl}/user`;

    constructor(
        private http: HttpClient,
        private authService: AuthService,
        private snackBar: MatSnackBar,
        private dialog: MatDialog
    ) {}

    ngOnInit(): void {
        this.loadUsers();
    }

    private loadUsers(): void {
        this.authService.getCurrentUser().pipe(
            switchMap(user => {
                if (!user?.id) return of([]);
                const request: Request<Partial<UserDto>> = {
                    user: user.id.toString(),
                    isSimpleLoading: false,
                    data: {}
                };
                return this.http.post<Response<UserDto>>(`${this.userApiUrl}/getByCriteria`, request).pipe(
                    map(response => {
                        if (response.hasError) throw new Error(response.status?.message);
                        return (response.items || []).map(dto => ({
                            id: dto.id!,
                            nom: dto.nom || '',
                            prenom: dto.prenom || '',
                            email: dto.email || '',
                            role: (dto.role as UserRole) || UserRole.DEMANDEUR,
                            service: dto.service || '',
                        })) as User[];
                    }),
                    catchError(err => {
                        this.snackBar.open(`Erreur: ${err.message}`, 'Fermer', { duration: 5000 });
                        return of([]);
                    })
                );
            })
        ).subscribe(users => this.users = users);
    }

    openCreateDialog(): void {
        this.editingUser = null;
        this.form = { role: 'DEMANDEUR', actif: true };
        this.dialog.open(this.userDialogTemplate, { width: '500px' });
    }

    editUser(user: User): void {
        this.editingUser = user;
        const isCustomRole = !this.roles.includes(user.role);
        const isCustomService = !this.services.includes(user.service);
        this.otherRole = isCustomRole ? user.role : '';
        this.otherService = isCustomService ? user.service : '';
        this.form = {
            id: user.id,
            nom: user.nom,
            prenom: user.prenom,
            email: user.email,
            telephone: '',
            service: isCustomService ? 'AUTRE' : user.service,
            role: isCustomRole ? 'AUTRE' : user.role,
            actif: true
        };
        this.dialog.open(this.userDialogTemplate, { width: '500px' });
    }

    saveUser(): void {
        const payload = { ...this.form };
        if (payload.role === 'AUTRE') {
            payload.role = this.otherRole.trim() || 'AUTRE';
        }
        if (payload.service === 'AUTRE') {
            payload.service = this.otherService.trim() || 'AUTRE';
        }
        this.authService.getCurrentUser().pipe(
            switchMap(currentUser => {
                if (!currentUser?.id) throw new Error('Non authentifié');

                if (this.editingUser) {
                    const request: Request<UserDto> = {
                        user: currentUser.id.toString(),
                        isSimpleLoading: false,
                        datas: [payload]
                    };
                    return this.http.post<Response<UserDto>>(`${this.userApiUrl}/update`, request);
                } else {
                    const request: Request<UserDto> = {
                        user: currentUser.id.toString(),
                        isSimpleLoading: false,
                        datas: [payload]
                    };
                    return this.http.post<Response<UserDto>>(`${this.userApiUrl}/create`, request);
                }
            }),
            map(response => {
                if (response.hasError) throw new Error(response.status?.message || 'Erreur');
                return response;
            }),
            catchError(err => {
                this.snackBar.open(`Erreur: ${err.message}`, 'Fermer', { duration: 5000 });
                return of(null);
            })
        ).subscribe(() => {
            this.snackBar.open(
                this.editingUser ? 'Utilisateur modifié avec succès' : 'Utilisateur créé avec succès',
                'Fermer',
                { duration: 3000 }
            );
            this.dialog.closeAll();
            this.loadUsers();
        });
    }

    deleteUser(user: User): void {
        if (!confirm(`Supprimer l'utilisateur ${user.nom} ${user.prenom} ?`)) return;

        this.authService.getCurrentUser().pipe(
            switchMap(currentUser => {
                if (!currentUser?.id) throw new Error('Non authentifié');
                const request: Request<Partial<UserDto>> = {
                    user: currentUser.id.toString(),
                    isSimpleLoading: false,
                    data: { id: user.id }
                };
                return this.http.post<Response<UserDto>>(`${this.userApiUrl}/delete`, request);
            }),
            map(response => {
                if (response.hasError) throw new Error(response.status?.message);
            }),
            catchError(err => {
                this.snackBar.open(`Erreur: ${err.message}`, 'Fermer', { duration: 5000 });
                return of(null);
            })
        ).subscribe(() => {
            this.snackBar.open('Utilisateur supprimé avec succès', 'Fermer', { duration: 3000 });
            this.loadUsers();
        });
    }

    private isCustomRoleValid(): boolean {
        return this.form.role !== 'AUTRE' || this.otherRole.trim().length > 0;
    }

    private isCustomServiceValid(): boolean {
        return this.form.service !== 'AUTRE' || this.otherService.trim().length > 0;
    }

    isFormValid(): boolean {
        const base = !!(this.form.nom && this.form.prenom && this.form.email && this.form.service && this.form.role
            && this.isCustomRoleValid() && this.isCustomServiceValid());
        if (this.editingUser) {
            return base;
        }
        return base && !!this.form.password;
    }
}
