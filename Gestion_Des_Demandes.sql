-- 1. Table Utilisateur
CREATE TABLE user (
    `id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY, -- identifiant unique de l'utilisateur
    `first_name` VARCHAR(100) NOT NULL, -- nom de l'utilisateur
    `last_name` VARCHAR(100) NOT NULL, -- prénom de l'utilisateur
    `email` VARCHAR(150) UNIQUE NOT NULLb, -- email unique de l'utilisateur
    `password` VARCHAR(255) NOT NULL, -- mot de passe haché
    `telephone` VARCHAR(255) NOT NULL, -- téléphone de l'utilisateur
    `service` VARCHAR(100), -- service auquel l'utilisateur est rattaché
    `role` VARCHAR(30) NOT NULL, -- rôle de l'utilisateur (demandeur, validateur, administrateur)
    `actif` BOOLEAN DEFAULT TRUE, -- indique si l'utilisateur est actif ou non

    `created_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a créé
    `updated_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a mis à jour
    `deleted_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a supprimé
    `updated_at` DATETIME DEFAULT NULL, -- date de la dernière mise à jour
    `created_at` DATETIME DEFAULT NULL, -- date de création
    `is_deleted` BOOLEAN DEFAULT FALSE -- pour gérer la suppression logique
);

-- 2. Table Type de document
CREATE TABLE type_document (
    `id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY, -- identifiant unique du type de document
    `libelle` VARCHAR(150) NOT NULL, -- libellé du type de document
    `description` TEXT, -- description du type de document
    `categorie` VARCHAR(100), -- catégorie du type de document (ex: administratif, technique)
    `service` VARCHAR(100), -- service auquel le type de document est rattaché
    `modele_pdf` VARCHAR(255), -- chemin vers le modèle PDF associé

    `created_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a créé
    `updated_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a mis à jour
    `deleted_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a supprimé
    `updated_at` DATETIME DEFAULT NULL, -- date de la dernière mise à jour
    `created_at` DATETIME DEFAULT NULL, -- date de création
    `is_deleted` BOOLEAN DEFAULT FALSE -- pour gérer la suppression logique
);

-- 3. Table Champs du formulaire
CREATE TABLE champ_formulaire (
    `id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY, -- identifiant unique du champ
    `nom` VARCHAR(100) NOT NULL, -- nom du champ
    `type_champ` VARCHAR(30) NOT NULL, -- type du champ (texte, date, liste, nombre, fichier, checkbox)
    `obligatoire` BOOLEAN DEFAULT FALSE, -- si le champ est obligatoire
    `format_validation` VARCHAR(100), -- format de validation (ex: regex, date format)
    `contraintes` TEXT, -- contraintes supplémentaires (JSON ou texte)
    `ordre_affichage` INT DEFAULT 0, -- ordre d'affichage du champ
    `valeur_defaut` VARCHAR(255), -- valeur par défaut du champ

    `type_document_id` INT NOT NULL, -- référence au type de document
    FOREIGN KEY (type_document_id) REFERENCES type_document(id) ON DELETE CASCADE, -- clé étrangère vers type_document

    `created_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a créé
    `updated_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a mis à jour
    `deleted_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a supprimé
    `updated_at` DATETIME DEFAULT NULL, -- date de la dernière mise à jour
    `created_at` DATETIME DEFAULT NULL, -- date de création
    `is_deleted` BOOLEAN DEFAULT FALSE -- pour gérer la suppression logique
);

