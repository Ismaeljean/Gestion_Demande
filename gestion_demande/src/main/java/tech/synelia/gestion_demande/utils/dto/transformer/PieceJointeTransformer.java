

/*
 * Java transformer for entity table piece_jointe 
 * Created on 2025-08-18 ( Time 17:20:45 )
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
 * TRANSFORMER for table "piece_jointe"
 * 
 * @author Geo
 *
 */
@Mapper
public interface PieceJointeTransformer {

	PieceJointeTransformer INSTANCE = Mappers.getMapper(PieceJointeTransformer.class);

	@FullTransformerQualifier
	@Named("toFullDto")
	@Mappings({
		@Mapping(source="entity.dateUpload", dateFormat="dd/MM/yyyy", target="dateUpload"),
		@Mapping(source="entity.updatedAt", dateFormat="dd/MM/yyyy", target="updatedAt"),
		@Mapping(source="entity.createdAt", dateFormat="dd/MM/yyyy", target="createdAt"),
		@Mapping(source="entity.demande.id", target="demandeId"),
		@Mapping(source="entity.pieceRequise.id", target="pieceRequiseId"),
	})
	PieceJointeDto toDto(PieceJointe entity) throws ParseException;

	@Named("toLiteDto")
    default PieceJointeDto toLiteDto(PieceJointe entity) {
		if (entity == null) {
			return null;
		}
		PieceJointeDto dto = new PieceJointeDto();
								dto.setId( entity.getId() );
																																														return dto;
    }

	@Named("toFullDto")
	@IterableMapping(qualifiedByName = "toFullDto")
    List<PieceJointeDto> toDtos(List<PieceJointe> entities) throws ParseException;

	@Named("toLiteDto")
	@IterableMapping(qualifiedByName = "toLiteDto")
	default List<PieceJointeDto> toLiteDtos(List<PieceJointe> entities) {
		if (entities == null || entities.isEmpty()) {
			return new ArrayList<>();
		}
		List<PieceJointeDto> dtos = new ArrayList<PieceJointeDto>();
		for (PieceJointe entity : entities) {
			dtos.add(toLiteDto(entity));
		}
		return dtos;
	}

	@Mappings({
		@Mapping(target="id", ignore=true),
		@Mapping(source="dto.nomFichier", target="nomFichier"),
		@Mapping(source="dto.cheminFichier", target="cheminFichier"),
		@Mapping(source="dto.dateUpload", dateFormat="dd/MM/yyyy",target="dateUpload"),
		@Mapping(source="dto.createdBy", target="createdBy"),
		@Mapping(source="dto.updatedBy", target="updatedBy"),
		@Mapping(source="dto.deletedBy", target="deletedBy"),
		@Mapping(source="dto.updatedAt", dateFormat="dd/MM/yyyy",target="updatedAt"),
		@Mapping(source="dto.createdAt", dateFormat="dd/MM/yyyy",target="createdAt"),
		@Mapping(source="dto.isDeleted", target="isDeleted"),
		@Mapping(source="demande", target="demande"),
	})
    PieceJointe toEntity(PieceJointeDto dto, Demande demande) throws ParseException;
}
