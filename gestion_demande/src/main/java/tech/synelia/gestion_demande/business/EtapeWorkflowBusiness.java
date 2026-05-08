                                                                														
/*
 * Java business for entity table etape_workflow 
 * Created on 2025-08-18 ( Time 17:20:43 )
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
import tech.synelia.gestion_demande.dao.entity.EtapeWorkflow;
import tech.synelia.gestion_demande.dao.entity.TypeDocument;
import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.*;

/**
BUSINESS for table "etape_workflow"
 * 
 * @author Geo
 *
 */
@Log
@Component
public class EtapeWorkflowBusiness implements IBasicBusiness<Request<EtapeWorkflowDto>, Response<EtapeWorkflowDto>> {

	private Response<EtapeWorkflowDto> response;
	@Autowired
	private EtapeWorkflowRepository etapeWorkflowRepository;
	@Autowired
	private EtapeValidationRepository etapeValidationRepository;
	@Autowired
	private TypeDocumentRepository typeDocumentRepository;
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

	public EtapeWorkflowBusiness() {
		dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	}
	
	/**
	 * create EtapeWorkflow by using EtapeWorkflowDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<EtapeWorkflowDto> create(Request<EtapeWorkflowDto> request, Locale locale)  throws ParseException {
		log.info("----begin create EtapeWorkflow-----");

		Response<EtapeWorkflowDto> response = new Response<EtapeWorkflowDto>();
		List<EtapeWorkflow>        items    = new ArrayList<EtapeWorkflow>();
			
		for (EtapeWorkflowDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("niveau", dto.getNiveau());
			fieldsToVerify.put("nom", dto.getNom());
			fieldsToVerify.put("delaiMaxJours", dto.getDelaiMaxJours());
			// fieldsToVerify.put("critere", dto.getCritere());
			fieldsToVerify.put("roleValidateur", dto.getRoleValidateur());
			fieldsToVerify.put("typeDocumentId", dto.getTypeDocumentId());
			// fieldsToVerify.put("deletedBy", dto.getDeletedBy());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verify if etapeWorkflow to insert do not exist
			EtapeWorkflow existingEntity = null;
			if (existingEntity != null) {
				throw new InternalErrorException(functionalError.DATA_EXIST("etapeWorkflow id -> " + dto.getId(), locale));
			}

			// Verify if typeDocument exist
			TypeDocument existingTypeDocument = null;
			if (dto.getTypeDocumentId() != null && dto.getTypeDocumentId() > 0){
				existingTypeDocument = typeDocumentRepository.findOne(dto.getTypeDocumentId(), false);
				if (existingTypeDocument == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("typeDocument typeDocumentId -> " + dto.getTypeDocumentId(), locale));
				}
			}
				EtapeWorkflow entityToSave = null;
			entityToSave = EtapeWorkflowTransformer.INSTANCE.toEntity(dto, existingTypeDocument);
			entityToSave.setCreatedBy(request.getUser());
			entityToSave.setCreatedAt(Utilities.getCurrentDate());
			entityToSave.setIsDeleted(false);
			items.add(entityToSave);
		}

		if (!items.isEmpty()) {
			List<EtapeWorkflow> itemsSaved = null;
			// inserer les donnees en base de donnees
			itemsSaved = etapeWorkflowRepository.saveAll((Iterable<EtapeWorkflow>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("etapeWorkflow", locale));
			}
			List<EtapeWorkflowDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? EtapeWorkflowTransformer.INSTANCE.toLiteDtos(itemsSaved) : EtapeWorkflowTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end create EtapeWorkflow-----");
		return response;
	}

	/**
	 * update EtapeWorkflow by using EtapeWorkflowDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<EtapeWorkflowDto> update(Request<EtapeWorkflowDto> request, Locale locale)  throws ParseException {
		log.info("----begin update EtapeWorkflow-----");

		Response<EtapeWorkflowDto> response = new Response<EtapeWorkflowDto>();
		List<EtapeWorkflow>        items    = new ArrayList<EtapeWorkflow>();
			
		for (EtapeWorkflowDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la etapeWorkflow existe
			EtapeWorkflow entityToSave = null;
			entityToSave = etapeWorkflowRepository.findOne(dto.getId(), false);
			if (entityToSave == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("etapeWorkflow id -> " + dto.getId(), locale));
			}

			// Verify if typeDocument exist
			if (dto.getTypeDocumentId() != null && dto.getTypeDocumentId() > 0){
				TypeDocument existingTypeDocument = typeDocumentRepository.findOne(dto.getTypeDocumentId(), false);
				if (existingTypeDocument == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("typeDocument typeDocumentId -> " + dto.getTypeDocumentId(), locale));
				}
				entityToSave.setTypeDocument(existingTypeDocument);
			}
			if (dto.getNiveau() != null && dto.getNiveau() > 0) {
				entityToSave.setNiveau(dto.getNiveau());
			}
			if (Utilities.notBlank(dto.getNom())) {
				entityToSave.setNom(dto.getNom());
			}
			if (dto.getDelaiMaxJours() != null && dto.getDelaiMaxJours() > 0) {
				entityToSave.setDelaiMaxJours(dto.getDelaiMaxJours());
			}
			if (Utilities.notBlank(dto.getCritere())) {
				entityToSave.setCritere(dto.getCritere());
			}
			if (Utilities.notBlank(dto.getRoleValidateur())) {
				entityToSave.setRoleValidateur(dto.getRoleValidateur());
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
			List<EtapeWorkflow> itemsSaved = null;
			// maj les donnees en base
			itemsSaved = etapeWorkflowRepository.saveAll((Iterable<EtapeWorkflow>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("etapeWorkflow", locale));
			}
			List<EtapeWorkflowDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? EtapeWorkflowTransformer.INSTANCE.toLiteDtos(itemsSaved) : EtapeWorkflowTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end update EtapeWorkflow-----");
		return response;
	}

	/**
	 * delete EtapeWorkflow by using EtapeWorkflowDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<EtapeWorkflowDto> delete(Request<EtapeWorkflowDto> request, Locale locale)  {
		log.info("----begin delete EtapeWorkflow-----");

		Response<EtapeWorkflowDto> response = new Response<EtapeWorkflowDto>();
		List<EtapeWorkflow>        items    = new ArrayList<EtapeWorkflow>();
			
		for (EtapeWorkflowDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la etapeWorkflow existe
			EtapeWorkflow existingEntity = null;
			existingEntity = etapeWorkflowRepository.findOne(dto.getId(), false);
			if (existingEntity == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("etapeWorkflow -> " + dto.getId(), locale));
			}

			// -----------------------------------------------------------------------
			// ----------- CHECK IF DATA IS USED
			// -----------------------------------------------------------------------

			// etapeValidation
			List<EtapeValidation> listOfEtapeValidation = etapeValidationRepository.findByEtapeWorkflowId(existingEntity.getId(), false);
			if (listOfEtapeValidation != null && !listOfEtapeValidation.isEmpty()){
				throw new InternalErrorException(functionalError.DATA_NOT_DELETABLE("(" + listOfEtapeValidation.size() + ")", locale));
			}


			existingEntity.setDeletedBy(request.getUser());
			existingEntity.setIsDeleted(true);
			items.add(existingEntity);
		}

		if (!items.isEmpty()) {
			// supprimer les donnees en base
			etapeWorkflowRepository.saveAll((Iterable<EtapeWorkflow>) items);

			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setHasError(false);
			response.setHttpCode(HttpStatus.OK.value());
			response.setStatus(status);
		}

		log.info("----end delete EtapeWorkflow-----");
		return response;
	}

	/**
	 * get EtapeWorkflow by using EtapeWorkflowDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<EtapeWorkflowDto> getByCriteria(Request<EtapeWorkflowDto> request, Locale locale)  throws Exception {
		log.info("----begin get EtapeWorkflow-----");

		Response<EtapeWorkflowDto> response = new Response<EtapeWorkflowDto>();
		List<EtapeWorkflow> items 			 = etapeWorkflowRepository.getByCriteria(request, em, locale);

		if (items != null && !items.isEmpty()) {
			List<EtapeWorkflowDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? EtapeWorkflowTransformer.INSTANCE.toLiteDtos(items) : EtapeWorkflowTransformer.INSTANCE.toDtos(items);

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
			response.setCount(etapeWorkflowRepository.count(request, em, locale));
			response.setHasError(false);
		} else {
			response.setStatus(functionalError.DATA_EMPTY("etapeWorkflow", locale));
			response.setHasError(false);
			return response;
		}

		log.info("----end get EtapeWorkflow-----");
		return response;
	}

	/**
	 * get full EtapeWorkflowDto by using EtapeWorkflow as object.
	 * 
	 * @param dto
	 * @param size
	 * @param isSimpleLoading
	 * @param locale
	 * @return
	 * @throws Exception
	 */
	public EtapeWorkflowDto getFullInfos(EtapeWorkflowDto dto, Integer size, Boolean isSimpleLoading, Locale locale) throws Exception {
		// put code here

		if (Utilities.isTrue(isSimpleLoading)) {
			return dto;
		}
		if (size > 1) {
			return dto;
		}

		return dto;
	}

	public Response<EtapeWorkflowDto> custom(Request<EtapeWorkflowDto> request, Locale locale) {
		log.info("----begin custom EtapeWorkflowDto-----");
		Response<EtapeWorkflowDto> response = new Response<EtapeWorkflowDto>();
		
		response.setHasError(false);
		response.setCount(1L);
		response.setItems(Arrays.asList(new EtapeWorkflowDto()));
		log.info("----end custom EtapeWorkflowDto-----");
		return response;
	}
}
