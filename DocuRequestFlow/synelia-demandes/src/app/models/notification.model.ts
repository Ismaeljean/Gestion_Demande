export enum CanalNotification {
  EMAIL = 'EMAIL',
  IN_APP = 'IN_APP'
}

export enum TypeNotification {
  SOUMISSION = 'SOUMISSION',
  ASSIGNATION = 'ASSIGNATION',
  DECISION = 'DECISION',
  DEMANDE_CORRECTION = 'DEMANDE_CORRECTION',
  VALIDATION_FINALE = 'VALIDATION_FINALE',
  RELANCE = 'RELANCE'
}

export enum StatutEnvoi {
  SUCCES = 'SUCCES',
  ECHEC = 'ECHEC'
}

export interface Notification {
  id: number;
  canal: CanalNotification;
  type: TypeNotification;
  message: string;
  dateEnvoi: Date;
  statutEnvoi: StatutEnvoi;
  demandeId: number;
  utilisateurId: number;
}