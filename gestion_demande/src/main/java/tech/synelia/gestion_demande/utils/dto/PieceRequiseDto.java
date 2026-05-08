/*
 * Java dto for entity table piece_requise 
 * Created on 2026-04-23
 */

package tech.synelia.gestion_demande.utils.dto;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.*;

import tech.synelia.gestion_demande.utils.contract.*;
import tech.synelia.gestion_demande.utils.dto.customize._PieceRequiseDto;

/**
 * DTO for table "piece_requise"
 *
 */
@Data
@ToString
@JsonInclude(Include.NON_NULL)
@JsonPropertyOrder(alphabetic = true)
public class PieceRequiseDto extends _PieceRequiseDto implements Cloneable{

    private Integer    id                   ; // Primary Key

    private String     nom                  ;
    private String     description          ;
    private Boolean    obligatoire          ;
    private String     formatAutorise      ;
    private Integer    tailleMaxMo          ;
    private Integer    typeDocumentId       ;
    private Integer    createdBy            ;
    private Integer    updatedBy            ;
    private Integer    deletedBy            ;
    private String     updatedAt            ;
    private String     createdAt            ;
    private Boolean    isDeleted            ;

    // Search param
    private SearchParam<Integer>  idParam               ;                     
    private SearchParam<String>   nomParam              ;                     
    private SearchParam<String>   descriptionParam      ;                     
    private SearchParam<Boolean>  obligatoireParam      ;                     
    private SearchParam<String>   formatAutoriseParam   ;                     
    private SearchParam<Integer>  tailleMaxMoParam      ;                     
    private SearchParam<Integer>  typeDocumentIdParam   ;                     
    private SearchParam<Integer>  createdByParam        ;                     
    private SearchParam<Integer>  updatedByParam        ;                     
    private SearchParam<Integer>  deletedByParam        ;                     
    private SearchParam<String>   updatedAtParam        ;                     
    private SearchParam<String>   createdAtParam        ;                     
    private SearchParam<Boolean>  isDeletedParam        ;                     
    /**
     * Default constructor
     */
    public PieceRequiseDto()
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