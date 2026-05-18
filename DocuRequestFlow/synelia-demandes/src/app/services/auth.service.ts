// src/app/services/auth.service.ts
// Service Angular pour gérer l'authentification des utilisateurs, le stockage de l'état et les rôles.
// Utilise HttpClient pour communiquer avec le backend et RxJS pour la gestion des flux de données.

import { Injectable } from '@angular/core';
import { BehaviorSubject, Observable, throwError } from 'rxjs';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { tap, catchError, map } from 'rxjs/operators';
import { User, UserRole, mapUserDtoToUser } from '../models/user.model';
import { environment } from '../../environments/environment';  // Import environment

// AuthService
// Cette classe est utilisée pour gérer l'authentification des utilisateurs, le stockage de l'état et les rôles.
@Injectable({
    providedIn: 'root'
})
export class AuthService {
    // currentUser$
    // Cette observable est utilisée pour récupérer l'utilisateur connecté.
    private currentUser$ = new BehaviorSubject<User | null>(null);
    // isAuthenticated$
    // Cette observable est utilisée pour vérifier si l'utilisateur est authentifié.
    private isAuthenticated$ = new BehaviorSubject<boolean>(false);
    private apiUrl = environment.apiUrl + '/userManager';  // Utiliser environment.apiUrl

    // constructor
    // Cette méthode est utilisée pour initialiser le service.
    constructor(private http: HttpClient) {
        // Charge user de localStorage au démarrage (persistance)
        const storedUser = localStorage.getItem('currentUser');
        if (storedUser) {
            this.currentUser$.next(JSON.parse(storedUser));
            this.isAuthenticated$.next(true);
        }
    }

    // getCurrentUser
    // Cette méthode est utilisée pour récupérer l'utilisateur connecté.
    getCurrentUser(): Observable<User | null> {
        return this.currentUser$.asObservable();
    }

    // isAuthenticated
    // Cette méthode est utilisée pour vérifier si l'utilisateur est authentifié.
    isAuthenticated(): Observable<boolean> {
        return this.isAuthenticated$.asObservable();
    }

    // login
    // Cette méthode est utilisée pour se connecter.
    login(email: string, password: string): Observable<User> {
        const body = { data: { email, password } };  // Structure Request<UserDto>
        const headers = new HttpHeaders({ 'Content-Type': 'application/json' });

        return this.http.post<any>(`${this.apiUrl}/connexion`, body, { headers }).pipe(
            map(response => {
                if (response.hasError) {
                    throw new Error(response.status?.message || 'Échec de l\'authentification');
                }
                if (!response.items || response.items.length === 0) {
                    throw new Error('Aucun utilisateur renvoyé');
                }
                return mapUserDtoToUser(response.items[0]);  // Map et retourne l'User
            }),
            tap(user => {
                this.currentUser$.next(user);
                this.isAuthenticated$.next(true);
                localStorage.setItem('currentUser', JSON.stringify(user));  // Persiste
            }),
            catchError(err => {
                console.error('Erreur login:', err);
                this.isAuthenticated$.next(false);
                return throwError(() => err);
            })
        );
    }

    // logout
    // Cette méthode est utilisée pour se déconnecter.
    logout(): void {
        this.currentUser$.next(null);
        this.isAuthenticated$.next(false);
        localStorage.removeItem('currentUser');
        // Appelle backend /deconnexion si besoin (avec ID user)
    }

    // hasRole
    // Cette méthode est utilisée pour vérifier si l'utilisateur a un rôle.
    hasRole(role: UserRole): Observable<boolean> {
        return this.getCurrentUser().pipe(map(user => user?.role === role));
    }

    // refreshCurrentUser
    // Cette méthode est utilisée pour recharger l'utilisateur depuis le backend.
    refreshCurrentUser(userId: number): void {
        this.http.get<any>(`${environment.apiUrl}/user/get/${userId}`).pipe(
            map(response => {
                if (response.hasError || !response.items || response.items.length === 0) {
                    return null;
                }
                return mapUserDtoToUser(response.items[0]);
            }),
            tap(user => {
                if (user) {
                    this.currentUser$.next(user);
                    this.isAuthenticated$.next(true);
                    localStorage.setItem('currentUser', JSON.stringify(user));
                }
            }),
            catchError(err => {
                console.error('Erreur refreshCurrentUser:', err);
                return throwError(() => err);
            })
        ).subscribe();
    }

    // canValidate
    // Cette méthode est utilisée pour vérifier si l'utilisateur peut valider.
    canValidate(): Observable<boolean> {
        return this.getCurrentUser().pipe(map(user => user?.role === UserRole.VALIDATEUR || user?.role === UserRole.ADMIN));
    }
}