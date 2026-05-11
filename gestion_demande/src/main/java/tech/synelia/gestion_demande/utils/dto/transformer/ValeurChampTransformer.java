

/*
 * Java transformer for entity table valeur_champ 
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
 * TRANSFORMER for table "valeur_champ"
 * 
 * @author Geo
 *
 */
@Mapper
public interface ValeurChampTransformer {

	ValeurChampTransformer INSTANCE = Mappers.getMapper(ValeurChampTransformer.class);

	@FullTransformerQualifier
	@Named("toFullDto")
	@Mappings({
		@Mapping(source="entity.updatedAt", dateFormat="dd/MM/yyyy", target="updatedAt"),
		@Mapping(source="entity.createdAt", dateFormat="dd/MM/yyyy", target="createdAt"),
		@Mapping(source="entity.champFormulaire.id", target="champFormulaireId"),
		@Mapping(source="entity.champFormulaire.nom", target="champFormulaireNom"),
		@Mapping(source="entity.demande.id", target="demandeId"),
	})
	ValeurChampDto toDto(ValeurChamp entity) throws ParseException;

	@Named("toLiteDto")
    default ValeurChampDto toLiteDto(ValeurChamp entity) {
		if (entity == null) {
			return null;
		}
		ValeurChampDto dto = new ValeurChampDto();
								dto.setId( entity.getId() );
																																										return dto;
    }

	@Named("toFullDto")
	@IterableMapping(qualifiedByName = "toFullDto")
    List<ValeurChampDto> toDtos(List<ValeurChamp> entities) throws ParseException;

	@Named("toLiteDto")
	@IterableMapping(qualifiedByName = "toLiteDto")
	default List<ValeurChampDto> toLiteDtos(List<ValeurChamp> entities) {
		if (entities == null || entities.isEmpty()) {
			return new ArrayList<>();
		}
		List<ValeurChampDto> dtos = new ArrayList<ValeurChampDto>();
		for (ValeurChamp entity : entities) {
			dtos.add(toLiteDto(entity));
		}
		return dtos;
	}

	@Mappings({
		@Mapping(target="id", ignore=true),
		@Mapping(source="dto.valeur", target="valeur"),
		@Mapping(source="dto.createdBy", target="createdBy"),
		@Mapping(source="dto.updatedBy", target="updatedBy"),
		@Mapping(source="dto.deletedBy", target="deletedBy"),
		@Mapping(source="dto.updatedAt", dateFormat="dd/MM/yyyy",target="updatedAt"),
		@Mapping(source="dto.createdAt", dateFormat="dd/MM/yyyy",target="createdAt"),
		@Mapping(source="dto.isDeleted", target="isDeleted"),
		@Mapping(source="champFormulaire", target="champFormulaire"),
		@Mapping(source="demande", target="demande"),
	})
    ValeurChamp toEntity(ValeurChampDto dto, ChampFormulaire champFormulaire, Demande demande) throws ParseException;
}
