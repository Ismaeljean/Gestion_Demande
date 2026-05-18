import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterOutlet, RouterModule, Router, NavigationEnd } from '@angular/router';
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatListModule } from '@angular/material/list';
import { MatMenuModule } from '@angular/material/menu';
import { AuthService } from './services';
import { Observable } from 'rxjs';
import { filter } from 'rxjs/operators';
import { User } from './models';

@Component({
    selector: 'app-root',
    standalone: true,
    imports: [
        CommonModule,
        RouterOutlet,
        RouterModule,
        MatToolbarModule,
        MatButtonModule,
        MatIconModule,
        MatSidenavModule,
        MatListModule,
        MatMenuModule
    ],
    template: `
        <ng-container *ngIf="showShell; else plain">
            <mat-sidenav-container class="sidenav-container">
                <mat-sidenav #drawer class="sidenav" fixedInViewport mode="side" opened>
                    <mat-toolbar>Menu</mat-toolbar>
                    <mat-nav-list>
                        <a mat-list-item routerLink="/dashboard" routerLinkActive="active">
                            <mat-icon>dashboard</mat-icon>
                            <span>Tableau de bord</span>
                        </a>
                        <a mat-list-item routerLink="/documents" routerLinkActive="active">
                            <mat-icon>description</mat-icon>
                            <span>Nouvelle demande</span>
                        </a>
                        <a mat-list-item 
                           routerLink="/validation" 
                           routerLinkActive="active"
                           *ngIf="(currentUser$ | async)?.role === 'VALIDATEUR' || (currentUser$ | async)?.role === 'ADMIN'">
                            <mat-icon>check_circle</mat-icon>
                            <span>Validation</span>
                        </a>
                        <a mat-list-item 
                           routerLink="/admin-types-documents" 
                           routerLinkActive="active"
                           *ngIf="(currentUser$ | async)?.role === 'ADMIN'">
                            <mat-icon>settings</mat-icon>
                            <span>Types documents</span>
                        </a>
                        <a mat-list-item 
                           routerLink="/admin-users" 
                           routerLinkActive="active"
                           *ngIf="(currentUser$ | async)?.role === 'ADMIN'">
                            <mat-icon>people</mat-icon>
                            <span>Utilisateurs</span>
                        </a>
                    </mat-nav-list>
                </mat-sidenav>

                <mat-sidenav-content>
                    <mat-toolbar color="primary">
                        <button 
                            type="button" 
                            aria-label="Toggle sidenav" 
                            mat-icon-button 
                            (click)="drawer.toggle()">
                            <mat-icon aria-label="Side nav toggle icon">menu</mat-icon>
                        </button>
                        <span>Synelia - Gestion des Demandes</span>
                        <span class="spacer"></span>
                        <div class="user-info" *ngIf="currentUser$ | async as user">
                            <span>{{user.prenom}} {{user.nom}}</span>
                            <button mat-icon-button [matMenuTriggerFor]="userMenu">
                                <mat-icon>account_circle</mat-icon>
                            </button>
                            <mat-menu #userMenu="matMenu">
                                <button mat-menu-item routerLink="/profil">
                                    <mat-icon>person</mat-icon>
                                    <span>Profil</span>
                                </button>
                                <button mat-menu-item (click)="logout()">
                                    <mat-icon>logout</mat-icon>
                                    <span>Déconnexion</span>
                                </button>
                            </mat-menu>
                        </div>
                    </mat-toolbar>

                    <main class="main-content">
                        <router-outlet></router-outlet>
                    </main>
                </mat-sidenav-content>
            </mat-sidenav-container>
        </ng-container>

        <ng-template #plain>
            <router-outlet></router-outlet>
        </ng-template>
    `,
    styles: [`
        .sidenav-container {
            height: 100vh;
        }

        .sidenav {
            width: 250px;
        }

        .sidenav .mat-toolbar {
            background: inherit;
        }

        .mat-toolbar.mat-primary {
            position: sticky;
            top: 0;
            z-index: 1;
        }

        .spacer {
            flex: 1 1 auto;
        }

        .user-info {
            display: flex;
            align-items: center;
            gap: 8px;
        }

        .main-content {
            padding: 20px;
            min-height: calc(100vh - 64px);
            background-color: #f5f5f5;
        }

        .mat-nav-list .mat-list-item.active {
            background-color: rgba(0, 0, 0, 0.04);
        }

        .mat-nav-list .mat-list-item mat-icon {
            margin-right: 16px;
        }
    `]
})
export class AppComponent {
    title = 'synelia-demandes';
    currentUser$: Observable<User | null>;
    showShell = true;

    constructor(private authService: AuthService, private router: Router) {
        this.currentUser$ = this.authService.getCurrentUser();

        this.router.events
            .pipe(filter(e => e instanceof NavigationEnd))
            .subscribe((e: any) => {
                const url: string = e.urlAfterRedirects || e.url || '';
                this.showShell = !url.startsWith('/login');
            });
    }

    logout() {
        this.authService.logout();
        this.router.navigate(['/login']);
    }
}
