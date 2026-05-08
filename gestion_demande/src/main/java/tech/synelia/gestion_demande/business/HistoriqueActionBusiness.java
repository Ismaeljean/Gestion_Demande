                                                            													
/*
 * Java business for entity table historique_action 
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
import tech.synelia.gestion_demande.dao.entity.HistoriqueAction;
import tech.synelia.gestion_demande.dao.entity.User;
import tech.synelia.gestion_demande.dao.entity.Demande;
import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.*;

/**
BUSINESS for table "historique_action"
 * 
 * @author Geo
 *
 */
@Log
@Component
public class HistoriqueActionBusiness implements IBasicBusiness<Request<HistoriqueActionDto>, Response<HistoriqueActionDto>> {

	private Response<HistoriqueActionDto> response;
	@Autowired
	private HistoriqueActionRepository historiqueActionRepository;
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

	public HistoriqueActionBusiness() {
		dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	}
	
	/**
	 * create HistoriqueAction by using HistoriqueActionDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<HistoriqueActionDto> create(Request<HistoriqueActionDto> request, Locale locale)  throws ParseException {
		log.info("----begin create HistoriqueAction-----");

		Response<HistoriqueActionDto> response = new Response<HistoriqueActionDto>();
		List<HistoriqueAction>        items    = new ArrayList<HistoriqueAction>();
			
		for (HistoriqueActionDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("action", dto.getAction());
			fieldsToVerify.put("dateAction", dto.getDateAction());
			fieldsToVerify.put("commentaire", dto.getCommentaire());
			fieldsToVerify.put("demandeId", dto.getDemandeId());
			fieldsToVerify.put("userId", dto.getUserId());
			// fieldsToVerify.put("deletedBy", dto.getDeletedBy());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verify if historiqueAction to insert do not exist
			HistoriqueAction existingEntity = null;
			if (existingEntity != null) {
				throw new InternalErrorException(functionalError.DATA_EXIST("historiqueAction id -> " + dto.getId(), locale));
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
				HistoriqueAction entityToSave = null;
			entityToSave = HistoriqueActionTransformer.INSTANCE.toEntity(dto, existingUser, existingDemande);
			entityToSave.setCreatedBy(request.getUser());
			entityToSave.setCreatedAt(Utilities.getCurrentDate());
			entityToSave.setIsDeleted(false);
			items.add(entityToSave);
		}

		if (!items.isEmpty()) {
			List<HistoriqueAction> itemsSaved = null;
			// inserer les donnees en base de donnees
			itemsSaved = historiqueActionRepository.saveAll((Iterable<HistoriqueAction>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("historiqueAction", locale));
			}
			List<HistoriqueActionDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? HistoriqueActionTransformer.INSTANCE.toLiteDtos(itemsSaved) : HistoriqueActionTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end create HistoriqueAction-----");
		return response;
	}

	/**
	 * update HistoriqueAction by using HistoriqueActionDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<HistoriqueActionDto> update(Request<HistoriqueActionDto> request, Locale locale)  throws ParseException {
		log.info("----begin update HistoriqueAction-----");

		Response<HistoriqueActionDto> response = new Response<HistoriqueActionDto>();
		List<HistoriqueAction>        items    = new ArrayList<HistoriqueAction>();
			
		for (HistoriqueActionDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la historiqueAction existe
			HistoriqueAction entityToSave = null;
			entityToSave = historiqueActionRepository.findOne(dto.getId(), false);
			if (entityToSave == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("historiqueAction id -> " + dto.getId(), locale));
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
			if (Utilities.notBlank(dto.getAction())) {
				entityToSave.setAction(dto.getAction());
			}
			if (Utilities.notBlank(dto.getDateAction())) {
				entityToSave.setDateAction(dateFormat.parse(dto.getDateAction()));
			}
			if (Utilities.notBlank(dto.getCommentaire())) {
				entityToSave.setCommentaire(dto.getCommentaire());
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
			List<HistoriqueAction> itemsSaved = null;
			// maj les donnees en base
			itemsSaved = historiqueActionRepository.saveAll((Iterable<HistoriqueAction>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("historiqueAction", locale));
			}
			List<HistoriqueActionDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? HistoriqueActionTransformer.INSTANCE.toLiteDtos(itemsSaved) : HistoriqueActionTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end update HistoriqueAction-----");
		return response;
	}

	/**
	 * delete HistoriqueAction by using HistoriqueActionDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<HistoriqueActionDto> delete(Request<HistoriqueActionDto> request, Locale locale)  {
		log.info("----begin delete HistoriqueAction-----");

		Response<HistoriqueActionDto> response = new Response<HistoriqueActionDto>();
		List<HistoriqueAction>        items    = new ArrayList<HistoriqueAction>();
			
		for (HistoriqueActionDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la historiqueAction existe
			HistoriqueAction existingEntity = null;
			existingEntity = historiqueActionRepository.findOne(dto.getId(), false);
			if (existingEntity == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("historiqueAction -> " + dto.getId(), locale));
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
			historiqueActionRepository.saveAll((Iterable<HistoriqueAction>) items);

			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setHasError(false);
			response.setHttpCode(HttpStatus.OK.value());
			response.setStatus(status);
		}

		log.info("----end delete HistoriqueAction-----");
		return response;
	}

	/**
	 * get HistoriqueAction by using HistoriqueActionDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<HistoriqueActionDto> getByCriteria(Request<HistoriqueActionDto> request, Locale locale)  throws Exception {
		log.info("----begin get HistoriqueAction-----");

		Response<HistoriqueActionDto> response = new Response<HistoriqueActionDto>();
		List<HistoriqueAction> items 			 = historiqueActionRepository.getByCriteria(request, em, locale);

		if (items != null && !items.isEmpty()) {
			List<HistoriqueActionDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? HistoriqueActionTransformer.INSTANCE.toLiteDtos(items) : HistoriqueActionTransformer.INSTANCE.toDtos(items);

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
			response.setCount(historiqueActionRepository.count(request, em, locale));
			response.setHasError(false);
		} else {
			response.setStatus(functionalError.DATA_EMPTY("historiqueAction", locale));
			response.setHasError(false);
			return response;
		}

		log.info("----end get HistoriqueAction-----");
		return response;
	}

	/**
	 * get full HistoriqueActionDto by using HistoriqueAction as object.
	 * 
	 * @param dto
	 * @param size
	 * @param isSimpleLoading
	 * @param locale
	 * @return
	 * @throws Exception
	 */
	public HistoriqueActionDto getFullInfos(HistoriqueActionDto dto, Integer size, Boolean isSimpleLoading, Locale locale) throws Exception {
		// put code here

		if (Utilities.isTrue(isSimpleLoading)) {
			return dto;
		}
		if (size > 1) {
			return dto;
		}

		return dto;
	}

	public Response<HistoriqueActionDto> custom(Request<HistoriqueActionDto> request, Locale locale) {
		log.info("----begin custom HistoriqueActionDto-----");
		Response<HistoriqueActionDto> response = new Response<HistoriqueActionDto>();
		
		response.setHasError(false);
		response.setCount(1L);
		response.setItems(Arrays.asList(new HistoriqueActionDto()));
		log.info("----end custom HistoriqueActionDto-----");
		return response;
	}
}