-- 4. Table Pièces requises
CREATE TABLE piece_requise (
    `id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY, -- identifiant unique de la pièce requise
    `nom` VARCHAR(100) NOT NULL, -- nom de la pièce
    `description` TEXT, -- description de la pièce
    `obligatoire` BOOLEAN DEFAULT FALSE, -- si la pièce est obligatoire
    `format_autorise` VARCHAR(50), -- formats autorisés (ex: PDF, JPEG)
    `taille_max_mo` INT, -- taille maximale en Mo

    `type_document_id` INT NOT NULL, -- référence au type de document
    FOREIGN KEY (type_document_id) REFERENCES type_document(id) ON DELETE CASCADE, -- clé étrangère vers type_document

    `created_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a créé
    `updated_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a mis à jour
    `deleted_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a supprimé
    `updated_at` DATETIME DEFAULT NULL, -- date de la dernière mise à jour
    `created_at` DATETIME DEFAULT NULL, -- date de création
    `is_deleted` BOOLEAN DEFAULT FALSE -- pour gérer la suppression logique
);

-- 5. Table Étapes du workflow
CREATE TABLE etape_workflow (
    `id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY, -- identifiant unique de l'étape
    `niveau` INT NOT NULL, -- niveau de l'étape dans le workflow
    `nom` VARCHAR(100) NOT NULL, -- nom de l'étape
    `delai_max_jours` INT DEFAULT 5, -- délai maximum en jours pour valider cette étape
    `critere` TEXT, -- condition simple ou JSON
    `role_validateur` VARCHAR(30), -- rôle du validateur (ex: manager, directeur)

    `type_document_id` INT NOT NULL, -- référence au type de document
    FOREIGN KEY (type_document_id) REFERENCES type_document(id) ON DELETE CASCADE, -- clé étrangère vers type_document

    `created_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a créé
    `updated_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a mis à jour
    `deleted_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a supprimé
    `updated_at` DATETIME DEFAULT NULL, -- date de la dernière mise à jour
    `created_at` DATETIME DEFAULT NULL, -- date de création
    `is_deleted` BOOLEAN DEFAULT FALSE -- pour gérer la suppression logique
);

-- 6. Table Demandes
CREATE TABLE demande (
    `id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY, -- identifiant unique de la demande
    `statut` VARCHAR(30) NOT NULL DEFAULT 'brouillon', -- statut de la demande (brouillon, en_attente, approuvée, rejetée, a_corriger, validée)
    `numero_reference` VARCHAR(50) UNIQUE NOT NULL, -- numéro de référence unique de la demande
    `commentaire_demandeur` TEXT, -- commentaire ou description du demandeur

    `date_brouillon` DATETIME DEFAULT NULL, -- date de création du brouillon
    `date_en_cours` DATETIME DEFAULT NULL, -- date de passage en cours
    `date_soumission` DATETIME DEFAULT NULL, -- date de soumission
    `date_approuve` DATETIME DEFAULT NULL, -- date d'approbation
    `date_rejet` DATETIME DEFAULT NULL, -- date de rejet

    `user_id` INT NOT NULL, -- référence à l'utilisateur qui a créé
    `type_document_id` INT NOT NULL, -- référence au type de document
    FOREIGN KEY (user_id) REFERENCES user(id), -- clé étrangère vers user
    FOREIGN KEY (type_document_id) REFERENCES type_document(id), -- clé étrangère vers type_document

    `created_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a créé
    `updated_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a mis à jour
    `deleted_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a supprimé
    `updated_at` DATETIME DEFAULT NULL, -- date de la dernière mise à jour
    `created_at` DATETIME DEFAULT NULL, -- date de création
    `is_deleted` BOOLEAN DEFAULT FALSE -- pour gérer la suppression logique
);

-- 7. Table Valeurs des champs
CREATE TABLE valeur_champ (
    `id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY, -- identifiant unique de la valeur
    `valeur` TEXT, -- valeur saisie par l'utilisateur

    `demande_id` INT NOT NULL, -- référence à la demande
    `champ_formulaire_id` INT NOT NULL, -- référence au champ formulaire
    FOREIGN KEY (demande_id) REFERENCES demande(id) ON DELETE CASCADE, -- lien vers demande
    FOREIGN KEY (champ_formulaire_id) REFERENCES champ_formulaire(id), -- lien vers champ_formulaire
    UNIQUE KEY unique_valeur_par_demande_champ (demande_id, champ_formulaire_id), -- unique par demande et champ

    `created_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a créé
    `updated_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a mis à jour
    `deleted_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a supprimé
    `updated_at` DATETIME DEFAULT NULL, -- date de la dernière mise à jour
    `created_at` DATETIME DEFAULT NULL, -- date de création
    `is_deleted` BOOLEAN DEFAULT FALSE -- pour gérer la suppression logique
);

