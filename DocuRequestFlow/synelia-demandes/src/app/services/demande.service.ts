// src/app/services/demande.service.ts
// Service Angular pour gérer les opérations liées aux demandes, interagissant avec les endpoints du backend définis dans DemandeController.
// Gère la création, la mise à jour, la sauvegarde en brouillon, la soumission, et la récupération des demandes, avec prise en charge des pièces jointes.

import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, map, switchMap } from 'rxjs/operators';
import { Demande, DemandeDto, Response, StatutDemande, ValeurChamp, PieceJointe, HistoriqueAction, TypeAction, PieceJointePieceRequise, EtapeValidation, DemandeNotification } from '../models/demande.model';
import { environment } from '../../environments/environment';
import { AuthService } from './auth.service'; // Importation de AuthService

import { Request } from '../models'; // index.ts - format avec 'data'

// Interface pour les requêtes avec FormData (create, update, etc.)
interface RequestWithDatas<T> {
	datas: T[];
	user: string;
	isSimpleLoading: boolean;
}


// DemandeService
// Cette classe est utilisée pour gérer les demandes.
@Injectable({
	providedIn: 'root'
})
export class DemandeService {
	private apiUrl = `${environment.apiUrl}/demande`;

	// constructor
	// Cette méthode est utilisée pour initialiser le service.
	constructor(
		private http: HttpClient,
		private authService: AuthService // Injection de AuthService
	) { }

	// getDemandes
	// Cette méthode est utilisée pour récupérer la liste des demandes.
	/**
	 * Récupère la liste des demandes en fonction des critères de filtrage.
	 * Appelle l'endpoint /demande/getByCriteria avec un Request<DemandeDto>.
	 * @param filters Critères de filtrage (statut, typeDocumentId, etc.)
	 * @param isSimpleLoading Si true, charge uniquement les données de base (sans associations)
	 * @returns Observable contenant la liste des demandes
	 */
	getDemandes(filters: Partial<DemandeDto> = {}, isSimpleLoading: boolean = false): Observable<Demande[]> {
		return this.authService.getCurrentUser().pipe(
			switchMap(user => {
				if (!user?.id) {
					return throwError(() => new Error('Utilisateur non authentifié'));
				}

				// Utiliser le format 'data' comme dans TypeDocumentService
				const request: Request<Partial<DemandeDto>> = {
					user: user.id.toString(),
					isSimpleLoading,
					data: filters
				};

				return this.http.post<Response<Demande>>(`${this.apiUrl}/getByCriteria`, request).pipe(
					map(response => {
						if (response.hasError) {
							throw new Error(response.status?.message || 'Erreur inconnue');
						}
						return response.items || [];
					}),
					catchError(this.handleError)
				);
			})
		);
	}




