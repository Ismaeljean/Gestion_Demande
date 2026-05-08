// src/app/models/type-document.model.ts
// Modèles TypeScript pour les types de documents, y compris les interfaces et énumérations associées.
// Cette partie du code est responsable de la gestion des données et des opérations liées aux types de documents.

// TypeDocument
// Cette interface est utilisée pour définir le type de document.
export interface TypeDocument {
    id: number;
    libelle: string;
    description: string;
    categorie: string;
    service: string;
    modelePdf?: string;
    piecesRequises: PieceRequise[];
    etapesWorkflow: EtapeWorkflow[];
    champsFormulaire: ChampFormulaire[]; // Ajouté pour correspondre au composant
    createdBy?: number;
    createdAt?: string;
    updatedBy?: number;
    updatedAt?: string;
    deletedBy?: number;
    isDeleted?: boolean;
}

// PieceRequise
// Cette interface est utilisée pour définir la pièce requise.
export interface PieceRequise {
    id: number;
    nom: string;
    description: string;
    obligatoire: string; // String pour correspondre au JSON
    formatAutorise?: string;
    tailleMaxMo?: number;
    typeDocumentId: number;
    createdBy?: number;
    createdAt?: string;
    updatedBy?: number;
    updatedAt?: string;
    deletedBy?: number;
    isDeleted?: boolean;
}

// TypeChamp
// Cette énumération est utilisée pour définir les types de champs.
export enum TypeChamp {
    TEXTE = 'TEXTE',
    DATE = 'DATE',
    LISTE = 'LISTE',
    NOMBRE = 'NOMBRE',
    FICHIER = 'FICHIER'
}

// ChampFormulaire
// Cette interface est utilisée pour définir le champ formulaire.
export interface ChampFormulaire {
    id: number;
    nom: string;
    typeChamp: TypeChamp;
    obligatoire: boolean; // Boolean, conforme aux données mockées
    valeurDefaut?: string;
    formatValidation?: string;
    min?: number;
    max?: number;
    options?: string[];
}

// EtapeWorkflow
// Cette interface est utilisée pour définir l'étape de workflow.
export interface EtapeWorkflow {
    id: number;
    niveau: number;
    nom: string;
    delaiMaxJours: number;
    critere?: string;
    roleValidateur: string;
    typeDocumentId: number;
    createdBy?: number;
    createdAt?: string;
    updatedBy?: number;
    updatedAt?: string;
    deletedBy?: number;
    isDeleted?: boolean;
}