-- 8. Table Pièces jointes
CREATE TABLE piece_jointe (
    `id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY, -- identifiant unique de la pièce jointe
    `nom_fichier` VARCHAR(255) NOT NULL, -- nom du fichier
    `chemin_fichier` VARCHAR(255) NOT NULL, -- chemin réel du fichier
    `date_upload` DATETIME DEFAULT NULL, -- date d'upload

    `demande_id` INT NOT NULL, -- référence à la demande
    FOREIGN KEY (demande_id) REFERENCES demande(id) ON DELETE CASCADE, -- lien vers demande

    `created_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a créé
    `updated_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a mis à jour
    `deleted_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a supprimé
    `updated_at` DATETIME DEFAULT NULL, -- date de la dernière mise à jour
    `created_at` DATETIME DEFAULT NULL, -- date de création
    `is_deleted` BOOLEAN DEFAULT FALSE -- pour gérer la suppression logique
);

-- 9. Table Liaison Pièces jointes et Pièces requises
CREATE TABLE piece_jointe_piece_requise (
    `id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY, -- identifiant unique de la liaison
    `piece_jointe_id` INT NOT NULL, -- référence à la pièce jointe
    `piece_requise_id` INT NOT NULL, -- référence à la pièce requise
    `statut_validation` VARCHAR(30) DEFAULT 'en_attente', -- statut de validation (en_attente, valide, invalide)

    `demande_id` INT NOT NULL, -- référence à la demande
    FOREIGN KEY (piece_jointe_id) REFERENCES piece_jointe(id) ON DELETE CASCADE, -- lien vers piece_jointe
    FOREIGN KEY (piece_requise_id) REFERENCES piece_requise(id), -- lien vers piece_requise
    FOREIGN KEY (demande_id) REFERENCES demande(id) ON DELETE CASCADE, -- lien vers demande

    `created_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a créé
    `updated_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a mis à jour
    `deleted_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a supprimé
    `updated_at` DATETIME DEFAULT NULL, -- date de la dernière mise à jour
    `created_at` DATETIME DEFAULT NULL, -- date de création
    `is_deleted` BOOLEAN DEFAULT FALSE -- pour gérer la suppression logique
);

-- 10. Table Étapes de validation
CREATE TABLE etape_validation (
    `id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY, -- identifiant unique
    `niveau` INT NOT NULL, -- niveau de l'étape
    `statut` VARCHAR(30) NOT NULL DEFAULT 'en_attente', -- statut (en_attente, approuvee, rejetee, a_corriger, validé)
    `date_debut` DATETIME DEFAULT NULL, -- date début de l'étape
    `date_fin` DATETIME DEFAULT NULL, -- date fin de l'étape
    `commentaire` TEXT, -- commentaire du validateur

    `demande_id` INT NOT NULL, -- référence à la demande
    `etape_workflow_id` INT NOT NULL, -- référence à l'étape du workflow
    `user_id` INT NOT NULL, -- utilisateur qui valide
    FOREIGN KEY (demande_id) REFERENCES demande(id) ON DELETE CASCADE, -- lien vers demande
    FOREIGN KEY (etape_workflow_id) REFERENCES etape_workflow(id), -- lien vers etape_workflow
    FOREIGN KEY (user_id) REFERENCES user(id), -- lien vers user

    `created_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a créé
    `updated_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a mis à jour
    `deleted_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a supprimé
    `updated_at` DATETIME DEFAULT NULL, -- date de la dernière mise à jour
    `created_at` DATETIME DEFAULT NULL, -- date de création
    `is_deleted` BOOLEAN DEFAULT FALSE -- pour gérer la suppression logique
);