	// getDemandeById
	// Cette méthode est utilisée pour récupérer une demande spécifique par son ID.
	/**
	 * Récupère une demande spécifique par son ID.
	 * Appelle l'endpoint /demande/getByCriteria avec un filtre sur l'ID.
	 * @param id ID de la demande
	 * @param isSimpleLoading Si true, charge uniquement les données de base
	 * @returns Observable contenant la demande ou undefined si non trouvée
	 */
	getDemandeById(id: number, isSimpleLoading: boolean = false): Observable<Demande | undefined> {
		return this.authService.getCurrentUser().pipe(
			switchMap(user => {
				if (!user?.id) {
					return throwError(() => new Error('Utilisateur non authentifié'));
				}
				const request: Request<Partial<DemandeDto>> = {
					user: user.id.toString(),
					isSimpleLoading,
					data: { id }
				};
				return this.http.post<Response<Demande>>(`${this.apiUrl}/getByCriteria`, request).pipe(
					map(response => {
						if (response.hasError) {
							throw new Error(response.status.message);
						}
						const demande = response.items?.[0];

						if (demande) {
							demande.createdAt = this.convertToIso(demande.createdAt) ?? demande.createdAt;
							demande.updatedAt = this.convertToIso(demande.updatedAt) ?? demande.updatedAt;
							demande.dateSoumission = this.convertToIso(demande.dateSoumission) ?? demande.dateSoumission;
							demande.dateApprouve = this.convertToIso(demande.dateApprouve) ?? demande.dateApprouve;
							demande.dateRejet = this.convertToIso(demande.dateRejet) ?? demande.dateRejet;
							demande.dateBrouillon = this.convertToIso(demande.dateBrouillon) ?? demande.dateBrouillon;
							demande.dateEnCours = this.convertToIso(demande.dateEnCours) ?? demande.dateEnCours;

							if (demande.etapeValidations) {
								demande.etapeValidations = demande.etapeValidations.map(ev => ({
									...ev,
									dateDebut: this.convertToIso(ev.dateDebut) ?? ev.dateDebut,
									dateFin: this.convertToIso(ev.dateFin) ?? ev.dateFin
								}));
							}
							if (demande.historiqueAction) {
								demande.historiqueAction = demande.historiqueAction.map(ha => ({
									...ha,
									dateAction: this.convertToIso(ha.dateAction) ?? ha.dateAction
								}));
							}

							if (demande.piecesJointes) {
								demande.piecesJointes = demande.piecesJointes.map((pj: any) => ({
									id: pj.id || pj.pieceJointeId,
									nomFichier: pj.nomFichier || pj.fileName || pj.filename,
									cheminFichier: pj.cheminFichier,
									tailleOctets: pj.tailleOctets || pj.size || pj.fileSize,
									pieceRequiseId: pj.pieceRequiseId || pj.pieceRequise_id || pj.requiredPieceId,
								})).filter(pj => pj.id && pj.nomFichier);
							}
						}
						return demande;
					}),
					catchError(this.handleError)
				);
			})
		);
	}

	private convertToIso(dateStr?: string): string | undefined {
		if (!dateStr) return undefined;
		if (dateStr.match(/^\d{4}-\d{2}-\d{2}/)) return dateStr;
		const [datePart, timePart] = dateStr.split(' ');
		const parts = datePart.split('/');
		if (parts.length === 3) {
			const [day, month, year] = parts;
			const iso = `${year}-${month.padStart(2,'0')}-${day.padStart(2,'0')}`;
			return timePart ? `${iso}T${timePart}` : iso;
		}
		const partsDash = dateStr.split('-');
		if (partsDash.length === 3 && partsDash[0].length <= 2) {
			const [day, month, year] = partsDash;
			const iso = `${year}-${month.padStart(2,'0')}-${day.padStart(2,'0')}`;
			return iso;
		}
		return dateStr;
	}

