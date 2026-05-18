import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, map, switchMap } from 'rxjs/operators';
import { Response, EtapeValidation } from '../models/demande.model';
import { environment } from '../../environments/environment';
import { AuthService } from './auth.service';
import { Request } from '../models';

interface ValidationRequest {
    etapeValidationId?: number;
    demandeId?: number;
    action?: string;
    commentaire?: string;
    userId?: number;
    role?: string;
}

@Injectable({
    providedIn: 'root'
})
export class ValidationService {
    private apiUrl = `${environment.apiUrl}/validation`;

    constructor(
        private http: HttpClient,
        private authService: AuthService
    ) { }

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

    private convertDates(ev: EtapeValidation): EtapeValidation {
        return {
            ...ev,
            dateDebut: this.convertToIso(ev.dateDebut) ?? ev.dateDebut,
            dateFin: this.convertToIso(ev.dateFin) ?? ev.dateFin,
        };
    }

    getPending(): Observable<EtapeValidation[]> {
        return this.authService.getCurrentUser().pipe(
            switchMap(user => {
                if (!user?.id) {
                    return throwError(() => new Error('Utilisateur non authentifié'));
                }
                const data: ValidationRequest = {
                    userId: user.id,
                    role: user.role
                };
                const request: Request<ValidationRequest> = {
                    user: user.id.toString(),
                    isSimpleLoading: false,
                    data
                };
                return this.http.post<Response<EtapeValidation>>(`${this.apiUrl}/getPending`, request).pipe(
                    map(response => {
                        if (response.hasError) {
                            throw new Error(response.status?.message || 'Erreur inconnue');
                        }
                        return (response.items || []).map(ev => this.convertDates(ev));
                    }),
                    catchError(this.handleError)
                );
            })
        );
    }

    approve(etapeValidationId: number, commentaire?: string): Observable<EtapeValidation> {
        return this.authService.getCurrentUser().pipe(
            switchMap(user => {
                if (!user?.id) {
                    return throwError(() => new Error('Utilisateur non authentifié'));
                }
                const data: ValidationRequest = {
                    etapeValidationId,
                    userId: user.id,
                    commentaire
                };
                const request: Request<ValidationRequest> = {
                    user: user.id.toString(),
                    isSimpleLoading: false,
                    data
                };
                return this.http.post<Response<EtapeValidation>>(`${this.apiUrl}/approve`, request).pipe(
                    map(response => {
                        if (response.hasError) {
                            throw new Error(response.status?.message || 'Erreur lors de l\'approbation');
                        }
                        return this.convertDates(response.items[0]);
                    }),
                    catchError(this.handleError)
                );
            })
        );
    }

    reject(etapeValidationId: number, commentaire: string): Observable<EtapeValidation> {
        return this.authService.getCurrentUser().pipe(
            switchMap(user => {
                if (!user?.id) {
                    return throwError(() => new Error('Utilisateur non authentifié'));
                }
                const data: ValidationRequest = {
                    etapeValidationId,
                    userId: user.id,
                    commentaire
                };
                const request: Request<ValidationRequest> = {
                    user: user.id.toString(),
                    isSimpleLoading: false,
                    data
                };
                return this.http.post<Response<EtapeValidation>>(`${this.apiUrl}/reject`, request).pipe(
                    map(response => {
                        if (response.hasError) {
                            throw new Error(response.status?.message || 'Erreur lors du rejet');
                        }
                        return this.convertDates(response.items[0]);
                    }),
                    catchError(this.handleError)
                );
            })
        );
    }

    getHistory(demandeId: number): Observable<EtapeValidation[]> {
        return this.authService.getCurrentUser().pipe(
            switchMap(user => {
                if (!user?.id) {
                    return throwError(() => new Error('Utilisateur non authentifié'));
                }
                const data: ValidationRequest = { demandeId };
                const request: Request<ValidationRequest> = {
                    user: user.id.toString(),
                    isSimpleLoading: false,
                    data
                };
                return this.http.post<Response<EtapeValidation>>(`${this.apiUrl}/getHistory`, request).pipe(
                    map(response => {
                        if (response.hasError) {
                            throw new Error(response.status?.message || 'Erreur inconnue');
                        }
                        return (response.items || []).map(ev => this.convertDates(ev));
                    }),
                    catchError(this.handleError)
                );
            })
        );
    }

    private handleError(error: HttpErrorResponse): Observable<never> {
        let errorMessage = 'Une erreur est survenue';
        if (error.error instanceof ErrorEvent) {
            errorMessage = `Erreur: ${error.error.message}`;
        } else {
            errorMessage = error.error?.status?.message || `Code: ${error.status}, Message: ${error.message}`;
        }
        return throwError(() => new Error(errorMessage));
    }
}
