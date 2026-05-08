

/*
 * Java transformer for entity table type_document 
 * Created on 2025-08-18 ( Time 17:20:46 )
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
 * TRANSFORMER for table "type_document"
 * 
 * @author Geo
 *
 */
@Mapper
public interface TypeDocumentTransformer {

	TypeDocumentTransformer INSTANCE = Mappers.getMapper(TypeDocumentTransformer.class);

	@FullTransformerQualifier
	@Named("toFullDto")
	@Mappings({
		@Mapping(source="entity.updatedAt", dateFormat="dd/MM/yyyy", target="updatedAt"),
		@Mapping(source="entity.createdAt", dateFormat="dd/MM/yyyy", target="createdAt"),
	})
	TypeDocumentDto toDto(TypeDocument entity) throws ParseException;

	@Named("toLiteDto")
    default TypeDocumentDto toLiteDto(TypeDocument entity) {
		if (entity == null) {
			return null;
		}
		TypeDocumentDto dto = new TypeDocumentDto();
								dto.setId( entity.getId() );
										dto.setLibelle( entity.getLibelle() );
																																														return dto;
    }

	@IterableMapping(qualifiedByName = "toFullDto")
    List<TypeDocumentDto> toDtos(List<TypeDocument> entities) throws ParseException;

	@IterableMapping(qualifiedByName = "toLiteDto")
	default List<TypeDocumentDto> toLiteDtos(List<TypeDocument> entities) {
		if (entities == null || entities.isEmpty()) {
			return new ArrayList<>();
		}
		List<TypeDocumentDto> dtos = new ArrayList<TypeDocumentDto>();
		for (TypeDocument entity : entities) {
			dtos.add(toLiteDto(entity));
		}
		return dtos;
	}

	@Mappings({
		@Mapping(source="dto.id", target="id"),
		@Mapping(source="dto.libelle", target="libelle"),
		@Mapping(source="dto.description", target="description"),
		@Mapping(source="dto.categorie", target="categorie"),
		@Mapping(source="dto.service", target="service"),
		@Mapping(source="dto.modelePdf", target="modelePdf"),
		@Mapping(source="dto.createdBy", target="createdBy"),
		@Mapping(source="dto.updatedBy", target="updatedBy"),
		@Mapping(source="dto.deletedBy", target="deletedBy"),
		@Mapping(source="dto.updatedAt", dateFormat="dd/MM/yyyy",target="updatedAt"),
		@Mapping(source="dto.createdAt", dateFormat="dd/MM/yyyy",target="createdAt"),
		@Mapping(source="dto.isDeleted", target="isDeleted"),
	})
    TypeDocument toEntity(TypeDocumentDto dto) throws ParseException;
}
