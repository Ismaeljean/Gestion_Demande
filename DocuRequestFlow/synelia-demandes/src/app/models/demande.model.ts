// src/app/models/demande.model.ts
// Modèles TypeScript pour les demandes, y compris les interfaces et énumérations associées.
// Cette partie du code est responsable de la gestion des données et des opérations liées aux demandes.

// Response
// Cette interface est utilisée pour définir la réponse.
export interface Response<T> {
    items: T[];
    hasError: boolean;
    status: {
        code: string;
        message: string;
    };
    count?: number;
    httpCode?: number;
}

// Request
// Cette interface est utilisée pour définir la requête.
export interface Request<T> {
    datas: T[];
    user?: string;
    isSimpleLoading?: boolean;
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
    createdBy?: number;
    createdAt?: string;
    updatedBy?: number;
    updatedAt?: string;
    isDeleted?: boolean;
    historiqueAction?: HistoriqueAction[];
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
