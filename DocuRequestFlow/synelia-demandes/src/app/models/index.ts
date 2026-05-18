// src/app/models/index.ts
// Cette classe est utilisée pour définir les modèles de données pour l'application.

import { UserRole, User as UserModel } from './user.model';
export { UserRole } from './user.model';

// TypeChamp
// Cette énumération est utilisée pour définir les types de champs.
export enum TypeChamp {
    TEXTE = 'texte',
    NOMBRE = 'nombre',
    DATE = 'date',
    SELECT = 'select',
    FICHIER = 'fichier',
    EMAIL = 'email',
    TELEPHONE = 'telephone',
    CHECKBOX = 'checkbox'
}

// StatutDemande
// Cette énumération est utilisée pour définir les statuts de demande.
export enum StatutDemande {
    BROUILLON = 'BROUILLON',
    SOUMISE = 'SOUMISE',
    EN_VALIDATION = 'EN_VALIDATION',
    VALIDE = 'VALIDE',
    A_CORRIGER = 'A_CORRIGER',
    REJETEE = 'REJETEE',
    A_IMPRIMER = 'A_IMPRIMER'
}


// TypeAction
// Cette énumération est utilisée pour définir les types d'actions.
export enum TypeAction {
    CREATION = 'CREATION',
    MISE_A_JOUR = 'MISE_A_JOUR',
    SOUMISSION = 'SOUMISSION',
    BROUILLON = 'BROUILLON',
    SUPPRESSION = 'SUPPRESSION',
    VALIDATION = 'VALIDATION',
    REJET = 'REJET',
    CORRECTION = 'CORRECTION'
}

// TypeDocument
// Cette interface est utilisée pour définir le type de document.
export interface TypeDocument {
    id: number;
    libelle: string;
    description: string;
    categorie: string;
    service: string;
    modelePdf?: string;
    createdBy?: number;
    createdAt?: string;
    updatedBy?: number;
    updatedAt?: string;
    deletedBy?: number;
    isDeleted?: boolean;
    piecesRequises?: PieceRequise[];
    etapesWorkflow?: EtapeWorkflow[];
    champsFormulaire?: ChampFormulaire[];
}

