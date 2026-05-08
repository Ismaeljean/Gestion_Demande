/*
 * Created on 2025-08-18 ( Time 17:21:12 )
 * Generator tool : Telosys Tools Generator ( version 3.3.0 )
 * Copyright 2023 O-sey. All Rights Reserved.
 */

package tech.synelia.gestion_demande.utils.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Date;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * APIExceptionHandler
 *
 * @author Sayd & Souleymane
 */

@RestControllerAdvice
public class APIExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(APIExceptionHandler.class);
    
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleException(EntityNotFoundException exception, WebRequest webRequest) {
        log.error("Entity not found: {}", exception.getMessage());
        final HttpStatus notFound = HttpStatus.NOT_FOUND;
        final ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .status(exception.getStatus())
                .hasError(true)
                .httpCode(notFound.value())
                .timestamp(new Date())
                .build();
        return new ResponseEntity<>(apiErrorResponse, notFound);
    }

    @ExceptionHandler(InvalidEntityException.class)
    public ResponseEntity<ApiErrorResponse> handleException(InvalidEntityException exception, WebRequest webRequest) {
        log.error("Invalid entity: {}", exception.getMessage());
        final HttpStatus badRequest= HttpStatus.BAD_REQUEST;
        final ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .status(exception.getStatus())
                .hasError(true)
                .httpCode(badRequest.value())
                .timestamp(new Date())
                .build();
        return new ResponseEntity<>(apiErrorResponse, badRequest);
    }

    @ExceptionHandler(InternalErrorException.class)
    public ResponseEntity<ApiErrorResponse> handleException(InternalErrorException exception, WebRequest webRequest) {
        log.error("Internal error: {}", exception.getMessage(), exception);
        final HttpStatus internalServerError= HttpStatus.INTERNAL_SERVER_ERROR;
        final ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .status(exception.getStatus())
                .hasError(true)
                .httpCode(internalServerError.value())
                .timestamp(new Date())
                .build();
        return new ResponseEntity<>(apiErrorResponse, internalServerError);
    }
}
