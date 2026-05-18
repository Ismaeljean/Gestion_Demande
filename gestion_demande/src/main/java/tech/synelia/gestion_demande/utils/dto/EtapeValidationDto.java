
/*
 * Java dto for entity table etape_validation 
 * Created on 2025-08-18 ( Time 17:20:42 )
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
import tech.synelia.gestion_demande.utils.dto.customize._EtapeValidationDto;

/**
 * DTO for table "etape_validation"
 *
 * @author Geo
 */
@Data
@ToString
@JsonInclude(Include.NON_NULL)
@JsonPropertyOrder(alphabetic = true)
public class EtapeValidationDto extends _EtapeValidationDto implements Cloneable{

    private Integer    id                   ; // Primary Key

    private Integer    niveau               ;
    private String     statut               ;
	private String     dateDebut            ;
	private String     dateFin              ;
    private String     commentaire          ;
    private Integer    demandeId            ;
    private Integer    etapeWorkflowId      ;
    private Integer    userId               ;
    private Integer    createdBy            ;
    private Integer    updatedBy            ;
    private Integer    deletedBy            ;
	private String     updatedAt            ;
	private String     createdAt            ;
    private Boolean    isDeleted            ;

    //----------------------------------------------------------------------
    // ENTITY LINKS FIELD ( RELATIONSHIP )
    //----------------------------------------------------------------------
	private String userNom;
	private String userPrenom;
	private String etapeWorkflowNom;
	private String demandeNumeroReference;
	private String demandeurNom;
	private String demandeurPrenom;

	// Search param
	private SearchParam<Integer>  idParam               ;                     
	private SearchParam<Integer>  niveauParam           ;                     
	private SearchParam<String>   statutParam           ;                     
	private SearchParam<String>   dateDebutParam        ;                     
	private SearchParam<String>   dateFinParam          ;                     
	private SearchParam<String>   commentaireParam      ;                     
	private SearchParam<Integer>  demandeIdParam        ;                     
	private SearchParam<Integer>  etapeWorkflowIdParam  ;                     
	private SearchParam<Integer>  userIdParam           ;                     
	private SearchParam<Integer>  createdByParam        ;                     
	private SearchParam<Integer>  updatedByParam        ;                     
	private SearchParam<Integer>  deletedByParam        ;                     
	private SearchParam<String>   updatedAtParam        ;                     
	private SearchParam<String>   createdAtParam        ;                     
	private SearchParam<Boolean>  isDeletedParam        ;                     
	private SearchParam<String>   userNomParam          ;                     
	private SearchParam<String>   userPrenomParam       ;                     
	private SearchParam<String>   etapeWorkflowNomParam ;                     
    /**
     * Default constructor
     */
    public EtapeValidationDto()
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
