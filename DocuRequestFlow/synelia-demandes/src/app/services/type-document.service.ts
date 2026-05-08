// src/app/services/type-document.service.ts
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, forkJoin, of } from 'rxjs';
import { catchError, map, switchMap, tap, shareReplay } from 'rxjs/operators';
import { throwError } from 'rxjs';
import { TypeDocument, PieceRequise, EtapeWorkflow, ChampFormulaire, Response, Request } from '../models';
import { AuthService } from './auth.service';
import { environment } from '../../environments/environment';

interface SearchCriteria {
    typeDocumentId?: number;
    id?: number;
}

@Injectable({
    providedIn: 'root'
})
export class TypeDocumentService {
    private apiBaseUrl = environment.apiUrl;
    private apiUrl = `${this.apiBaseUrl}/typeDocument`;
    private pieceRequiseUrl = `${this.apiBaseUrl}/pieceRequise`;
    private etapeWorkflowUrl = `${this.apiBaseUrl}/etapeWorkflow`;
    private champFormulaireUrl = `${this.apiBaseUrl}/champFormulaire`;

    constructor(
        private http: HttpClient,
        private authService: AuthService
    ) {}

    /**
     * Récupère tous les types de documents avec leurs pièces requises, étapes de workflow et champs de formulaire.
     * @returns Observable contenant la liste des types de documents
     */
    getTypesDocuments(): Observable<TypeDocument[]> {
        return this.authService.getCurrentUser().pipe(
            switchMap(user => {
                console.log('Current user:', user);
                if (!user?.id) {
                    console.error('No user ID found');
                    return throwError(() => new Error('Utilisateur non authentifié'));
                }
                const request: Request<Partial<TypeDocument>> = {
                    user: user.id.toString(),
                    isSimpleLoading: false,
                    data: {
                        id: undefined, // Utilisez undefined au lieu de ''
                        libelle: '',
                        description: '',
                        categorie: '',
                        service: '',
                        modelePdf: '',
                        createdBy: undefined, // Utilisez undefined au lieu de ''
                        updatedBy: undefined,
                        deletedBy: undefined,
                        updatedAt: '',
                        createdAt: '',
                        isDeleted: undefined // Utilisez undefined au lieu de ''
                    }
                };
                console.log('Request to /typeDocument/getByCriteria:', request);
                return this.http.post<Response<TypeDocument>>(`${this.apiUrl}/getByCriteria`, request).pipe(
                    tap(response => console.log('Response from /typeDocument/getByCriteria:', response)),
                    map(response => {
                        if (response.hasError) {
                            console.error('API error:', response.status);
                            return [];
                        }
                        return response.items || [];
                    }),
                    switchMap(types => {
                        console.log('Types after mapping:', types);
                        if (!types.length) {
                            console.log('No types returned, emitting empty array');
                            return of([]);
                        }
                        const requests = types.map(type =>
                            forkJoin({
                                pieces: this.getPiecesRequises(type.id, user.id.toString()).pipe(
                                    tap(pieces => console.log(`Pieces for type ${type.id}:`, pieces))
                                ),
                                etapes: this.getEtapesWorkflow(type.id, user.id.toString()).pipe(
                                    tap(etapes => console.log(`Etapes for type ${type.id}:`, etapes))
                                ),
                                champs: this.getChampsFormulaire(type.id, user.id.toString()).pipe(
                                    tap(champs => console.log(`Champs for type ${type.id}:`, champs))
                                )
                            }).pipe(
                                map(({ pieces, etapes, champs }) => ({
                                    ...type,
                                    piecesRequises: pieces || [],
                                    etapesWorkflow: etapes || [],
                                    champsFormulaire: champs || []
                                }))
                            )
                        );
                        console.log('Combining requests for types:', types.map(t => t.id));
                        return forkJoin(requests);
                    }),
                    tap(finalTypes => console.log('Final types documents:', finalTypes)),
                    catchError(error => {
                        console.error('Error in getTypesDocuments:', error);
                        return this.handleError(error);
                    }),
                    shareReplay(1)
                );
            })
        );
    }

    /**
     * Récupère un type de document spécifique par son ID, avec ses pièces requises, étapes de workflow et champs de formulaire.
     * @param id ID du type de document
     * @returns Observable contenant le type de document ou undefined si non trouvé
     */
    getTypeDocumentById(id: number): Observable<TypeDocument | undefined> {
        return this.authService.getCurrentUser().pipe(
            switchMap(user => {
                console.log('Current user for getTypeDocumentById:', user);
                if (!user?.id) {
                    console.error('No user ID found for getTypeDocumentById');
                    return throwError(() => new Error('Utilisateur non authentifié'));
                }
                const request: Request<Partial<TypeDocument>> = {
                    user: user.id.toString(),
                    isSimpleLoading: false,
                    data: { id } // id est un number, pas besoin de toString()
                };
                console.log('Request to /typeDocument/getByCriteria:', request);
                return this.http.post<Response<TypeDocument>>(`${this.apiUrl}/getByCriteria`, request).pipe(
                    tap(response => console.log('Response from /typeDocument/getByCriteria:', response)),
                    map(response => {
                        if (response.hasError) {
                            console.error('API error in getTypeDocumentById:', response.status);
                            return undefined;
                        }
                        const typeDoc = response.items?.[0];
                        if (!typeDoc) {
                            console.log('No type document found for id:', id);
                            return undefined;
                        }
                        return forkJoin({
                            pieces: this.getPiecesRequises(typeDoc.id, user.id.toString()),
                            etapes: this.getEtapesWorkflow(typeDoc.id, user.id.toString()),
                            champs: this.getChampsFormulaire(typeDoc.id, user.id.toString())
                        }).pipe(
                            map(({ pieces, etapes, champs }) => ({
                                ...typeDoc,
                                piecesRequises: pieces || [],
                                etapesWorkflow: etapes || [],
                                champsFormulaire: champs || []
                            }))
                        );
                    }),
                    switchMap(observable => observable || of(undefined)),
                    catchError(error => {
                        console.error('Error in getTypeDocumentById:', error);
                        return this.handleError(error);
                    })
                );
            })
        );
    }

