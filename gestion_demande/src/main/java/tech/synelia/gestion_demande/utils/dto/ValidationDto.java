
package tech.synelia.gestion_demande.utils.dto;

import lombok.Data;

@Data
public class ValidationDto {
    private Integer etapeValidationId;
    private Integer demandeId;
    private String action;
    private String commentaire;
    private Integer userId;
    private String role;
}
