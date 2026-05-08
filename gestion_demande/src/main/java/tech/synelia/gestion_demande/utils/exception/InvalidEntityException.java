package tech.synelia.gestion_demande.utils.exception;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import tech.synelia.gestion_demande.utils.Status;

/**
 * APIExceptionHandler
 *
 * @author Sayd & Souleymane
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvalidEntityException extends RuntimeException{
    private Status status;

}