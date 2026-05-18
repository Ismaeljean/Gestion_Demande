

/*
 * Java transformer for entity table etape_validation 
 * Created on 2025-08-18 ( Time 17:20:43 )
 * Generator tool : Telosys Tools Generator ( version 3.3.0 )
 * Copyright 2018 Geo. All Rights Reserved.
 */

package tech.synelia.gestion_demande.utils.dto.transformer;

import java.text.ParseException;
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
 * TRANSFORMER for table "etape_validation"
 * 
 * @author Geo
 *
 */
@Mapper
public interface EtapeValidationTransformer {

	EtapeValidationTransformer INSTANCE = Mappers.getMapper(EtapeValidationTransformer.class);

	@FullTransformerQualifier
	@Named("toFullDto")
	@Mappings({
		@Mapping(source="entity.dateDebut", dateFormat="dd/MM/yyyy HH:mm:ss", target="dateDebut"),
		@Mapping(source="entity.dateFin", dateFormat="dd/MM/yyyy HH:mm:ss", target="dateFin"),
		@Mapping(source="entity.updatedAt", dateFormat="dd/MM/yyyy HH:mm:ss", target="updatedAt"),
		@Mapping(source="entity.createdAt", dateFormat="dd/MM/yyyy HH:mm:ss", target="createdAt"),
		@Mapping(source="entity.demande.id", target="demandeId"),
		@Mapping(source="entity.user.id", target="userId"),
		@Mapping(source="entity.user.nom", target="userNom"),
		@Mapping(source="entity.user.prenom", target="userPrenom"),
		@Mapping(source="entity.etapeWorkflow.id", target="etapeWorkflowId"),
		@Mapping(source="entity.etapeWorkflow.nom", target="etapeWorkflowNom"),
		@Mapping(source="entity.demande.numeroReference", target="demandeNumeroReference"),
		@Mapping(source="entity.demande.user.nom", target="demandeurNom"),
		@Mapping(source="entity.demande.user.prenom", target="demandeurPrenom"),
	})
	EtapeValidationDto toDto(EtapeValidation entity) throws ParseException;

	@Named("toLiteDto")
    default EtapeValidationDto toLiteDto(EtapeValidation entity) {
		if (entity == null) {
			return null;
		}
		EtapeValidationDto dto = new EtapeValidationDto();
								dto.setId( entity.getId() );
																																																														return dto;
    }

	@IterableMapping(qualifiedByName = "toFullDto")
    List<EtapeValidationDto> toDtos(List<EtapeValidation> entities) throws ParseException;

	@IterableMapping(qualifiedByName = "toLiteDto")
	default List<EtapeValidationDto> toLiteDtos(List<EtapeValidation> entities) {
		if (entities == null || entities.isEmpty()) {
			return new ArrayList<>();
		}
		List<EtapeValidationDto> dtos = new ArrayList<EtapeValidationDto>();
		for (EtapeValidation entity : entities) {
			dtos.add(toLiteDto(entity));
		}
		return dtos;
	}

	@Mappings({
		@Mapping(source="dto.id", target="id"),
		@Mapping(source="dto.niveau", target="niveau"),
		@Mapping(source="dto.statut", target="statut"),
		@Mapping(source="dto.dateDebut", dateFormat="dd/MM/yyyy HH:mm:ss",target="dateDebut"),
		@Mapping(source="dto.dateFin", dateFormat="dd/MM/yyyy HH:mm:ss",target="dateFin"),
		@Mapping(source="dto.commentaire", target="commentaire"),
		@Mapping(source="dto.createdBy", target="createdBy"),
		@Mapping(source="dto.updatedBy", target="updatedBy"),
		@Mapping(source="dto.deletedBy", target="deletedBy"),
		@Mapping(source="dto.updatedAt", dateFormat="dd/MM/yyyy HH:mm:ss",target="updatedAt"),
		@Mapping(source="dto.createdAt", dateFormat="dd/MM/yyyy HH:mm:ss",target="createdAt"),
		@Mapping(source="dto.isDeleted", target="isDeleted"),
		@Mapping(source="demande", target="demande"),
		@Mapping(source="user", target="user"),
		@Mapping(source="etapeWorkflow", target="etapeWorkflow"),
	})
    EtapeValidation toEntity(EtapeValidationDto dto, Demande demande, User user, EtapeWorkflow etapeWorkflow) throws ParseException;
}
