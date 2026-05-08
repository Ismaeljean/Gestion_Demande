

/*
 * Java transformer for entity table champ_formulaire 
 * Created on 2025-08-18 ( Time 17:20:41 )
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
 * TRANSFORMER for table "champ_formulaire"
 * 
 * @author Geo
 *
 */
@Mapper
public interface ChampFormulaireTransformer {

	ChampFormulaireTransformer INSTANCE = Mappers.getMapper(ChampFormulaireTransformer.class);

	@FullTransformerQualifier
	@Named("toFullDto")
	@Mappings({
		@Mapping(source="entity.updatedAt", dateFormat="dd/MM/yyyy", target="updatedAt"),
		@Mapping(source="entity.createdAt", dateFormat="dd/MM/yyyy", target="createdAt"),
		@Mapping(source="entity.typeDocument.id", target="typeDocumentId"),
		@Mapping(source="entity.typeDocument.libelle", target="typeDocumentLibelle"),
	})
	ChampFormulaireDto toDto(ChampFormulaire entity) throws ParseException;

	@Named("toLiteDto")
    default ChampFormulaireDto toLiteDto(ChampFormulaire entity) {
		if (entity == null) {
			return null;
		}
		ChampFormulaireDto dto = new ChampFormulaireDto();
								dto.setId( entity.getId() );
										dto.setNom( entity.getNom() );
																																																										return dto;
    }

	@IterableMapping(qualifiedByName = "toFullDto")
    List<ChampFormulaireDto> toDtos(List<ChampFormulaire> entities) throws ParseException;

	@IterableMapping(qualifiedByName = "toLiteDto")
	default List<ChampFormulaireDto> toLiteDtos(List<ChampFormulaire> entities) {
		if (entities == null || entities.isEmpty()) {
			return new ArrayList<>();
		}
		List<ChampFormulaireDto> dtos = new ArrayList<ChampFormulaireDto>();
		for (ChampFormulaire entity : entities) {
			dtos.add(toLiteDto(entity));
		}
		return dtos;
	}

	@Mappings({
		@Mapping(source="dto.id", target="id"),
		@Mapping(source="dto.nom", target="nom"),
		@Mapping(source="dto.typeChamp", target="typeChamp"),
		@Mapping(source="dto.obligatoire", target="obligatoire"),
		@Mapping(source="dto.formatValidation", target="formatValidation"),
		@Mapping(source="dto.contraintes", target="contraintes"),
		@Mapping(source="dto.ordreAffichage", target="ordreAffichage"),
		@Mapping(source="dto.valeurDefaut", target="valeurDefaut"),
		@Mapping(source="dto.createdBy", target="createdBy"),
		@Mapping(source="dto.updatedBy", target="updatedBy"),
		@Mapping(source="dto.deletedBy", target="deletedBy"),
		@Mapping(source="dto.updatedAt", dateFormat="dd/MM/yyyy",target="updatedAt"),
		@Mapping(source="dto.createdAt", dateFormat="dd/MM/yyyy",target="createdAt"),
		@Mapping(source="dto.isDeleted", target="isDeleted"),
		@Mapping(source="typeDocument", target="typeDocument"),
	})
    ChampFormulaire toEntity(ChampFormulaireDto dto, TypeDocument typeDocument) throws ParseException;
}
