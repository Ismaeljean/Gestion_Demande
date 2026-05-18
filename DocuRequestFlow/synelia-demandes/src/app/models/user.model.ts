// src/app/models/user.model.ts
// Modèle TypeScript pour représenter un utilisateur dans l'application.

// UserRole
// Cette énumération est utilisée pour définir les rôles des utilisateurs.
export enum UserRole {
	DEMANDEUR = 'DEMANDEUR',
	VALIDATEUR = 'VALIDATEUR',
	ADMIN = 'ADMIN'
}

// User
// Cette interface est utilisée pour définir l'utilisateur.
export interface User {
	id: number;
	nom: string;
	prenom: string;
	email: string;
	telephone?: string;
	role: UserRole;
	service: string;
	grade?: string;
}

// mapUserDtoToUser
// Cette fonction est utilisée pour mapper UserDto (backend) vers User (frontend)
export function mapUserDtoToUser(dto: any): User {
	return {
		id: dto.id,
		nom: dto.lastName,  // Backend: lastName -> Frontend: nom
		prenom: dto.firstName,  // Backend: firstName -> Frontend: prenom
		email: dto.email,
		telephone: dto.telephone,
		role: dto.role as UserRole,  // Assume string match enum
		service: dto.service,
		grade: dto.grade
	};
}