

/*
 * Java transformer for entity table journal_audit 
 * Created on 2025-08-18 ( Time 17:20:44 )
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
 * TRANSFORMER for table "journal_audit"
 * 
 * @author Geo
 *
 */
@Mapper
public interface JournalAuditTransformer {

	JournalAuditTransformer INSTANCE = Mappers.getMapper(JournalAuditTransformer.class);

	@FullTransformerQualifier
	@Named("toFullDto")
	@Mappings({
		@Mapping(source="entity.dateAction", dateFormat="dd/MM/yyyy", target="dateAction"),
		@Mapping(source="entity.updatedAt", dateFormat="dd/MM/yyyy", target="updatedAt"),
		@Mapping(source="entity.createdAt", dateFormat="dd/MM/yyyy", target="createdAt"),
		@Mapping(source="entity.user.id", target="userId"),
		@Mapping(source="entity.user.nom", target="userNom"),
		@Mapping(source="entity.user.prenom", target="userPrenom"),
		@Mapping(source="entity.demande.id", target="demandeId"),
	})
	JournalAuditDto toDto(JournalAudit entity) throws ParseException;

	@Named("toLiteDto")
    default JournalAuditDto toLiteDto(JournalAudit entity) {
		if (entity == null) {
			return null;
		}
		JournalAuditDto dto = new JournalAuditDto();
								dto.setId( entity.getId() );
																																																																										return dto;
    }

	@IterableMapping(qualifiedByName = "toFullDto")
    List<JournalAuditDto> toDtos(List<JournalAudit> entities) throws ParseException;

	@IterableMapping(qualifiedByName = "toLiteDto")
	default List<JournalAuditDto> toLiteDtos(List<JournalAudit> entities) {
		if (entities == null || entities.isEmpty()) {
			return new ArrayList<>();
		}
		List<JournalAuditDto> dtos = new ArrayList<JournalAuditDto>();
		for (JournalAudit entity : entities) {
			dtos.add(toLiteDto(entity));
		}
		return dtos;
	}

	@Mappings({
		@Mapping(source="dto.id", target="id"),
		@Mapping(source="dto.entite", target="entite"),
		@Mapping(source="dto.entiteId", target="entiteId"),
		@Mapping(source="dto.action", target="action"),
		@Mapping(source="dto.dateAction", dateFormat="dd/MM/yyyy",target="dateAction"),
		@Mapping(source="dto.ancienneValeur", target="ancienneValeur"),
		@Mapping(source="dto.nouvelleValeur", target="nouvelleValeur"),
		@Mapping(source="dto.commentaire", target="commentaire"),
		@Mapping(source="dto.adresseIp", target="adresseIp"),
		@Mapping(source="dto.userAgent", target="userAgent"),
		@Mapping(source="dto.createdBy", target="createdBy"),
		@Mapping(source="dto.updatedBy", target="updatedBy"),
		@Mapping(source="dto.deletedBy", target="deletedBy"),
		@Mapping(source="dto.updatedAt", dateFormat="dd/MM/yyyy",target="updatedAt"),
		@Mapping(source="dto.createdAt", dateFormat="dd/MM/yyyy",target="createdAt"),
		@Mapping(source="dto.isDeleted", target="isDeleted"),
		@Mapping(source="user", target="user"),
		@Mapping(source="demande", target="demande"),
	})
    JournalAudit toEntity(JournalAuditDto dto, User user, Demande demande) throws ParseException;
}
