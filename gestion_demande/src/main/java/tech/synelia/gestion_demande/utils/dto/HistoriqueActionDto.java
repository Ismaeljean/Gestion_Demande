
/*
 * Java dto for entity table historique_action 
 * Created on 2025-08-18 ( Time 17:20:43 )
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
import tech.synelia.gestion_demande.utils.dto.customize._HistoriqueActionDto;

/**
 * DTO for table "historique_action"
 *
 * @author Geo
 */
@Data
@ToString
@JsonInclude(Include.NON_NULL)
@JsonPropertyOrder(alphabetic = true)
public class HistoriqueActionDto extends _HistoriqueActionDto implements Cloneable{

    private Integer    id                   ; // Primary Key

    private String     action               ;
	private String     dateAction           ;
    private String     commentaire          ;
    private Integer    demandeId            ;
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

	// Search param
	private SearchParam<Integer>  idParam               ;                     
	private SearchParam<String>   actionParam           ;                     
	private SearchParam<String>   dateActionParam       ;                     
	private SearchParam<String>   commentaireParam      ;                     
	private SearchParam<Integer>  demandeIdParam        ;                     
	private SearchParam<Integer>  userIdParam           ;                     
	private SearchParam<Integer>  createdByParam        ;                     
	private SearchParam<Integer>  updatedByParam        ;                     
	private SearchParam<Integer>  deletedByParam        ;                     
	private SearchParam<String>   updatedAtParam        ;                     
	private SearchParam<String>   createdAtParam        ;                     
	private SearchParam<Boolean>  isDeletedParam        ;                     
	private SearchParam<String>   userNomParam          ;                     
	private SearchParam<String>   userPrenomParam       ;                     
    /**
     * Default constructor
     */
    public HistoriqueActionDto()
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
