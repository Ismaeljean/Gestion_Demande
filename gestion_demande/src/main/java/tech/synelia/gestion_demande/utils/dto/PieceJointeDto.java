
/*
 * Java dto for entity table piece_jointe 
 * Created on 2025-08-18 ( Time 17:20:45 )
 * Generator tool : Telosys Tools Generator ( version 3.3.0 )
 * Copyright 2018 Geo. All Rights Reserved.
 */

package tech.synelia.gestion_demande.utils.dto;

import java.util.Date;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.*;

import tech.synelia.gestion_demande.utils.contract.*;
import tech.synelia.gestion_demande.utils.dto.customize._PieceJointeDto;

/**
 * DTO for table "piece_jointe"
 *
 * @author Geo
 */
@Data
@ToString
@JsonInclude(Include.NON_NULL)
@JsonPropertyOrder(alphabetic = true)
public class PieceJointeDto extends _PieceJointeDto implements Cloneable{

    private Integer    id                   ; // Primary Key

    private String     nomFichier           ;
    private String     cheminFichier        ;
	private String     dateUpload           ;
    private Integer    demandeId            ;
    private Integer    pieceRequiseId       ;
    private Integer    createdBy            ;
    private Integer    updatedBy            ;
    private Integer    deletedBy            ;
	private String     updatedAt            ;
	private String     createdAt            ;
    private Boolean    isDeleted            ;

    //----------------------------------------------------------------------
    // ENTITY LINKS FIELD ( RELATIONSHIP )
    //----------------------------------------------------------------------

	// Search param
	private SearchParam<Integer>  idParam               ;                     
	private SearchParam<String>   nomFichierParam       ;                     
	private SearchParam<String>   cheminFichierParam    ;                     
	private SearchParam<String>   dateUploadParam       ;                     
	private SearchParam<Integer>  demandeIdParam        ;                     
	private SearchParam<Integer>  createdByParam        ;                     
	private SearchParam<Integer>  updatedByParam        ;                     
	private SearchParam<Integer>  deletedByParam        ;                     
	private SearchParam<String>   updatedAtParam        ;                     
	private SearchParam<String>   createdAtParam        ;                     
	private SearchParam<Boolean>  isDeletedParam        ;                     
    /**
     * Default constructor
     */
    public PieceJointeDto()
    {
        super();
    }
    
	//----------------------------------------------------------------------
    // clone METHOD
    //----------------------------------------------------------------------
	@Override
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
}
