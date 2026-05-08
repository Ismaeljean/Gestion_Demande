                                                                    															
/*
 * Java business for entity table notification 
 * Created on 2025-08-18 ( Time 17:20:45 )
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
import tech.synelia.gestion_demande.dao.entity.Notification;
import tech.synelia.gestion_demande.dao.entity.User;
import tech.synelia.gestion_demande.dao.entity.Demande;
import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.*;

/**
BUSINESS for table "notification"
 * 
 * @author Geo
 *
 */
@Log
@Component
public class NotificationBusiness implements IBasicBusiness<Request<NotificationDto>, Response<NotificationDto>> {

	private Response<NotificationDto> response;
	@Autowired
	private NotificationRepository notificationRepository;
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

	public NotificationBusiness() {
		dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	}
	
	/**
	 * create Notification by using NotificationDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<NotificationDto> create(Request<NotificationDto> request, Locale locale)  throws ParseException {
		log.info("----begin create Notification-----");

		Response<NotificationDto> response = new Response<NotificationDto>();
		List<Notification>        items    = new ArrayList<Notification>();
			
		for (NotificationDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("canal", dto.getCanal());
			fieldsToVerify.put("type", dto.getType());
			fieldsToVerify.put("message", dto.getMessage());
			fieldsToVerify.put("statutEnvoi", dto.getStatutEnvoi());
			fieldsToVerify.put("dateEnvoi", dto.getDateEnvoi());
			fieldsToVerify.put("demandeId", dto.getDemandeId());
			fieldsToVerify.put("userId", dto.getUserId());
			// fieldsToVerify.put("deletedBy", dto.getDeletedBy());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verify if notification to insert do not exist
			Notification existingEntity = null;
			if (existingEntity != null) {
				throw new InternalErrorException(functionalError.DATA_EXIST("notification id -> " + dto.getId(), locale));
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
				Notification entityToSave = null;
			entityToSave = NotificationTransformer.INSTANCE.toEntity(dto, existingUser, existingDemande);
			entityToSave.setCreatedBy(request.getUser());
			entityToSave.setCreatedAt(Utilities.getCurrentDate());
			entityToSave.setIsDeleted(false);
			items.add(entityToSave);
		}

		if (!items.isEmpty()) {
			List<Notification> itemsSaved = null;
			// inserer les donnees en base de donnees
			itemsSaved = notificationRepository.saveAll((Iterable<Notification>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("notification", locale));
			}
			List<NotificationDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? NotificationTransformer.INSTANCE.toLiteDtos(itemsSaved) : NotificationTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end create Notification-----");
		return response;
	}

	/**
	 * update Notification by using NotificationDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<NotificationDto> update(Request<NotificationDto> request, Locale locale)  throws ParseException {
		log.info("----begin update Notification-----");

		Response<NotificationDto> response = new Response<NotificationDto>();
		List<Notification>        items    = new ArrayList<Notification>();
			
		for (NotificationDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la notification existe
			Notification entityToSave = null;
			entityToSave = notificationRepository.findOne(dto.getId(), false);
			if (entityToSave == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("notification id -> " + dto.getId(), locale));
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
			if (Utilities.notBlank(dto.getCanal())) {
				entityToSave.setCanal(dto.getCanal());
			}
			if (Utilities.notBlank(dto.getType())) {
				entityToSave.setType(dto.getType());
			}
			if (Utilities.notBlank(dto.getMessage())) {
				entityToSave.setMessage(dto.getMessage());
			}
			if (Utilities.notBlank(dto.getStatutEnvoi())) {
				entityToSave.setStatutEnvoi(dto.getStatutEnvoi());
			}
			if (Utilities.notBlank(dto.getDateEnvoi())) {
				entityToSave.setDateEnvoi(dateFormat.parse(dto.getDateEnvoi()));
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
			List<Notification> itemsSaved = null;
			// maj les donnees en base
			itemsSaved = notificationRepository.saveAll((Iterable<Notification>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("notification", locale));
			}
			List<NotificationDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? NotificationTransformer.INSTANCE.toLiteDtos(itemsSaved) : NotificationTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end update Notification-----");
		return response;
	}

	/**
	 * delete Notification by using NotificationDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<NotificationDto> delete(Request<NotificationDto> request, Locale locale)  {
		log.info("----begin delete Notification-----");

		Response<NotificationDto> response = new Response<NotificationDto>();
		List<Notification>        items    = new ArrayList<Notification>();
			
		for (NotificationDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la notification existe
			Notification existingEntity = null;
			existingEntity = notificationRepository.findOne(dto.getId(), false);
			if (existingEntity == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("notification -> " + dto.getId(), locale));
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
			notificationRepository.saveAll((Iterable<Notification>) items);

			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setHasError(false);
			response.setHttpCode(HttpStatus.OK.value());
			response.setStatus(status);
		}

		log.info("----end delete Notification-----");
		return response;
	}

	/**
	 * get Notification by using NotificationDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<NotificationDto> getByCriteria(Request<NotificationDto> request, Locale locale)  throws Exception {
		log.info("----begin get Notification-----");

		Response<NotificationDto> response = new Response<NotificationDto>();
		List<Notification> items 			 = notificationRepository.getByCriteria(request, em, locale);

		if (items != null && !items.isEmpty()) {
			List<NotificationDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? NotificationTransformer.INSTANCE.toLiteDtos(items) : NotificationTransformer.INSTANCE.toDtos(items);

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
			response.setCount(notificationRepository.count(request, em, locale));
			response.setHasError(false);
		} else {
			response.setStatus(functionalError.DATA_EMPTY("notification", locale));
			response.setHasError(false);
			return response;
		}

		log.info("----end get Notification-----");
		return response;
	}

	/**
	 * get full NotificationDto by using Notification as object.
	 * 
	 * @param dto
	 * @param size
	 * @param isSimpleLoading
	 * @param locale
	 * @return
	 * @throws Exception
	 */
	public NotificationDto getFullInfos(NotificationDto dto, Integer size, Boolean isSimpleLoading, Locale locale) throws Exception {
		// put code here

		if (Utilities.isTrue(isSimpleLoading)) {
			return dto;
		}
		if (size > 1) {
			return dto;
		}

		return dto;
	}

	public Response<NotificationDto> custom(Request<NotificationDto> request, Locale locale) {
		log.info("----begin custom NotificationDto-----");
		Response<NotificationDto> response = new Response<NotificationDto>();
		
		response.setHasError(false);
		response.setCount(1L);
		response.setItems(Arrays.asList(new NotificationDto()));
		log.info("----end custom NotificationDto-----");
		return response;
	}
}