// PieceRequise
// Cette interface est utilisée pour définir la pièce requise.
export interface PieceRequise {
    id: number;
    nom: string;
    description?: string;
    obligatoire: string;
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

// EtapeWorkflow
// Cette interface est utilisée pour définir l'étape de workflow.
export interface EtapeWorkflow {
    id: number;
    nom: string;
    niveau: number;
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

// ChampFormulaire
// Cette interface est utilisée pour définir le champ formulaire.
export interface ChampFormulaire {
    id: number;
    nom: string;
    typeChamp: TypeChamp;
    obligatoire: boolean;
    valeurDefaut?: string;
    formatValidation?: string;
    min?: number;
    max?: number;
    options?: string[];
    contraintes?: string; // Propriété contenant les options pour les champs select
    typeDocumentId: number;
    createdBy?: number;
    createdAt?: string;
    updatedBy?: number;
    updatedAt?: string;
    deletedBy?: number;
    isDeleted?: boolean;
}

// User
// Cette interface est utilisée pour définir l'utilisateur.
export interface User extends UserModel { }

// ValeurChamp
// Cette interface est utilisée pour définir la valeur du champ.
export interface ValeurChamp {
    id?: number;
    champFormulaireId: number;
    champFormulaireNom?: string;
    valeur: string;
    createdBy?: number;
    createdAt?: string;
    updatedBy?: number;
    updatedAt?: string;
    isDeleted?: boolean;
}

// PieceJointe
// Cette interface est utilisée pour définir la pièce jointe.
export interface PieceJointe {
    id?: number;
    nomFichier: string;
    cheminFichier?: string;
    pieceRequiseId: number;
    tailleOctets?: number;
    dateUpload?: string;
    createdBy?: number;
    createdAt?: string;
    updatedBy?: number;
    updatedAt?: string;
    isDeleted?: boolean;
    file?: File;
}

// PieceJointePieceRequise
// Cette interface est utilisée pour définir la pièce jointe requise.
export interface PieceJointePieceRequise {
    id?: number;
    pieceJointeId: number;
    pieceRequiseId: number;
    statutValidation: string;
    createdBy?: number;
    createdAt?: string;
    updatedBy?: number;
    updatedAt?: string;
    isDeleted?: boolean;
}

// DemandeNotification
// Cette interface est utilisée pour définir la notification de demande.
export interface DemandeNotification {
    id?: number;
    userId: number;
    demandeId: number;
    canal: string;
    type: string;
    message: string;
    statutEnvoi: string;
    createdBy?: number;
    createdAt?: string;
    updatedBy?: number;
    updatedAt?: string;
    isDeleted?: boolean;
}

// HistoriqueAction
// Cette interface est utilisée pour définir l'historique de l'action.
export interface HistoriqueAction {
    id?: number;
    dateAction: string;
    action: TypeAction;
    commentaire?: string;
    userId: number;
    createdBy?: number;
    createdAt?: string;
    updatedBy?: number;
    updatedAt?: string;
    isDeleted?: boolean;
}

// EtapeValidation
// Cette interface est utilisée pour définir l'étape de validation.
export interface EtapeValidation {
    id?: number;
    niveau: number;
    etapeWorkflowId: number;
    statut: string;
    dateDebut: string;
    dateFin?: string;
    commentaire?: string;
    demandeId?: number;
    userId: number;
    createdBy?: number;
    createdAt?: string;
    updatedBy?: number;
    updatedAt?: string;
    isDeleted?: boolean;
    userNom?: string;
    userPrenom?: string;
    etapeWorkflowNom?: string;
    demandeNumeroReference?: string;
    demandeurNom?: string;
    demandeurPrenom?: string;
}

// Demande
// Cette interface est utilisée pour définir la demande.
export interface Demande {
    id?: number;
    numeroReference?: string;
    dateBrouillon?: string;
    dateEnCours?: string;
    dateSoumission?: string;
    dateApprouve?: string;
    dateRejet?: string;
    statut: StatutDemande;
    commentaireDemandeur?: string;
    userId: number;
    typeDocumentId: number;
    typeDocumentLibelle?: string;
    userNom?: string;
    userPrenom?: string;
    valeursChamps?: ValeurChamp[];
    piecesJointes?: PieceJointe[];
    pieceJointePieceRequises?: PieceJointePieceRequise[];
    etapeValidations?: EtapeValidation[];
    notifications?: DemandeNotification[];
    historiqueAction?: HistoriqueAction[];
    createdBy?: number;
    createdAt?: string;
    updatedBy?: number;
    updatedAt?: string;
    isDeleted?: boolean;
}

// DemandeDto
// Cette interface est utilisée pour définir la demande DTO.
export interface DemandeDto {
    id?: number;
    numeroReference?: string;
    userId: number;
    typeDocumentId: number;
    typeDocumentLibelle?: string;
    userNom?: string;
    userPrenom?: string;
    statut?: StatutDemande;
    commentaireDemandeur?: string;
    valeursChamps?: ValeurChamp[];
    piecesJointes?: PieceJointe[];
    pieceJointePieceRequises?: PieceJointePieceRequise[];
    etapeValidations?: EtapeValidation[];
    notifications?: DemandeNotification[];
}

// Status
// Cette interface est utilisée pour définir le statut.
export interface Status {
    code: string;
    message: string;
}

// Response
// Cette interface est utilisée pour définir la réponse.
export interface Response<T> {
    status: Status;
    hasError: boolean;
    count?: number;
    httpCode: number;
    items?: T[];
}

// Request
// Cette interface est utilisée pour définir la requête.
export interface Request<T> {
    user: string;
    isSimpleLoading: boolean;
    data?: T;
    datas?: T[];
}