                                                                        																
/*
 * Java business for entity table etape_validation 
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
import tech.synelia.gestion_demande.dao.entity.EtapeValidation;
import tech.synelia.gestion_demande.dao.entity.Demande;
import tech.synelia.gestion_demande.dao.entity.User;
import tech.synelia.gestion_demande.dao.entity.EtapeWorkflow;
import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.*;

/**
BUSINESS for table "etape_validation"
 * 
 * @author Geo
 *
 */
@Log
@Component
public class EtapeValidationBusiness implements IBasicBusiness<Request<EtapeValidationDto>, Response<EtapeValidationDto>> {

	private Response<EtapeValidationDto> response;
	@Autowired
	private EtapeValidationRepository etapeValidationRepository;
	@Autowired
	private DemandeRepository demandeRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private EtapeWorkflowRepository etapeWorkflowRepository;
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

	public EtapeValidationBusiness() {
		dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	}
	
	/**
	 * create EtapeValidation by using EtapeValidationDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<EtapeValidationDto> create(Request<EtapeValidationDto> request, Locale locale)  throws ParseException {
		log.info("----begin create EtapeValidation-----");

		Response<EtapeValidationDto> response = new Response<EtapeValidationDto>();
		List<EtapeValidation>        items    = new ArrayList<EtapeValidation>();
			
		for (EtapeValidationDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("niveau", dto.getNiveau());
			fieldsToVerify.put("statut", dto.getStatut());
			fieldsToVerify.put("dateDebut", dto.getDateDebut());
			fieldsToVerify.put("dateFin", dto.getDateFin());
			fieldsToVerify.put("commentaire", dto.getCommentaire());
			fieldsToVerify.put("demandeId", dto.getDemandeId());
			fieldsToVerify.put("etapeWorkflowId", dto.getEtapeWorkflowId());
			fieldsToVerify.put("userId", dto.getUserId());
			// fieldsToVerify.put("deletedBy", dto.getDeletedBy());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verify if etapeValidation to insert do not exist
			EtapeValidation existingEntity = null;
			if (existingEntity != null) {
				throw new InternalErrorException(functionalError.DATA_EXIST("etapeValidation id -> " + dto.getId(), locale));
			}

			// Verify if demande exist
			Demande existingDemande = null;
			if (dto.getDemandeId() != null && dto.getDemandeId() > 0){
				existingDemande = demandeRepository.findOne(dto.getDemandeId(), false);
				if (existingDemande == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("demande demandeId -> " + dto.getDemandeId(), locale));
				}
			}
			// Verify if user exist
			User existingUser = null;
			if (dto.getUserId() != null && dto.getUserId() > 0){
				existingUser = userRepository.findOne(dto.getUserId(), false);
				if (existingUser == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("user userId -> " + dto.getUserId(), locale));
				}
			}
			// Verify if etapeWorkflow exist
			EtapeWorkflow existingEtapeWorkflow = null;
			if (dto.getEtapeWorkflowId() != null && dto.getEtapeWorkflowId() > 0){
				existingEtapeWorkflow = etapeWorkflowRepository.findOne(dto.getEtapeWorkflowId(), false);
				if (existingEtapeWorkflow == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("etapeWorkflow etapeWorkflowId -> " + dto.getEtapeWorkflowId(), locale));
				}
			}
				EtapeValidation entityToSave = null;
			entityToSave = EtapeValidationTransformer.INSTANCE.toEntity(dto, existingDemande, existingUser, existingEtapeWorkflow);
			entityToSave.setCreatedBy(request.getUser());
			entityToSave.setCreatedAt(Utilities.getCurrentDate());
			entityToSave.setIsDeleted(false);
			items.add(entityToSave);
		}

		if (!items.isEmpty()) {
			List<EtapeValidation> itemsSaved = null;
			// inserer les donnees en base de donnees
			itemsSaved = etapeValidationRepository.saveAll((Iterable<EtapeValidation>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("etapeValidation", locale));
			}
			List<EtapeValidationDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? EtapeValidationTransformer.INSTANCE.toLiteDtos(itemsSaved) : EtapeValidationTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end create EtapeValidation-----");
		return response;
	}

	/**
	 * update EtapeValidation by using EtapeValidationDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<EtapeValidationDto> update(Request<EtapeValidationDto> request, Locale locale)  throws ParseException {
		log.info("----begin update EtapeValidation-----");

		Response<EtapeValidationDto> response = new Response<EtapeValidationDto>();
		List<EtapeValidation>        items    = new ArrayList<EtapeValidation>();
			
		for (EtapeValidationDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la etapeValidation existe
			EtapeValidation entityToSave = null;
			entityToSave = etapeValidationRepository.findOne(dto.getId(), false);
			if (entityToSave == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("etapeValidation id -> " + dto.getId(), locale));
			}

			// Verify if demande exist
			if (dto.getDemandeId() != null && dto.getDemandeId() > 0){
				Demande existingDemande = demandeRepository.findOne(dto.getDemandeId(), false);
				if (existingDemande == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("demande demandeId -> " + dto.getDemandeId(), locale));
				}
				entityToSave.setDemande(existingDemande);
			}
			// Verify if user exist
			if (dto.getUserId() != null && dto.getUserId() > 0){
				User existingUser = userRepository.findOne(dto.getUserId(), false);
				if (existingUser == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("user userId -> " + dto.getUserId(), locale));
				}
				entityToSave.setUser(existingUser);
			}
			// Verify if etapeWorkflow exist
			if (dto.getEtapeWorkflowId() != null && dto.getEtapeWorkflowId() > 0){
				EtapeWorkflow existingEtapeWorkflow = etapeWorkflowRepository.findOne(dto.getEtapeWorkflowId(), false);
				if (existingEtapeWorkflow == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("etapeWorkflow etapeWorkflowId -> " + dto.getEtapeWorkflowId(), locale));
				}
				entityToSave.setEtapeWorkflow(existingEtapeWorkflow);
			}
			if (dto.getNiveau() != null && dto.getNiveau() > 0) {
				entityToSave.setNiveau(dto.getNiveau());
			}
			if (Utilities.notBlank(dto.getStatut())) {
				entityToSave.setStatut(dto.getStatut());
			}
			if (Utilities.notBlank(dto.getDateDebut())) {
				entityToSave.setDateDebut(dateFormat.parse(dto.getDateDebut()));
			}
			if (Utilities.notBlank(dto.getDateFin())) {
				entityToSave.setDateFin(dateFormat.parse(dto.getDateFin()));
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
			List<EtapeValidation> itemsSaved = null;
			// maj les donnees en base
			itemsSaved = etapeValidationRepository.saveAll((Iterable<EtapeValidation>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("etapeValidation", locale));
			}
			List<EtapeValidationDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? EtapeValidationTransformer.INSTANCE.toLiteDtos(itemsSaved) : EtapeValidationTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end update EtapeValidation-----");
		return response;
	}

	/**
	 * delete EtapeValidation by using EtapeValidationDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<EtapeValidationDto> delete(Request<EtapeValidationDto> request, Locale locale)  {
		log.info("----begin delete EtapeValidation-----");

		Response<EtapeValidationDto> response = new Response<EtapeValidationDto>();
		List<EtapeValidation>        items    = new ArrayList<EtapeValidation>();
			
		for (EtapeValidationDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la etapeValidation existe
			EtapeValidation existingEntity = null;
			existingEntity = etapeValidationRepository.findOne(dto.getId(), false);
			if (existingEntity == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("etapeValidation -> " + dto.getId(), locale));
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
			etapeValidationRepository.saveAll((Iterable<EtapeValidation>) items);

			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setHasError(false);
			response.setHttpCode(HttpStatus.OK.value());
			response.setStatus(status);
		}

		log.info("----end delete EtapeValidation-----");
		return response;
	}

	/**
	 * get EtapeValidation by using EtapeValidationDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<EtapeValidationDto> getByCriteria(Request<EtapeValidationDto> request, Locale locale)  throws Exception {
		log.info("----begin get EtapeValidation-----");

		Response<EtapeValidationDto> response = new Response<EtapeValidationDto>();
		List<EtapeValidation> items 			 = etapeValidationRepository.getByCriteria(request, em, locale);

		if (items != null && !items.isEmpty()) {
			List<EtapeValidationDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? EtapeValidationTransformer.INSTANCE.toLiteDtos(items) : EtapeValidationTransformer.INSTANCE.toDtos(items);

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
			response.setCount(etapeValidationRepository.count(request, em, locale));
			response.setHasError(false);
		} else {
			response.setStatus(functionalError.DATA_EMPTY("etapeValidation", locale));
			response.setHasError(false);
			return response;
		}

		log.info("----end get EtapeValidation-----");
		return response;
	}

	/**
	 * get full EtapeValidationDto by using EtapeValidation as object.
	 * 
	 * @param dto
	 * @param size
	 * @param isSimpleLoading
	 * @param locale
	 * @return
	 * @throws Exception
	 */
	public EtapeValidationDto getFullInfos(EtapeValidationDto dto, Integer size, Boolean isSimpleLoading, Locale locale) throws Exception {
		// put code here

		if (Utilities.isTrue(isSimpleLoading)) {
			return dto;
		}
		if (size > 1) {
			return dto;
		}

		return dto;
	}

	public Response<EtapeValidationDto> custom(Request<EtapeValidationDto> request, Locale locale) {
		log.info("----begin custom EtapeValidationDto-----");
		Response<EtapeValidationDto> response = new Response<EtapeValidationDto>();
		
		response.setHasError(false);
		response.setCount(1L);
		response.setItems(Arrays.asList(new EtapeValidationDto()));
		log.info("----end custom EtapeValidationDto-----");
		return response;
	}
}
