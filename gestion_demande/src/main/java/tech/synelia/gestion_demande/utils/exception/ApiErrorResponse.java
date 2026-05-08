/*
 * Created on 2025-08-18 ( Time 17:21:12 )
 * Generator tool : Telosys Tools Generator ( version 3.3.0 )
 * Copyright 2023 O-sey. All Rights Reserved.
 */

package tech.synelia.gestion_demande.utils.exception;

import lombok.Builder;
import lombok.Data;
import java.util.Date;

import tech.synelia.gestion_demande.utils.Status;


@Builder
@Data
public class ApiErrorResponse {
    private   Status            status;
    private   Integer           httpCode;
    protected boolean           hasError;
    protected Date              timestamp;
}