    /**
     * Recherche des types de documents en fonction d'une requête, catégorie ou service.
     * @param query Requête de recherche
     * @param categorie Catégorie pour filtrer
     * @param service Service pour filtrer
     * @returns Observable contenant la liste des types de documents filtrés
     */
    searchTypesDocuments(query: string, categorie?: string, service?: string): Observable<TypeDocument[]> {
        return this.getTypesDocuments().pipe(
            map(types => {
                let filtered = types;
                if (query) {
                    const searchLower = query.toLowerCase();
                    filtered = filtered.filter(type =>
                        (type.libelle ?? '').toLowerCase().includes(searchLower) ||
                        (type.description ?? '').toLowerCase().includes(searchLower)
                    );
                }
                if (categorie) {
                    filtered = filtered.filter(type => type.categorie === categorie);
                }
                if (service) {
                    filtered = filtered.filter(type => type.service === service);
                }
                console.log('Filtered types in searchTypesDocuments:', filtered);
                return filtered;
            }),
            catchError(error => {
                console.error('Error in searchTypesDocuments:', error);
                return this.handleError(error);
            })
        );
    }

    /**
     * Récupère les pièces requises pour un type de document donné.
     * @param typeDocumentId ID du type de document
     * @param userId ID de l'utilisateur
     * @returns Observable contenant la liste des pièces requises
     */
    private getPiecesRequises(typeDocumentId: number, userId: string): Observable<PieceRequise[]> {
        const request: Request<SearchCriteria> = {
            user: userId,
            isSimpleLoading: false,
            data: { typeDocumentId }
        };
        console.log('Request to /pieceRequise/getByCriteria:', request);
        return this.http.post<Response<PieceRequise>>(`${this.pieceRequiseUrl}/getByCriteria`, request).pipe(
            tap(response => console.log('Response from /pieceRequise/getByCriteria:', response)),
            map(response => response.items || []),
            catchError(error => {
                console.error(`Error fetching pieces for typeDocumentId ${typeDocumentId}:`, error);
                return of([]);
            })
        );
    }

    /**
     * Récupère les étapes de workflow pour un type de document donné.
     * @param typeDocumentId ID du type de document
     * @param userId ID de l'utilisateur
     * @returns Observable contenant la liste des étapes de workflow
     */
    private getEtapesWorkflow(typeDocumentId: number, userId: string): Observable<EtapeWorkflow[]> {
        const request: Request<SearchCriteria> = {
            user: userId,
            isSimpleLoading: false,
            data: { typeDocumentId }
        };
        console.log('Request to /etapeWorkflow/getByCriteria:', request);
        return this.http.post<Response<EtapeWorkflow>>(`${this.etapeWorkflowUrl}/getByCriteria`, request).pipe(
            tap(response => console.log('Response from /etapeWorkflow/getByCriteria:', response)),
            map(response => response.items || []),
            catchError(error => {
                console.error(`Error fetching etapes for typeDocumentId ${typeDocumentId}:`, error);
                return of([]);
            })
        );
    }

    /**
     * Récupère les champs de formulaire pour un type de document donné.
     * @param typeDocumentId ID du type de document
     * @param userId ID de l'utilisateur
     * @returns Observable contenant la liste des champs de formulaire
     */
    private getChampsFormulaire(typeDocumentId: number, userId: string): Observable<ChampFormulaire[]> {
        const request: Request<SearchCriteria> = {
            user: userId,
            isSimpleLoading: false,
            data: { typeDocumentId }
        };
        console.log('Request to /champFormulaire/getByCriteria:', request);
        return this.http.post<Response<ChampFormulaire>>(`${this.champFormulaireUrl}/getByCriteria`, request).pipe(
            tap(response => console.log('Response from /champFormulaire/getByCriteria:', response)),
            map(response => response.items || []),
            catchError(error => {
                console.error(`Error fetching champs for typeDocumentId ${typeDocumentId}:`, error);
                return of([]);
            })
        );
    }

    /**
     * Gère les erreurs HTTP et retourne un message clair.
     * @param error Erreur à gérer
     * @returns Observable contenant l'erreur
     */
    private handleError(error: any): Observable<never> {
        console.error('Erreur lors de la récupération des types de documents:', error);
        return throwError(() => new Error('Erreur serveur, veuillez réessayer plus tard'));
    }
}