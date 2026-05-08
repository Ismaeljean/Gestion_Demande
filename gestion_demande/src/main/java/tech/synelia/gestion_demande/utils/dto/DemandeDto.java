
/*
 * Java dto for entity table demande 
 * Created on 2025-08-18 ( Time 17:20:42 )
 * Generator tool : Telosys Tools Generator ( version 3.3.0 )
 * Copyright 2018 Geo. All Rights Reserved.
 */

package tech.synelia.gestion_demande.utils.dto;

import java.util.Date;
import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.*;

import tech.synelia.gestion_demande.utils.contract.*;
import tech.synelia.gestion_demande.utils.dto.customize._DemandeDto;

/**
 * DTO for table "demande"
 *
 * @author Geo
 */
@Data
@ToString
@JsonInclude(Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonPropertyOrder(alphabetic = true)
public class DemandeDto extends _DemandeDto implements Cloneable{

    private Integer    id                   ; // Primary Key

    private String     statut               ;
    private String     numeroReference      ;
    private String     commentaireDemandeur ;
	private String     dateBrouillon        ;
	private String     dateEnCours          ;
	private String     dateSoumission       ;
	private String     dateApprouve         ;
	private String     dateRejet            ;
    private Integer    userId               ;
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
	private String userNom;
	private String userPrenom;

    //----------------------------------------------------------------------
    // ADDITIONAL FIELDS FOR FORM SUBMISSION
    //----------------------------------------------------------------------
	private List<ValeurChampDto> valeursChamps;
	private List<PieceJointeDto> piecesJointes;

	// Search param
	private SearchParam<Integer>  idParam               ;                     
	private SearchParam<String>   statutParam           ;                     
	private SearchParam<String>   numeroReferenceParam  ;                     
	private SearchParam<String>   commentaireDemandeurParam;                     
	private SearchParam<String>   dateBrouillonParam    ;                     
	private SearchParam<String>   dateEnCoursParam      ;                     
	private SearchParam<String>   dateSoumissionParam   ;                     
	private SearchParam<String>   dateApprouveParam     ;                     
	private SearchParam<String>   dateRejetParam        ;                     
	private SearchParam<Integer>  userIdParam           ;                     
	private SearchParam<Integer>  typeDocumentIdParam   ;                     
	private SearchParam<Integer>  createdByParam        ;                     
	private SearchParam<Integer>  updatedByParam        ;                     
	private SearchParam<Integer>  deletedByParam        ;                     
	private SearchParam<String>   updatedAtParam        ;                     
	private SearchParam<String>   createdAtParam        ;                     
	private SearchParam<Boolean>  isDeletedParam        ;                     
	private SearchParam<String>   typeDocumentLibelleParam;                     
	private SearchParam<String>   userNomParam          ;                     
	private SearchParam<String>   userPrenomParam       ;                     
    /**
     * Default constructor
     */
    public DemandeDto()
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
