// src/app/components/document-selection/document-selection.component.ts
// Composant Angular pour afficher la sélection de documents.
// Utilise des services pour récupérer les données et afficher des statistiques.
// Permet également d'accéder rapidement à la création de nouvelles demandes.
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { FormControl, ReactiveFormsModule } from '@angular/forms';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatChipsModule } from '@angular/material/chips';
import { Observable, combineLatest, startWith, map, shareReplay, tap } from 'rxjs'; // Import tap
import { TypeDocument, PieceRequise } from '../../models';
import { TypeDocumentService } from '../../services';

@Component({
    selector: 'app-document-selection',
    standalone: true,
    imports: [
        CommonModule,
        RouterModule,
        ReactiveFormsModule,
        MatCardModule,
        MatButtonModule,
        MatIconModule,
        MatFormFieldModule,
        MatInputModule,
        MatSelectModule,
        MatChipsModule
    ],
    template: `
    <div class="container">
        <div class="header">
            <h1>Nouvelle demande</h1>
            <p>Sélectionnez le type de document que vous souhaitez demander</p>
        </div>

        <div class="filters">
            <mat-card>
                <mat-card-content>
                    <div class="filter-row">
                        <mat-form-field class="search-field">
                            <mat-label>Rechercher un type de document</mat-label>
                            <mat-icon matPrefix>search</mat-icon>
                            <input matInput [formControl]="searchControl" placeholder="Nom du document...">
                        </mat-form-field>
                        
                        <mat-form-field>
                            <mat-label>Catégorie</mat-label>
                            <mat-select [formControl]="categorieControl">
                                <mat-option value="">Toutes les catégories</mat-option>
                                <mat-option *ngFor="let categorie of categories" [value]="categorie">
                                    {{categorie}}
                                </mat-option>
                            </mat-select>
                        </mat-form-field>
                        
                        <mat-form-field>
                            <mat-label>Service</mat-label>
                            <mat-select [formControl]="serviceControl">
                                <mat-option value="">Tous les services</mat-option>
                                <mat-option *ngFor="let service of services" [value]="service">
                                    {{service}}
                                </mat-option>
                            </mat-select>
                        </mat-form-field>
                    </div>
                </mat-card-content>
            </mat-card>
        </div>

        <div class="documents-grid">
            <mat-card 
                *ngFor="let typeDoc of filteredTypesDocuments$ | async" 
                class="document-card"
                [routerLink]="['/create-request', typeDoc.id]">
                <mat-card-header>
                    <div mat-card-avatar class="document-icon">
                        <mat-icon>description</mat-icon>
                    </div>
                    <mat-card-title>{{typeDoc.libelle}}</mat-card-title>
                    <mat-card-subtitle>{{typeDoc.service}} • {{typeDoc.categorie}}</mat-card-subtitle>
                </mat-card-header>
                
                <mat-card-content>
                    <p class="document-description">{{typeDoc.description}}</p>
                    
                    <div class="document-info">
                        <div class="workflow-info">
                            <mat-icon>timeline</mat-icon>
                            <span>{{typeDoc.etapesWorkflow?.length || 0}} étape(s) de validation</span>
                        </div>
                        
                        <div class="pieces-info" *ngIf="typeDoc.piecesRequises && typeDoc.piecesRequises.length > 0">
                            <mat-icon>attach_file</mat-icon>
                            <span>{{getPiecesRequiredCount(typeDoc.piecesRequises || [])}} pièce(s) requise(s)</span>
                        </div>
                    </div>
                    
                    <div class="pieces-details" *ngIf="typeDoc.piecesRequises && typeDoc.piecesRequises.length > 0">
                        <h4>Pièces à fournir :</h4>
                        <div class="pieces-list">
                            <mat-chip 
                                *ngFor="let piece of typeDoc.piecesRequises" 
                                [class]="piece.obligatoire === 'true' ? 'piece-obligatoire' : 'piece-facultative'">
                                {{piece.nom}}
                                <mat-icon *ngIf="piece.obligatoire === 'true'">star</mat-icon>
                            </mat-chip>
                        </div>
                    </div>
                </mat-card-content>
                
                <mat-card-actions>
                    <button mat-raised-button color="primary">
                        <mat-icon>add</mat-icon>
                        Créer cette demande
                    </button>
                </mat-card-actions>
            </mat-card>
        </div>

        <div class="empty-state" *ngIf="(filteredTypesDocuments$ | async)?.length === 0">
            <mat-icon class="empty-icon">search_off</mat-icon>
            <div class="empty-title">Aucun document trouvé</div>
            <div class="empty-description">
                Aucun type de document ne correspond à vos critères de recherche.
                Essayez de modifier vos filtres.
            </div>
            <button mat-button (click)="clearFilters()">
                Effacer les filtres
            </button>
        </div>
    </div>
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

    .filters {
        margin-bottom: 30px;
    }

    .filter-row {
        display: flex;
        gap: 20px;
        align-items: flex-start;
    }

    .search-field {
        flex: 2;
    }

    .filter-row mat-form-field {
        flex: 1;
    }

    .documents-grid {
        display: grid;
        grid-template-columns: repeat(auto-fill, minmax(400px, 1fr));
        gap: 24px;
        margin-bottom: 30px;
    }

    .document-card {
        cursor: pointer;
        transition: all 0.2s ease;
        height: fit-content;
    }

    .document-card:hover {
        transform: translateY(-2px);
        box-shadow: 0 4px 12px rgba(0,0,0,0.15);
    }

    .document-icon {
        background-color: #2196f3;
        color: white;
        display: flex;
        align-items: center;
        justify-content: center;
    }

    .document-description {
        color: #666;
        margin-bottom: 16px;
        line-height: 1.5;
    }

    .document-info {
        display: flex;
        flex-direction: column;
        gap: 8px;
        margin-bottom: 16px;
    }

    .workflow-info,
    .pieces-info {
        display: flex;
        align-items: center;
        gap: 8px;
        color: #666;
        font-size: 0.9rem;
    }

    .pieces-details {
        margin-top: 16px;
    }

    .pieces-details h4 {
        margin: 0 0 8px 0;
        font-size: 0.9rem;
        color: #666;
    }

    .pieces-list {
        display: flex;
        flex-wrap: wrap;
        gap: 8px;
    }

    .piece-obligatoire {
        background-color: #ffebee;
        color: #d32f2f;
    }

    .piece-facultative {
        background-color: #e8f5e8;
        color: #388e3c;
    }

    .empty-state {
        text-align: center;
        padding: 60px 20px;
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

// DocumentSelectionComponent
// Cette classe est utilisée pour afficher la sélection de documents.
export class DocumentSelectionComponent implements OnInit {
    searchControl = new FormControl('');
    categorieControl = new FormControl('');
    serviceControl = new FormControl('');

    // typesDocuments$
    // Cette observable est utilisée pour récupérer les types de documents.
    typesDocuments$: Observable<TypeDocument[]>;
    filteredTypesDocuments$!: Observable<TypeDocument[]>;

    // categories
    // Cette tableau est utilisée pour stocker les catégories.
    categories: string[] = [];
    services: string[] = [];

    // constructor
    // Cette méthode est utilisée pour initialiser le composant.
    constructor(private typeDocumentService: TypeDocumentService) {
        this.typesDocuments$ = this.typeDocumentService.getTypesDocuments().pipe(
            tap(types => console.log('Types documents from service:', types)),
            shareReplay(1)
        );
    }

    // ngOnInit
    // Cette méthode est utilisée pour initialiser le composant.
    ngOnInit(): void {
        // Initialize filters to empty
        this.searchControl.setValue('');
        this.categorieControl.setValue('');
        this.serviceControl.setValue('');

        // Load categories and services
        this.typesDocuments$.subscribe(types => {
            console.log('Types documents in subscription:', types);
            this.categories = [...new Set(types.map(t => t.categorie).filter(c => c))];
            this.services = [...new Set(types.map(t => t.service).filter(s => s))];
            console.log('Categories:', this.categories);
            console.log('Services:', this.services);
        });

        // Setup filtering
        this.filteredTypesDocuments$ = combineLatest([
            this.typesDocuments$,
            this.searchControl.valueChanges.pipe(startWith('')),
            this.categorieControl.valueChanges.pipe(startWith('')),
            this.serviceControl.valueChanges.pipe(startWith(''))
        ]).pipe(
            map(([types, search, categorie, service]) => {
                console.log('Filters:', { search, categorie, service });
                console.log('Before filtering:', types);
                const filtered = types.filter(type => {
                    const matchesSearch = !search ||
                        (type.libelle ?? '').toLowerCase().includes(search.toLowerCase()) ||
                        (type.description ?? '').toLowerCase().includes(search.toLowerCase());
                    const matchesCategorie = !categorie || type.categorie === categorie;
                    const matchesService = !service || type.service === service;
                    return matchesSearch && matchesCategorie && matchesService;
                });
                console.log('After filtering:', filtered);
                return filtered;
            }),
            tap(filtered => console.log('Filtered types emitted:', filtered))
        );
    }

    // getPiecesRequiredCount
    // Cette méthode est utilisée pour obtenir le nombre de pièces requises.
    getPiecesRequiredCount(pieces: PieceRequise[]): number {
        if (!pieces) return 0;
        return pieces.filter(p => {
            const obligatoire = String(p.obligatoire).toLowerCase();
            return obligatoire === 'true' || obligatoire === '1' || obligatoire === 'yes';
        }).length;
    }

    // clearFilters
    // Cette méthode est utilisée pour effacer les filtres.
    clearFilters(): void {
        this.searchControl.setValue('');
        this.categorieControl.setValue('');
        this.serviceControl.setValue('');
    }
}