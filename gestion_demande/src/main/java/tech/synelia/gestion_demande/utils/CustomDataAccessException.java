
/*
 * Created on 2025-08-18 ( Time 17:21:10 )
 * Generator tool : Telosys Tools Generator ( version 3.3.0 )
 * Copyright 2018 Geo. All Rights Reserved.
 */

package tech.synelia.gestion_demande.utils;

import org.springframework.dao.DataAccessException;

import lombok.Getter;


@Getter
public class CustomDataAccessException extends DataAccessException {
    private static final long serialVersionUID = 1L;
	private final String errorCode;
    private final String additionalInfo;

    public CustomDataAccessException(String msg, String errorCode, String additionalInfo, Throwable cause) {
        super(msg, cause);
        this.errorCode = errorCode;
        this.additionalInfo = additionalInfo;
    }

}