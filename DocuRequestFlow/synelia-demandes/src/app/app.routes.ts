// app.routes.ts
// Ce fichier définit les routes de l'application Angular.
// Il contient les chemins vers les différents composants et leurs gardes d'accès.	
import { Routes } from '@angular/router';
import { AuthGuard } from './services';

// routes
// Cette constante définit les routes de l'application.
export const routes: Routes = [
	// route pour la page de login
	{
		path: '',
		redirectTo: '/login',
		pathMatch: 'full'
	},
	// route pour la page de dashboard
	{
		path: 'dashboard',
		loadComponent: () => import('./components/dashboard/dashboard.component').then(m => m.DashboardComponent),
		canActivate: [AuthGuard]
	},
	// route pour la page de documents
	{
		path: 'documents',
		loadComponent: () => import('./components/document-selection/document-selection.component').then(m => m.DocumentSelectionComponent),
		canActivate: [AuthGuard]
	},
	// route pour la page de création de demande
	{
		path: 'create-request/:typeId',
		loadComponent: () => import('./components/create-request/create-request.component').then(m => m.CreateRequestComponent),
		canActivate: [AuthGuard]
	},
	// route pour la page d'édition de demande
	{
		path: 'edit-request/:demandeId',
		loadComponent: () => import('./components/create-request/create-request.component').then(m => m.CreateRequestComponent),
		canActivate: [AuthGuard]
	},
	// route pour la page de détail de demande
	{
		path: 'request/:id',
		loadComponent: () => import('./components/request-detail/request-detail.component').then(m => m.RequestDetailComponent),
		canActivate: [AuthGuard]
	},
	// route pour la page de validation de demande
	{
		path: 'validation',
		loadComponent: () => import('./components/validation/validation.component').then(m => m.ValidationComponent),
		canActivate: [AuthGuard]
	},
	// route pour la page de login
	{
		path: 'login',
		loadComponent: () => import('./components/login/login.component').then(m => m.LoginComponent)
	},
	// route pour la page admin - gestion des types documents
	{
		path: 'admin-types-documents',
		loadComponent: () => import('./components/admin-type-documents/admin-type-documents.component').then(m => m.AdminTypeDocumentsComponent),
		canActivate: [AuthGuard]
	},
	// route pour la page admin - gestion des comptes utilisateurs
	{
		path: 'admin-users',
		loadComponent: () => import('./components/admin-users/admin-users.component').then(m => m.AdminUsersComponent),
		canActivate: [AuthGuard]
	},
	// route pour la page d'erreur
	{
		path: '**',
		redirectTo: '/dashboard'
	}
];