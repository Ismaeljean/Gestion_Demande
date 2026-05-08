/*
 * Created on 2026-04-23
 * Entity for piece_requise table
 */

package tech.synelia.gestion_demande.dao.entity;

import java.io.Serializable;
import jakarta.persistence.*;

import lombok.*;

import java.util.Date;

/**
 * Persistent class for entity stored in table "piece_requise"
 *
 */
@Data
@ToString
@Entity
@Table(name="piece_requise")
public class PieceRequise implements Serializable, Cloneable {

    private static final long serialVersionUID = 1L;

    //----------------------------------------------------------------------
    // ENTITY PRIMARY KEY
    //----------------------------------------------------------------------
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    @Column(name="id", nullable=false)
    private Integer    id           ;

    //----------------------------------------------------------------------
    // ENTITY DATA FIELDS 
    //----------------------------------------------------------------------    
    @Column(name="nom", nullable=false, length=100)
    private String     nom          ;

    @Column(name="description", length=500)
    private String     description  ;

    @Column(name="obligatoire")
    private Boolean    obligatoire  ;

    @Column(name="format_autorise", length=100)
    private String     formatAutorise ;

    @Column(name="taille_max_mo")
    private Integer    tailleMaxMo   ;

    @Column(name="created_by")
    private Integer    createdBy    ;

    @Column(name="updated_by")
    private Integer    updatedBy    ;

    @Column(name="deleted_by")
    private Integer    deletedBy    ;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="updated_at")
    private Date       updatedAt    ;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="created_at")
    private Date       createdAt    ;

    @Column(name="is_deleted")
    private Boolean    isDeleted    ;

    //----------------------------------------------------------------------
    // ENTITY LINKS ( RELATIONSHIP )
    //----------------------------------------------------------------------
    @ManyToOne
    @JoinColumn(name="type_document_id", referencedColumnName="id")
    private TypeDocument typeDocument;

    //----------------------------------------------------------------------
    // CONSTRUCTOR(S)
    //----------------------------------------------------------------------
    public PieceRequise() {
        super();
    }
    
    //----------------------------------------------------------------------
    // clone METHOD
    //----------------------------------------------------------------------
    @Override
    public java.lang.Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}