	// Cette méthode est utilisée pour créer une nouvelle demande.
	/**
	 * Crée une nouvelle demande.
	 * Appelle l'endpoint /demande/create avec un Request<DemandeDto>.
	 * @param demandeDto Données de la demande à créer
	 * @returns Observable contenant la demande créée
	 */
	// CREATE DEMANDE (soumission directe) → CORRIGÉE
	// 1. createDemande (soumission directe)
	// IMPORTANT: Toujours utiliser FormData car le backend attend multipart/form-data
	createDemande(demandeDto: DemandeDto): Observable<Demande> {
		return this.authService.getCurrentUser().pipe(
			switchMap(user => {
				if (!user?.id) throw new Error('Utilisateur non authentifié');

				// Toujours utiliser FormData (le backend attend multipart/form-data)
				const formData = new FormData();
				const requestPayload = {
					user: user.id.toString(),
					isSimpleLoading: false,
					datas: [demandeDto]
				};
				formData.append('request', JSON.stringify(requestPayload));

				// Ajouter les fichiers s'il y en a
				demandeDto.piecesJointes?.forEach(pj => {
					if (pj.file instanceof File) {
						formData.append('files', pj.file, pj.file.name);
					}
				});

				return this.http.post<Response<Demande>>(`${this.apiUrl}/create`, formData).pipe(
					map(res => {
						if (res.hasError) throw new Error(res.status?.message || 'Erreur création');
						return res.items[0];
					}),
					catchError(this.handleError)
				);
			})
		);
	}
	/**
	 * Met à jour une demande existante.
	 * Appelle l'endpoint /demande/update avec un Request<DemandeDto>.
	 * @param demandeDto Données de la demande à mettre à jour
	 * @returns Observable contenant la demande mise à jour
	 */
	/*******  1a04c37f-a4d8-4ee4-958d-c1a4506f8b7d  *******/
	updateDemande(demandeDto: DemandeDto): Observable<Demande> {
		return this.authService.getCurrentUser().pipe(
			switchMap(user => {
				if (!user?.id) return throwError(() => new Error('Utilisateur non authentifié'));

				const request: RequestWithDatas<DemandeDto> = {
					user: user.id.toString(),
					isSimpleLoading: false,
					datas: [demandeDto]
				};

				return this.http.post<Response<Demande>>(`${this.apiUrl}/update`, request).pipe(
					map(response => {
						if (response.hasError) throw new Error(response.status.message);
						return response.items[0];
					}),
					catchError(this.handleError)
				);
			})
		);
	}




	// deleteDemande
	// Cette méthode est utilisée pour supprimer une demande existante.
	/**
	 * Supprime une demande existante.
	 * Appelle l'endpoint /demande/delete avec un Request<DemandeDto>.
	 * @param id ID de la demande à supprimer
	 * @returns Observable contenant la demande supprimée
	 */
	deleteDemande(id: number): Observable<Demande> {
		return this.authService.getCurrentUser().pipe(
			switchMap(user => {
				if (!user?.id) {
					return throwError(() => new Error('Utilisateur non authentifié'));
				}
				const request: Request<Partial<DemandeDto>> = {
					user: user.id.toString(),
					isSimpleLoading: false,
					data: { id }
				};
				return this.http.post<Response<Demande>>(`${this.apiUrl}/delete`, request).pipe(
					map(response => {
						if (response.hasError) {
							throw new Error(response.status.message);
						}
						return response.items[0];
					}),
					catchError(this.handleError)
				);
			})
		);
	}

	// Cette méthode est utilisée pour enregistrer une demande en tant que brouillon.
	/**
	 * Enregistre une demande en tant que brouillon.
	 * Appelle l'endpoint /demande/saveBrouillon avec un Request<DemandeDto> et les fichiers associés.
	 * @param demandeDto Données de la demande à sauvegarder
	 * @returns Observable contenant la demande enregistrée
	 */
	// 2. saveAsDraft (brouillon)
	// ========================================================================
	// 2. SAUVEGARDE EN BROUILLON → CORRIGÉE
	// ========================================================================
	saveAsDraft(demandeDto: DemandeDto): Observable<Demande> {
		return this.authService.getCurrentUser().pipe(
			switchMap(user => {
				if (!user?.id) throw new Error('Utilisateur non authentifié');

				const formData = new FormData();

				const cleanDto = {
					...demandeDto,
					piecesJointes: demandeDto.piecesJointes?.map(pj => ({
						id: pj.id || 0,
						nomFichier: pj.nomFichier,
						tailleOctets: pj.tailleOctets,
						pieceRequiseId: pj.pieceRequiseId
					})) || []
				};

				formData.append('request', JSON.stringify({
					user: user.id.toString(),
					isSimpleLoading: false,
					datas: [cleanDto]
				}));

				demandeDto.piecesJointes?.forEach(pj => {
					if (pj.file instanceof File) {
						formData.append('files', pj.file, pj.file.name);
					}
				});

				// SUPPRIME LES HEADERS !!!
				return this.http.post<Response<Demande>>(`${this.apiUrl}/saveBrouillon`, formData).pipe(
					map(res => res.items[0]),
					catchError(this.handleError)
				);
			})
		);
	}