-- 11. Table Notifications
CREATE TABLE notification (
    `id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY, -- identifiant unique
    `canal` VARCHAR(20) NOT NULL, -- email, in_app, sms
    `type` VARCHAR(50) NOT NULL, -- soumission, assignation, decision, relance
    `message` TEXT, -- contenu de la notification
    `statut_envoi` VARCHAR(20) DEFAULT 'en_attente', -- statut envoi (en_attente, envoye, echoue)
    `date_envoi` DATETIME DEFAULT NULL, -- date d'envoi réel

    `demande_id` INT DEFAULT NULL, -- référence à la demande
    `user_id` INT NOT NULL, -- utilisateur destinataire
    FOREIGN KEY (demande_id) REFERENCES demande(id) ON DELETE CASCADE, -- lien vers demande
    FOREIGN KEY (user_id) REFERENCES user(id), -- lien vers user

    `created_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a créé
    `updated_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a mis à jour
    `deleted_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a supprimé
    `updated_at` DATETIME DEFAULT NULL, -- date de la dernière mise à jour
    `created_at` DATETIME DEFAULT NULL, -- date de création
    `is_deleted` BOOLEAN DEFAULT FALSE -- pour gérer la suppression logique
);

-- 12. Table Historique actions
CREATE TABLE historique_action (
    `id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY, -- identifiant unique
    `action` VARCHAR(100) NOT NULL, -- action effectuée (ex: soumission, validation, rejet) sur une demande
    `date_action` DATETIME DEFAULT NULL, -- date de l'action
    `commentaire` TEXT, -- commentaire associé à l'action

    `demande_id` INT NOT NULL, -- référence à la demande
    `user_id` INT DEFAULT NULL, -- utilisateur qui a effectué l'action
    FOREIGN KEY (demande_id) REFERENCES demande(id) ON DELETE CASCADE, -- lien vers demande
    FOREIGN KEY (user_id) REFERENCES user(id), -- lien vers user

    `created_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a créé
    `updated_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a mis à jour
    `deleted_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a supprimé
    `updated_at` DATETIME DEFAULT NULL, -- date de la dernière mise à jour
    `created_at` DATETIME DEFAULT NULL, -- date de création
    `is_deleted` BOOLEAN DEFAULT FALSE -- pour gérer la suppression logique
);

-- 13. Table Journal d'audit
CREATE TABLE journal_audit (
    `id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY, -- identifiant unique
    `entite` VARCHAR(100) NOT NULL, -- entité concernée (ex: user, demande, type_document)
    `entite_id` INT NOT NULL, -- identifiant de l'entité concernée
    `action` VARCHAR(100) NOT NULL, -- action effectuée (ex: creation, mise_a_jour, suppression)
    `date_action` DATETIME DEFAULT NULL, -- date de l'action
    `ancienne_valeur` TEXT, -- ancienne valeur avant modification
    `nouvelle_valeur` TEXT, -- nouvelle valeur après modification
    `commentaire` TEXT, -- commentaire additionnel
    `adresse_ip` VARCHAR(45), -- adresse IP de l'utilisateur qui a effectué l'action
    `user_agent` TEXT, -- user agent de l'utilisateur (navigateur, application, etc.)

    `demande_id` INT DEFAULT NULL, -- référence à la demande (optionnel)
    `user_id` INT DEFAULT NULL, -- utilisateur ayant effectué l'action
    FOREIGN KEY (demande_id) REFERENCES demande(id), -- lien vers demande
    FOREIGN KEY (user_id) REFERENCES user(id), -- lien vers user

    `created_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a créé
    `updated_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a mis à jour
    `deleted_by` INT DEFAULT NULL, -- identifiant de l'utilisateur qui a supprimé
    `updated_at` DATETIME DEFAULT NULL, -- date de la dernière mise à jour
    `created_at` DATETIME DEFAULT NULL, -- date de création
    `is_deleted` BOOLEAN DEFAULT FALSE -- pour gérer la suppression logique
);