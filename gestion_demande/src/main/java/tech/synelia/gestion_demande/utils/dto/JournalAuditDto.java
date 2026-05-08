
/*
 * Java dto for entity table journal_audit 
 * Created on 2025-08-18 ( Time 17:20:44 )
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
import tech.synelia.gestion_demande.utils.dto.customize._JournalAuditDto;

/**
 * DTO for table "journal_audit"
 *
 * @author Geo
 */
@Data
@ToString
@JsonInclude(Include.NON_NULL)
@JsonPropertyOrder(alphabetic = true)
public class JournalAuditDto extends _JournalAuditDto implements Cloneable{

    private Integer    id                   ; // Primary Key

    private String     entite               ;
    private Integer    entiteId             ;
    private String     action               ;
	private String     dateAction           ;
    private String     ancienneValeur       ;
    private String     nouvelleValeur       ;
    private String     commentaire          ;
    private String     adresseIp            ;
    private String     userAgent            ;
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
	private SearchParam<String>   entiteParam           ;                     
	private SearchParam<Integer>  entiteIdParam         ;                     
	private SearchParam<String>   actionParam           ;                     
	private SearchParam<String>   dateActionParam       ;                     
	private SearchParam<String>   ancienneValeurParam   ;                     
	private SearchParam<String>   nouvelleValeurParam   ;                     
	private SearchParam<String>   commentaireParam      ;                     
	private SearchParam<String>   adresseIpParam        ;                     
	private SearchParam<String>   userAgentParam        ;                     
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
    public JournalAuditDto()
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
