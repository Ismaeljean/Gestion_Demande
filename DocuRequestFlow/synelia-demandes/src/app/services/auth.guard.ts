// src/app/services/auth.guard.ts
// Service Angular pour gérer la protection des routes en fonction de l'authentification.
// Utilise AuthService pour vérifier si l'utilisateur est authentifié.

import { Injectable } from '@angular/core';
import { CanActivate, Router, UrlTree } from '@angular/router';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import { AuthService } from './auth.service';

// AuthGuard
// Cette classe est utilisée pour protéger les routes en fonction de l'authentification.
@Injectable({ providedIn: 'root' })
export class AuthGuard implements CanActivate {
  constructor(private auth: AuthService, private router: Router) {}

  // canActivate
  // Cette méthode est utilisée pour vérifier si l'utilisateur est authentifié.
  canActivate(): Observable<boolean | UrlTree> {
    return this.auth.isAuthenticated().pipe(
      map(isAuth => (isAuth ? true : this.router.parseUrl('/login')))
    );
  }
}