	// updateDraft
	// Cette méthode est utilisée pour mettre à jour un brouillon existant.
	/**
	 * Met à jour un brouillon existant (sans le soumettre).
	 * Appelle l'endpoint /demande/updateBrouillon.
	 * @param demandeDto Données du brouillon à mettre à jour
	 * @returns Observable contenant le brouillon mis à jour
	 */
	updateDraft(demandeDto: DemandeDto): Observable<Demande> {
		return this.authService.getCurrentUser().pipe(
			switchMap(user => {
				if (!user?.id) throw new Error('Utilisateur non authentifié');

				const formData = new FormData();
				const cleanDto = {
					...demandeDto,
					piecesJointes: demandeDto.piecesJointes?.map(pj => ({
						id: pj.id || 0,
						nomFichier: pj.nomFichier,
						tailleOctets: pj.tailleOctets,
						pieceRequiseId: pj.pieceRequiseId
					})) || []
				};
				formData.append('request', JSON.stringify({
					user: user.id.toString(),
					isSimpleLoading: false,
					datas: [cleanDto]
				}));

				demandeDto.piecesJointes?.forEach(pj => {
					if (pj.file instanceof File) {
						formData.append('files', pj.file, pj.file.name);
					}
				});

				return this.http.post<Response<Demande>>(`${this.apiUrl}/updateBrouillon`, formData).pipe(
					map(res => res.items[0]),
					catchError(this.handleError)
				);
			})
		);
	}

	// submitDemande
	// Cette méthode est utilisée pour soumettre un brouillon pour validation.
	/**
	 * Soumet un brouillon pour validation.
	 * Appelle l'endpoint /demande/sendBrouillon avec un Request<DemandeDto> et les fichiers associés.
	 * @param draftId ID du brouillon à soumettre
	 * @param demandeDto Données de la demande à soumettre
	 * @returns Observable contenant la demande soumise
	 */
	// 3. submitDemande (soumission d'un brouillon)
	// ========================================================================
	// 3. SOUMISSION D'UN BROUILLON → CORRIGÉE
	// ========================================================================
	// IMPORTANT: Toujours utiliser FormData car le backend /submit attend multipart/form-data
	submitDemande(draftId: number, demandeDto: DemandeDto): Observable<Demande> {
		return this.authService.getCurrentUser().pipe(
			switchMap(user => {
				if (!user?.id) throw new Error('Utilisateur non authentifié');

				// Toujours utiliser FormData (le backend attend multipart/form-data)
				const formData = new FormData();
				const cleanDto = {
					...demandeDto,
					id: draftId,
					piecesJointes: demandeDto.piecesJointes?.map(pj => ({
						id: pj.id || 0,
						nomFichier: pj.nomFichier,
						tailleOctets: pj.tailleOctets,
						pieceRequiseId: pj.pieceRequiseId
					})) || []
				};
				formData.append('request', JSON.stringify({
					user: user.id.toString(),
					isSimpleLoading: false,
					datas: [cleanDto]
				}));

				// Ajouter les fichiers s'il y en a
				demandeDto.piecesJointes?.forEach(pj => {
					if (pj.file instanceof File) {
						formData.append('files', pj.file, pj.file.name);
					}
				});

				return this.http.post<Response<Demande>>(`${this.apiUrl}/submit`, formData).pipe(
					map(res => res.items[0]),
					catchError(this.handleError)
				);
			})
		);
	}

