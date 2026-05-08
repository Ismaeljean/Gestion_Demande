/*
 * Java transformer for entity table piece_requise 
 * Created on 2026-04-23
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
 * TRANSFORMER for table "piece_requise"
 */
@Mapper
public interface PieceRequiseTransformer {

    PieceRequiseTransformer INSTANCE = Mappers.getMapper(PieceRequiseTransformer.class);

    @FullTransformerQualifier
    @Named("toFullDto")
    @Mappings({
        @Mapping(source="entity.updatedAt", dateFormat="dd/MM/yyyy", target="updatedAt"),
        @Mapping(source="entity.createdAt", dateFormat="dd/MM/yyyy", target="createdAt"),
        @Mapping(source="entity.typeDocument.id", target="typeDocumentId"),
    })
    PieceRequiseDto toDto(PieceRequise entity) throws ParseException;

    @Named("toLiteDto")
    default PieceRequiseDto toLiteDto(PieceRequise entity) {
        if (entity == null) {
            return null;
        }
        PieceRequiseDto dto = new PieceRequiseDto();
        dto.setId(entity.getId());
        dto.setNom(entity.getNom());
        return dto;
    }

    @IterableMapping(qualifiedByName = "toFullDto")
    List<PieceRequiseDto> toDtos(List<PieceRequise> entities) throws ParseException;

    @IterableMapping(qualifiedByName = "toLiteDto")
    default List<PieceRequiseDto> toLiteDtos(List<PieceRequise> entities) {
        if (entities == null || entities.isEmpty()) {
            return new ArrayList<>();
        }
        List<PieceRequiseDto> dtos = new ArrayList<PieceRequiseDto>();
        for (PieceRequise entity : entities) {
            dtos.add(toLiteDto(entity));
        }
        return dtos;
    }

    @Mappings({
        @Mapping(source="dto.id", target="id"),
        @Mapping(source="dto.nom", target="nom"),
        @Mapping(source="dto.description", target="description"),
        @Mapping(source="dto.obligatoire", target="obligatoire"),
        @Mapping(source="dto.formatAutorise", target="formatAutorise"),
        @Mapping(source="dto.tailleMaxMo", target="tailleMaxMo"),
        @Mapping(source="dto.createdBy", target="createdBy"),
        @Mapping(source="dto.updatedBy", target="updatedBy"),
        @Mapping(source="dto.deletedBy", target="deletedBy"),
        @Mapping(source="dto.updatedAt", dateFormat="dd/MM/yyyy",target="updatedAt"),
        @Mapping(source="dto.createdAt", dateFormat="dd/MM/yyyy",target="createdAt"),
        @Mapping(source="dto.isDeleted", target="isDeleted"),
        @Mapping(source="typeDocument", target="typeDocument"),
    })
    PieceRequise toEntity(PieceRequiseDto dto, TypeDocument typeDocument) throws ParseException;
}