

/*
 * Java transformer for entity table etape_workflow 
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
 * TRANSFORMER for table "etape_workflow"
 * 
 * @author Geo
 *
 */
@Mapper
public interface EtapeWorkflowTransformer {

	EtapeWorkflowTransformer INSTANCE = Mappers.getMapper(EtapeWorkflowTransformer.class);

	@FullTransformerQualifier
	@Named("toFullDto")
	@Mappings({
		@Mapping(source="entity.updatedAt", dateFormat="dd/MM/yyyy", target="updatedAt"),
		@Mapping(source="entity.createdAt", dateFormat="dd/MM/yyyy", target="createdAt"),
		@Mapping(source="entity.typeDocument.id", target="typeDocumentId"),
		@Mapping(source="entity.typeDocument.libelle", target="typeDocumentLibelle"),
	})
	EtapeWorkflowDto toDto(EtapeWorkflow entity) throws ParseException;

	@Named("toLiteDto")
    default EtapeWorkflowDto toLiteDto(EtapeWorkflow entity) {
		if (entity == null) {
			return null;
		}
		EtapeWorkflowDto dto = new EtapeWorkflowDto();
								dto.setId( entity.getId() );
														dto.setNom( entity.getNom() );
																																														return dto;
    }

	@IterableMapping(qualifiedByName = "toFullDto")
    List<EtapeWorkflowDto> toDtos(List<EtapeWorkflow> entities) throws ParseException;

	@IterableMapping(qualifiedByName = "toLiteDto")
	default List<EtapeWorkflowDto> toLiteDtos(List<EtapeWorkflow> entities) {
		if (entities == null || entities.isEmpty()) {
			return new ArrayList<>();
		}
		List<EtapeWorkflowDto> dtos = new ArrayList<EtapeWorkflowDto>();
		for (EtapeWorkflow entity : entities) {
			dtos.add(toLiteDto(entity));
		}
		return dtos;
	}

	@Mappings({
		@Mapping(source="dto.id", target="id"),
		@Mapping(source="dto.niveau", target="niveau"),
		@Mapping(source="dto.nom", target="nom"),
		@Mapping(source="dto.delaiMaxJours", target="delaiMaxJours"),
		@Mapping(source="dto.critere", target="critere"),
		@Mapping(source="dto.roleValidateur", target="roleValidateur"),
		@Mapping(source="dto.createdBy", target="createdBy"),
		@Mapping(source="dto.updatedBy", target="updatedBy"),
		@Mapping(source="dto.deletedBy", target="deletedBy"),
		@Mapping(source="dto.updatedAt", dateFormat="dd/MM/yyyy",target="updatedAt"),
		@Mapping(source="dto.createdAt", dateFormat="dd/MM/yyyy",target="createdAt"),
		@Mapping(source="dto.isDeleted", target="isDeleted"),
		@Mapping(source="typeDocument", target="typeDocument"),
	})
    EtapeWorkflow toEntity(EtapeWorkflowDto dto, TypeDocument typeDocument) throws ParseException;
}
