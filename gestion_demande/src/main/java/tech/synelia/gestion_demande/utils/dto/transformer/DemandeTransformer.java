/*
 * Java transformer for entity table demande 
 * Created on 2025-08-18 ( Time 17:20:42 )
 * Generator tool : Telosys Tools Generator ( version 3.3.0 )
 * Copyright 2018 Geo. All Rights Reserved.
 */

package tech.synelia.gestion_demande.utils.dto.transformer;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.utils.contract.*;
import tech.synelia.gestion_demande.utils.dto.*;

/**
 * TRANSFORMER for table "demande"
 * 
 * @author Geo
 *
 */
@Mapper(uses = {ValeurChampTransformer.class, PieceJointeTransformer.class})
public interface DemandeTransformer {

	DemandeTransformer INSTANCE = Mappers.getMapper(DemandeTransformer.class);

	@FullTransformerQualifier
	@Named("toFullDto")
	@Mappings({
		@Mapping(source="entity.dateBrouillon", dateFormat="dd/MM/yyyy HH:mm:ss", target="dateBrouillon"),
		@Mapping(source="entity.dateEnCours", dateFormat="dd/MM/yyyy HH:mm:ss", target="dateEnCours"),
		@Mapping(source="entity.dateSoumission", dateFormat="dd/MM/yyyy HH:mm:ss", target="dateSoumission"),
		@Mapping(source="entity.dateApprouve", dateFormat="dd/MM/yyyy HH:mm:ss", target="dateApprouve"),
		@Mapping(source="entity.dateRejet", dateFormat="dd/MM/yyyy HH:mm:ss", target="dateRejet"),
		@Mapping(source="entity.updatedAt", dateFormat="dd/MM/yyyy HH:mm:ss", target="updatedAt"),
		@Mapping(source="entity.createdAt", dateFormat="dd/MM/yyyy HH:mm:ss", target="createdAt"),
		@Mapping(source="entity.typeDocument.id", target="typeDocumentId"),
		@Mapping(source="entity.typeDocument.libelle", target="typeDocumentLibelle"),
		@Mapping(source="entity.user.id", target="userId"),
		@Mapping(source="entity.user.nom", target="userNom"),
		@Mapping(source="entity.user.prenom", target="userPrenom"),
		@Mapping(source="entity.valeursChamps", target="valeursChamps", qualifiedByName = "toFullDto"),
		@Mapping(source="entity.piecesJointes", target="piecesJointes", qualifiedByName = "toFullDto"),
	})
	DemandeDto toDto(Demande entity) throws ParseException;

	@Named("toLiteDto")
    default DemandeDto toLiteDto(Demande entity) {
		if (entity == null) {
			return null;
		}
		DemandeDto dto = new DemandeDto();
		dto.setId(entity.getId());
		dto.setStatut(entity.getStatut());
		dto.setNumeroReference(entity.getNumeroReference());
		dto.setCommentaireDemandeur(entity.getCommentaireDemandeur());
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		if (entity.getDateBrouillon() != null) {
			dto.setDateBrouillon(sdf.format(entity.getDateBrouillon()));
		}
		if (entity.getCreatedAt() != null) {
			dto.setCreatedAt(sdf.format(entity.getCreatedAt()));
		}
		dto.setCreatedBy(entity.getCreatedBy());
		if (entity.getTypeDocument() != null) {
			dto.setTypeDocumentId(entity.getTypeDocument().getId());
			dto.setTypeDocumentLibelle(entity.getTypeDocument().getLibelle());
		}
		if (entity.getUser() != null) {
			dto.setUserId(entity.getUser().getId());
			dto.setUserNom(entity.getUser().getNom());
			dto.setUserPrenom(entity.getUser().getPrenom());
		}
		return dto;
    }

	@IterableMapping(qualifiedByName = "toFullDto")
    List<DemandeDto> toDtos(List<Demande> entities) throws ParseException;

	@IterableMapping(qualifiedByName = "toLiteDto")
	default List<DemandeDto> toLiteDtos(List<Demande> entities) {
		if (entities == null || entities.isEmpty()) {
			return new ArrayList<>();
		}
		List<DemandeDto> dtos = new ArrayList<>();
		for (Demande entity : entities) {
			dtos.add(toLiteDto(entity));
		}
		return dtos;
	}

	@Mappings({
		@Mapping(target="id", ignore=true),
		@Mapping(source="dto.statut", target="statut"),
		@Mapping(source="dto.numeroReference", target="numeroReference"),
		@Mapping(source="dto.commentaireDemandeur", target="commentaireDemandeur"),
		@Mapping(source="dto.dateBrouillon", dateFormat="dd/MM/yyyy HH:mm:ss",target="dateBrouillon"),
		@Mapping(source="dto.dateEnCours", dateFormat="dd/MM/yyyy HH:mm:ss",target="dateEnCours"),
		@Mapping(source="dto.dateSoumission", dateFormat="dd/MM/yyyy HH:mm:ss",target="dateSoumission"),
		@Mapping(source="dto.dateApprouve", dateFormat="dd/MM/yyyy HH:mm:ss",target="dateApprouve"),
		@Mapping(source="dto.dateRejet", dateFormat="dd/MM/yyyy HH:mm:ss",target="dateRejet"),
		@Mapping(source="dto.createdBy", target="createdBy"),
		@Mapping(source="dto.updatedBy", target="updatedBy"),
		@Mapping(source="dto.deletedBy", target="deletedBy"),
		@Mapping(source="dto.updatedAt", dateFormat="dd/MM/yyyy HH:mm:ss",target="updatedAt"),
		@Mapping(source="dto.createdAt", dateFormat="dd/MM/yyyy HH:mm:ss",target="createdAt"),
		@Mapping(source="dto.isDeleted", target="isDeleted"),
		@Mapping(source="typeDocument", target="typeDocument"),
		@Mapping(source="user", target="user"),
	})
    Demande toEntity(DemandeDto dto, TypeDocument typeDocument, User user) throws ParseException;
}
