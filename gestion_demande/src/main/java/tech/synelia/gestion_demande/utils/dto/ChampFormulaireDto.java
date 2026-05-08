
/*
 * Java dto for entity table champ_formulaire 
 * Created on 2025-08-18 ( Time 17:20:41 )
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
import tech.synelia.gestion_demande.utils.dto.customize._ChampFormulaireDto;

/**
 * DTO for table "champ_formulaire"
 *
 * @author Geo
 */
@Data
@ToString
@JsonInclude(Include.NON_NULL)
@JsonPropertyOrder(alphabetic = true)
public class ChampFormulaireDto extends _ChampFormulaireDto implements Cloneable{

    private Integer    id                   ; // Primary Key

    private String     nom                  ;
    private String     typeChamp            ;
    private Boolean    obligatoire          ;
    private String     formatValidation     ;
    private String     contraintes          ;
    private Integer    ordreAffichage       ;
    private String     valeurDefaut         ;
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
	private SearchParam<String>   nomParam              ;                     
	private SearchParam<String>   typeChampParam        ;                     
	private SearchParam<Boolean>  obligatoireParam      ;                     
	private SearchParam<String>   formatValidationParam ;                     
	private SearchParam<String>   contraintesParam      ;                     
	private SearchParam<Integer>  ordreAffichageParam   ;                     
	private SearchParam<String>   valeurDefautParam     ;                     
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
    public ChampFormulaireDto()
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
