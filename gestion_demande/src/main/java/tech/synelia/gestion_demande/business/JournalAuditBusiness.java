                                                                                    																			
/*
 * Java business for entity table journal_audit 
 * Created on 2025-08-18 ( Time 17:20:44 )
 * Generator tool : Telosys Tools Generator ( version 3.3.0 )
 * Copyright 2018 Geo. All Rights Reserved.
 */

package tech.synelia.gestion_demande.business;

import lombok.extern.java.Log;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.http.HttpStatus;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

import tech.synelia.gestion_demande.utils.*;
import tech.synelia.gestion_demande.utils.dto.*;
import tech.synelia.gestion_demande.utils.exception.*;
import tech.synelia.gestion_demande.utils.contract.IBasicBusiness;
import tech.synelia.gestion_demande.utils.contract.Request;
import tech.synelia.gestion_demande.utils.contract.Response;
import tech.synelia.gestion_demande.utils.dto.transformer.*;
import tech.synelia.gestion_demande.dao.entity.JournalAudit;
import tech.synelia.gestion_demande.dao.entity.User;
import tech.synelia.gestion_demande.dao.entity.Demande;
import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.*;

/**
BUSINESS for table "journal_audit"
 * 
 * @author Geo
 *
 */
@Log
@Component
public class JournalAuditBusiness implements IBasicBusiness<Request<JournalAuditDto>, Response<JournalAuditDto>> {

	private Response<JournalAuditDto> response;
	@Autowired
	private JournalAuditRepository journalAuditRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private DemandeRepository demandeRepository;
	@Autowired
	private FunctionalError functionalError;
	@Autowired
	private TechnicalError technicalError;
	@Autowired
	private ExceptionUtils exceptionUtils;
	@PersistenceContext
	private EntityManager em;

	private SimpleDateFormat dateFormat;
	private SimpleDateFormat dateTimeFormat;

	public JournalAuditBusiness() {
		dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	}
	