	// addPieceJointe
	// Cette méthode est utilisée pour ajouter une pièce jointe à une demande existante.
	/**
	 * Ajoute une pièce jointe à une demande existante (utilisé pour les mises à jour).
	 * Met à jour la demande via /demande/update.
	 * @param demandeId ID de la demande
	 * @param pieceJointe Pièce jointe à ajouter
	 * @returns Observable contenant la demande mise à jour
	 */
	addPieceJointe(demandeId: number, pieceJointe: PieceJointe): Observable<Demande> {
		return this.authService.getCurrentUser().pipe(
			switchMap(user => {
				if (!user?.id) {
					return throwError(() => new Error('Utilisateur non authentifié'));
				}
				return this.getDemandeById(demandeId).pipe(
					switchMap(demande => {
						if (!demande) {
							return throwError(() => new Error('Demande non trouvée'));
						}
						const demandeDto: DemandeDto = {
							id: demande.id,
							userId: demande.userId,
							typeDocumentId: demande.typeDocumentId,
							statut: demande.statut,
							commentaireDemandeur: demande.commentaireDemandeur,
							valeursChamps: demande.valeursChamps,
							piecesJointes: [...(demande.piecesJointes || []), pieceJointe]
						};
						return this.updateDemande(demandeDto);
					}),
					catchError(this.handleError)
				);
			})
		);
	}

	// removePieceJointe
	// Cette méthode est utilisée pour supprimer une pièce jointe d'une demande existante.
	/**
	 * Supprime une pièce jointe d'une demande existante.
	 * Met à jour la demande via /demande/update.
	 * @param demandeId ID de la demande
	 * @param pieceJointeId ID de la pièce jointe à supprimer
	 * @returns Observable indiquant si la suppression a réussi
	 */
	removePieceJointe(demandeId: number, pieceJointeId: number): Observable<boolean> {
		return this.authService.getCurrentUser().pipe(
			switchMap(user => {
				if (!user?.id) {
					return throwError(() => new Error('Utilisateur non authentifié'));
				}
				return this.getDemandeById(demandeId).pipe(
					switchMap(demande => {
						if (!demande) {
							return throwError(() => new Error('Demande non trouvée'));
						}
						const updatedPieces = demande.piecesJointes?.filter(p => p.id !== pieceJointeId) || [];
						const demandeDto: DemandeDto = {
							id: demande.id,
							userId: demande.userId,
							typeDocumentId: demande.typeDocumentId,
							statut: demande.statut,
							commentaireDemandeur: demande.commentaireDemandeur,
							valeursChamps: demande.valeursChamps,
							piecesJointes: updatedPieces
						};
						return this.updateDemande(demandeDto).pipe(
							map(() => true)
						);
					}),
					catchError(this.handleError)
				);
			})
		);
	}

	// searchDemandes
	// Cette méthode est utilisée pour rechercher des demandes avec des filtres.
	/**
	 * Recherche des demandes avec des filtres.
	 * Appelle l'endpoint /demande/getByCriteria avec les filtres fournis.
	 * @param filters Critères de filtrage (statut, typeDocumentId, etc.)
	 * @param isSimpleLoading Si true, charge uniquement les données de base
	 * @returns Observable contenant la liste des demandes filtrées
	 */
	searchDemandes(filters: Partial<DemandeDto>, isSimpleLoading: boolean = false): Observable<Demande[]> {
		return this.getDemandes(filters, isSimpleLoading);
	}



	// handleError
	// Cette méthode est utilisée pour gérer les erreurs HTTP et retourner un message clair.
	/**
	 * Gère les erreurs HTTP et retourne un message clair.
	 * @param error Erreur HTTP
	 * @returns Observable contenant l'erreur
	 */
	private handleError(error: HttpErrorResponse): Observable<never> {
		let errorMessage = 'Une erreur est survenue';
		if (error.error instanceof ErrorEvent) {
			// Erreur côté client
			errorMessage = `Erreur: ${error.error.message}`;
		} else {
			// Erreur côté serveur
			errorMessage = error.error?.status?.message || `Code: ${error.status}, Message: ${error.message}`;
		}
		return throwError(() => new Error(errorMessage));
	}
}