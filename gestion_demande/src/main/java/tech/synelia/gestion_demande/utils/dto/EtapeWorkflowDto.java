
/*
 * Java dto for entity table etape_workflow 
 * Created on 2025-08-18 ( Time 17:20:43 )
 * Generator tool : Telosys Tools Generator ( version 3.3.0 )
 * Copyright 2018 Geo. All Rights Reserved.
 */

package tech.synelia.gestion_demande.utils.dto;

import java.util.Date;
import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.*;

import tech.synelia.gestion_demande.utils.contract.*;
import tech.synelia.gestion_demande.utils.dto.customize._EtapeWorkflowDto;

/**
 * DTO for table "etape_workflow"
 *
 * @author Geo
 */
@Data
@ToString
@JsonInclude(Include.NON_NULL)
@JsonPropertyOrder(alphabetic = true)
public class EtapeWorkflowDto extends _EtapeWorkflowDto implements Cloneable{

    private Integer    id                   ; // Primary Key

    private Integer    niveau               ;
    private String     nom                  ;
    private Integer    delaiMaxJours        ;
    private String     critere              ;
    private String     roleValidateur       ;
    private Integer    typeDocumentId       ;
    private Integer    createdBy            ;
    private Integer    updatedBy            ;
    private Integer    deletedBy            ;
	private String     updatedAt            ;
	private String     createdAt            ;
    private Boolean    isDeleted            ;

    //----------------------------------------------------------------------
    // ENTITY LINKS FIELD ( RELATIONSHIP )
    //----------------------------------------------------------------------
	private String typeDocumentLibelle;

	// Search param
	private SearchParam<Integer>  idParam               ;                     
	private SearchParam<Integer>  niveauParam           ;                     
	private SearchParam<String>   nomParam              ;                     
	private SearchParam<Integer>  delaiMaxJoursParam    ;                     
	private SearchParam<String>   critereParam          ;                     
	private SearchParam<String>   roleValidateurParam   ;                     
	private SearchParam<Integer>  typeDocumentIdParam   ;                     
	private SearchParam<Integer>  createdByParam        ;                     
	private SearchParam<Integer>  updatedByParam        ;                     
	private SearchParam<Integer>  deletedByParam        ;                     
	private SearchParam<String>   updatedAtParam        ;                     
	private SearchParam<String>   createdAtParam        ;                     
	private SearchParam<Boolean>  isDeletedParam        ;                     
	private SearchParam<String>   typeDocumentLibelleParam;                     
    /**
     * Default constructor
     */
    public EtapeWorkflowDto()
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