	/**
	 * create JournalAudit by using JournalAuditDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<JournalAuditDto> create(Request<JournalAuditDto> request, Locale locale)  throws ParseException {
		log.info("----begin create JournalAudit-----");

		Response<JournalAuditDto> response = new Response<JournalAuditDto>();
		List<JournalAudit>        items    = new ArrayList<JournalAudit>();
			
		for (JournalAuditDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("entite", dto.getEntite());
			fieldsToVerify.put("entiteId", dto.getEntiteId());
			fieldsToVerify.put("action", dto.getAction());
			fieldsToVerify.put("dateAction", dto.getDateAction());
			fieldsToVerify.put("ancienneValeur", dto.getAncienneValeur());
			fieldsToVerify.put("nouvelleValeur", dto.getNouvelleValeur());
			fieldsToVerify.put("commentaire", dto.getCommentaire());
			fieldsToVerify.put("adresseIp", dto.getAdresseIp());
			fieldsToVerify.put("userAgent", dto.getUserAgent());
			fieldsToVerify.put("demandeId", dto.getDemandeId());
			fieldsToVerify.put("userId", dto.getUserId());
			// fieldsToVerify.put("deletedBy", dto.getDeletedBy());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verify if journalAudit to insert do not exist
			JournalAudit existingEntity = null;
			if (existingEntity != null) {
				throw new InternalErrorException(functionalError.DATA_EXIST("journalAudit id -> " + dto.getId(), locale));
			}

			// Verify if user exist
			User existingUser = null;
			if (dto.getUserId() != null && dto.getUserId() > 0){
				existingUser = userRepository.findOne(dto.getUserId(), false);
				if (existingUser == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("user userId -> " + dto.getUserId(), locale));
				}
			}
			// Verify if demande exist
			Demande existingDemande = null;
			if (dto.getDemandeId() != null && dto.getDemandeId() > 0){
				existingDemande = demandeRepository.findOne(dto.getDemandeId(), false);
				if (existingDemande == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("demande demandeId -> " + dto.getDemandeId(), locale));
				}
			}
				JournalAudit entityToSave = null;
			entityToSave = JournalAuditTransformer.INSTANCE.toEntity(dto, existingUser, existingDemande);
			entityToSave.setCreatedBy(request.getUser());
			entityToSave.setCreatedAt(Utilities.getCurrentDate());
			entityToSave.setIsDeleted(false);
			items.add(entityToSave);
		}

		if (!items.isEmpty()) {
			List<JournalAudit> itemsSaved = null;
			// inserer les donnees en base de donnees
			itemsSaved = journalAuditRepository.saveAll((Iterable<JournalAudit>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("journalAudit", locale));
			}
			List<JournalAuditDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? JournalAuditTransformer.INSTANCE.toLiteDtos(itemsSaved) : JournalAuditTransformer.INSTANCE.toDtos(itemsSaved);

			final int size = itemsSaved.size();
			List<String>  listOfError      = Collections.synchronizedList(new ArrayList<String>());
			itemsDto.parallelStream().forEach(dto -> {
				try {
					dto = getFullInfos(dto, size, request.getIsSimpleLoading(), locale);
				} catch (Exception e) {
					listOfError.add(e.getMessage());
					e.printStackTrace();
				}
			});
			if (Utilities.isNotEmpty(listOfError)) {
				Object[] objArray = listOfError.stream().distinct().toArray();
				throw new RuntimeException(StringUtils.join(objArray, ", "));
			}
			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setHttpCode(HttpStatus.CREATED.value());
			response.setStatus(status);
			response.setItems(itemsDto);
			response.setHasError(false);
		}

		log.info("----end create JournalAudit-----");
		return response;
	}

	/**
	 * update JournalAudit by using JournalAuditDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<JournalAuditDto> update(Request<JournalAuditDto> request, Locale locale)  throws ParseException {
		log.info("----begin update JournalAudit-----");

		Response<JournalAuditDto> response = new Response<JournalAuditDto>();
		List<JournalAudit>        items    = new ArrayList<JournalAudit>();
			
		for (JournalAuditDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la journalAudit existe
			JournalAudit entityToSave = null;
			entityToSave = journalAuditRepository.findOne(dto.getId(), false);
			if (entityToSave == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("journalAudit id -> " + dto.getId(), locale));
			}

			// Verify if user exist
			if (dto.getUserId() != null && dto.getUserId() > 0){
				User existingUser = userRepository.findOne(dto.getUserId(), false);
				if (existingUser == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("user userId -> " + dto.getUserId(), locale));
				}
				entityToSave.setUser(existingUser);
			}
			// Verify if demande exist
			if (dto.getDemandeId() != null && dto.getDemandeId() > 0){
				Demande existingDemande = demandeRepository.findOne(dto.getDemandeId(), false);
				if (existingDemande == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("demande demandeId -> " + dto.getDemandeId(), locale));
				}
				entityToSave.setDemande(existingDemande);
			}
			if (Utilities.notBlank(dto.getEntite())) {
				entityToSave.setEntite(dto.getEntite());
			}
			if (dto.getEntiteId() != null && dto.getEntiteId() > 0) {
				entityToSave.setEntiteId(dto.getEntiteId());
			}
			if (Utilities.notBlank(dto.getAction())) {
				entityToSave.setAction(dto.getAction());
			}
			if (Utilities.notBlank(dto.getDateAction())) {
				entityToSave.setDateAction(dateFormat.parse(dto.getDateAction()));
			}
			if (Utilities.notBlank(dto.getAncienneValeur())) {
				entityToSave.setAncienneValeur(dto.getAncienneValeur());
			}
			if (Utilities.notBlank(dto.getNouvelleValeur())) {
				entityToSave.setNouvelleValeur(dto.getNouvelleValeur());
			}
			if (Utilities.notBlank(dto.getCommentaire())) {
				entityToSave.setCommentaire(dto.getCommentaire());
			}
			if (Utilities.notBlank(dto.getAdresseIp())) {
				entityToSave.setAdresseIp(dto.getAdresseIp());
			}
			if (Utilities.notBlank(dto.getUserAgent())) {
				entityToSave.setUserAgent(dto.getUserAgent());
			}
			if (dto.getCreatedBy() != null && dto.getCreatedBy() > 0) {
				entityToSave.setCreatedBy(dto.getCreatedBy());
			}
			if (dto.getUpdatedBy() != null && dto.getUpdatedBy() > 0) {
				entityToSave.setUpdatedBy(dto.getUpdatedBy());
			}
			if (dto.getDeletedBy() != null && dto.getDeletedBy() > 0) {
				entityToSave.setDeletedBy(dto.getDeletedBy());
			}
			entityToSave.setUpdatedBy(request.getUser());
			entityToSave.setUpdatedAt(Utilities.getCurrentDate());
			items.add(entityToSave);
		}

		if (!items.isEmpty()) {
			List<JournalAudit> itemsSaved = null;
			// maj les donnees en base
			itemsSaved = journalAuditRepository.saveAll((Iterable<JournalAudit>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("journalAudit", locale));
			}
			List<JournalAuditDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? JournalAuditTransformer.INSTANCE.toLiteDtos(itemsSaved) : JournalAuditTransformer.INSTANCE.toDtos(itemsSaved);

			final int size = itemsSaved.size();
			List<String>  listOfError      = Collections.synchronizedList(new ArrayList<String>());
			itemsDto.parallelStream().forEach(dto -> {
				try {
					dto = getFullInfos(dto, size, request.getIsSimpleLoading(), locale);
				} catch (Exception e) {
					listOfError.add(e.getMessage());
					e.printStackTrace();
				}
			});
			if (Utilities.isNotEmpty(listOfError)) {
				Object[] objArray = listOfError.stream().distinct().toArray();
				throw new RuntimeException(StringUtils.join(objArray, ", "));
			}
			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setItems(itemsDto);
			response.setHasError(false);
			response.setHttpCode(HttpStatus.OK.value());
			response.setStatus(status);
		}

		log.info("----end update JournalAudit-----");
		return response;
	}

	/**
	 * delete JournalAudit by using JournalAuditDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<JournalAuditDto> delete(Request<JournalAuditDto> request, Locale locale)  {
		log.info("----begin delete JournalAudit-----");

		Response<JournalAuditDto> response = new Response<JournalAuditDto>();
		List<JournalAudit>        items    = new ArrayList<JournalAudit>();
			
		for (JournalAuditDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la journalAudit existe
			JournalAudit existingEntity = null;
			existingEntity = journalAuditRepository.findOne(dto.getId(), false);
			if (existingEntity == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("journalAudit -> " + dto.getId(), locale));
			}

			// -----------------------------------------------------------------------
			// ----------- CHECK IF DATA IS USED
			// -----------------------------------------------------------------------



			existingEntity.setDeletedBy(request.getUser());
			existingEntity.setIsDeleted(true);
			items.add(existingEntity);
		}

		if (!items.isEmpty()) {
			// supprimer les donnees en base
			journalAuditRepository.saveAll((Iterable<JournalAudit>) items);

			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setHasError(false);
			response.setHttpCode(HttpStatus.OK.value());
			response.setStatus(status);
		}

		log.info("----end delete JournalAudit-----");
		return response;
	}

	/**
	 * get JournalAudit by using JournalAuditDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<JournalAuditDto> getByCriteria(Request<JournalAuditDto> request, Locale locale)  throws Exception {
		log.info("----begin get JournalAudit-----");

		Response<JournalAuditDto> response = new Response<JournalAuditDto>();
		List<JournalAudit> items 			 = journalAuditRepository.getByCriteria(request, em, locale);

		if (items != null && !items.isEmpty()) {
			List<JournalAuditDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? JournalAuditTransformer.INSTANCE.toLiteDtos(items) : JournalAuditTransformer.INSTANCE.toDtos(items);

			final int size = items.size();
			List<String>  listOfError      = Collections.synchronizedList(new ArrayList<String>());
			itemsDto.parallelStream().forEach(dto -> {
				try {
					dto = getFullInfos(dto, size, request.getIsSimpleLoading(), locale);
				} catch (Exception e) {
					listOfError.add(e.getMessage());
					e.printStackTrace();
				}
			});
			if (Utilities.isNotEmpty(listOfError)) {
				Object[] objArray = listOfError.stream().distinct().toArray();
				throw new RuntimeException(StringUtils.join(objArray, ", "));
			}
			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setItems(itemsDto);
			response.setHasError(false);
			response.setHttpCode(HttpStatus.OK.value());
			response.setStatus(status);
			response.setCount(journalAuditRepository.count(request, em, locale));
			response.setHasError(false);
		} else {
			response.setStatus(functionalError.DATA_EMPTY("journalAudit", locale));
			response.setHasError(false);
			return response;
		}

		log.info("----end get JournalAudit-----");
		return response;
	}

	/**
	 * get full JournalAuditDto by using JournalAudit as object.
	 * 
	 * @param dto
	 * @param size
	 * @param isSimpleLoading
	 * @param locale
	 * @return
	 * @throws Exception
	 */
	public JournalAuditDto getFullInfos(JournalAuditDto dto, Integer size, Boolean isSimpleLoading, Locale locale) throws Exception {
		// put code here

		if (Utilities.isTrue(isSimpleLoading)) {
			return dto;
		}
		if (size > 1) {
			return dto;
		}

		return dto;
	}

	public Response<JournalAuditDto> custom(Request<JournalAuditDto> request, Locale locale) {
		log.info("----begin custom JournalAuditDto-----");
		Response<JournalAuditDto> response = new Response<JournalAuditDto>();
		
		response.setHasError(false);
		response.setCount(1L);
		response.setItems(Arrays.asList(new JournalAuditDto()));
		log.info("----end custom JournalAuditDto-----");
		return response;
	}
}
