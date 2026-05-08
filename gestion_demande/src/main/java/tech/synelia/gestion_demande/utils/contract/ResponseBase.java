
/*
 * Created on 2025-08-18 ( Time 17:21:12 )
 * Generator tool : Telosys Tools Generator ( version 3.3.0 )
 * Copyright 2018 Geo. All Rights Reserved.
 */

package tech.synelia.gestion_demande.utils.contract;

import lombok.*;
import tech.synelia.gestion_demande.utils.Status;

/**
 * Response Base
 * 
 * @author Geo
 *
 */
@Data
@ToString
@NoArgsConstructor
public class ResponseBase {

	protected  Status	 status = new Status();
	protected  boolean	 hasError;
	protected  String	 sessionUser;
	protected  Long		 count;
	protected  int       httpCode;
}
