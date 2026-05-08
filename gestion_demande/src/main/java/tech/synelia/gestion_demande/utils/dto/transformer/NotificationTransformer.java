

/*
 * Java transformer for entity table notification 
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
 * TRANSFORMER for table "notification"
 * 
 * @author Geo
 *
 */
@Mapper
public interface NotificationTransformer {

	NotificationTransformer INSTANCE = Mappers.getMapper(NotificationTransformer.class);

	@FullTransformerQualifier
	@Named("toFullDto")
	@Mappings({
		@Mapping(source="entity.dateEnvoi", dateFormat="dd/MM/yyyy", target="dateEnvoi"),
		@Mapping(source="entity.updatedAt", dateFormat="dd/MM/yyyy", target="updatedAt"),
		@Mapping(source="entity.createdAt", dateFormat="dd/MM/yyyy", target="createdAt"),
		@Mapping(source="entity.user.id", target="userId"),
		@Mapping(source="entity.user.nom", target="userNom"),
		@Mapping(source="entity.user.prenom", target="userPrenom"),
		@Mapping(source="entity.demande.id", target="demandeId"),
	})
	NotificationDto toDto(Notification entity) throws ParseException;

	@Named("toLiteDto")
    default NotificationDto toLiteDto(Notification entity) {
		if (entity == null) {
			return null;
		}
		NotificationDto dto = new NotificationDto();
								dto.setId( entity.getId() );
																																																										return dto;
    }

	@IterableMapping(qualifiedByName = "toFullDto")
    List<NotificationDto> toDtos(List<Notification> entities) throws ParseException;

	@IterableMapping(qualifiedByName = "toLiteDto")
	default List<NotificationDto> toLiteDtos(List<Notification> entities) {
		if (entities == null || entities.isEmpty()) {
			return new ArrayList<>();
		}
		List<NotificationDto> dtos = new ArrayList<NotificationDto>();
		for (Notification entity : entities) {
			dtos.add(toLiteDto(entity));
		}
		return dtos;
	}

	@Mappings({
		@Mapping(source="dto.id", target="id"),
		@Mapping(source="dto.canal", target="canal"),
		@Mapping(source="dto.type", target="type"),
		@Mapping(source="dto.message", target="message"),
		@Mapping(source="dto.statutEnvoi", target="statutEnvoi"),
		@Mapping(source="dto.dateEnvoi", dateFormat="dd/MM/yyyy",target="dateEnvoi"),
		@Mapping(source="dto.createdBy", target="createdBy"),
		@Mapping(source="dto.updatedBy", target="updatedBy"),
		@Mapping(source="dto.deletedBy", target="deletedBy"),
		@Mapping(source="dto.updatedAt", dateFormat="dd/MM/yyyy",target="updatedAt"),
		@Mapping(source="dto.createdAt", dateFormat="dd/MM/yyyy",target="createdAt"),
		@Mapping(source="dto.isDeleted", target="isDeleted"),
		@Mapping(source="user", target="user"),
		@Mapping(source="demande", target="demande"),
	})
    Notification toEntity(NotificationDto dto, User user, Demande demande) throws ParseException;
}
