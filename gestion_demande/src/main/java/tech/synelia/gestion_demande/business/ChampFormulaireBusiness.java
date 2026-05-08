                                                                        																
/*
 * Java business for entity table champ_formulaire 
 * Created on 2025-08-18 ( Time 17:20:41 )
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
import tech.synelia.gestion_demande.dao.entity.ChampFormulaire;
import tech.synelia.gestion_demande.dao.entity.TypeDocument;
import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.*;

/**
BUSINESS for table "champ_formulaire"
 * 
 * @author Geo
 *
 */
@Log
@Component
public class ChampFormulaireBusiness implements IBasicBusiness<Request<ChampFormulaireDto>, Response<ChampFormulaireDto>> {

	private Response<ChampFormulaireDto> response;
	@Autowired
	private ChampFormulaireRepository champFormulaireRepository;
	@Autowired
	private TypeDocumentRepository typeDocumentRepository;
	@Autowired
	private ValeurChampRepository valeurChampRepository;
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

	public ChampFormulaireBusiness() {
		dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	}
	
	/**
	 * create ChampFormulaire by using ChampFormulaireDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<ChampFormulaireDto> create(Request<ChampFormulaireDto> request, Locale locale)  throws ParseException {
		log.info("----begin create ChampFormulaire-----");

		Response<ChampFormulaireDto> response = new Response<ChampFormulaireDto>();
		List<ChampFormulaire>        items    = new ArrayList<ChampFormulaire>();
			
		for (ChampFormulaireDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("nom", dto.getNom());
			fieldsToVerify.put("typeChamp", dto.getTypeChamp());
			fieldsToVerify.put("typeDocumentId", dto.getTypeDocumentId());
			// fieldsToVerify.put("obligatoire", dto.getObligatoire());
			// fieldsToVerify.put("formatValidation", dto.getFormatValidation());
			// fieldsToVerify.put("contraintes", dto.getContraintes());
			// fieldsToVerify.put("ordreAffichage", dto.getOrdreAffichage());
			// fieldsToVerify.put("valeurDefaut", dto.getValeurDefaut());
			// fieldsToVerify.put("deletedBy", dto.getDeletedBy());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verify if champFormulaire to insert do not exist
			ChampFormulaire existingEntity = null;
			if (existingEntity != null) {
				throw new InternalErrorException(functionalError.DATA_EXIST("champFormulaire id -> " + dto.getId(), locale));
			}

			// Verify if typeDocument exist
			TypeDocument existingTypeDocument = null;
			if (dto.getTypeDocumentId() != null && dto.getTypeDocumentId() > 0){
				existingTypeDocument = typeDocumentRepository.findOne(dto.getTypeDocumentId(), false);
				if (existingTypeDocument == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("typeDocument typeDocumentId -> " + dto.getTypeDocumentId(), locale));
				}
			}
				ChampFormulaire entityToSave = null;
			entityToSave = ChampFormulaireTransformer.INSTANCE.toEntity(dto, existingTypeDocument);
			entityToSave.setCreatedBy(request.getUser());
			entityToSave.setCreatedAt(Utilities.getCurrentDate());
			entityToSave.setIsDeleted(false);
			items.add(entityToSave);
		}

		if (!items.isEmpty()) {
			List<ChampFormulaire> itemsSaved = null;
			// inserer les donnees en base de donnees
			itemsSaved = champFormulaireRepository.saveAll((Iterable<ChampFormulaire>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("champFormulaire", locale));
			}
			List<ChampFormulaireDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? ChampFormulaireTransformer.INSTANCE.toLiteDtos(itemsSaved) : ChampFormulaireTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end create ChampFormulaire-----");
		return response;
	}

	/**
	 * update ChampFormulaire by using ChampFormulaireDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<ChampFormulaireDto> update(Request<ChampFormulaireDto> request, Locale locale)  throws ParseException {
		log.info("----begin update ChampFormulaire-----");

		Response<ChampFormulaireDto> response = new Response<ChampFormulaireDto>();
		List<ChampFormulaire>        items    = new ArrayList<ChampFormulaire>();
			
		for (ChampFormulaireDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la champFormulaire existe
			ChampFormulaire entityToSave = null;
			entityToSave = champFormulaireRepository.findOne(dto.getId(), false);
			if (entityToSave == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("champFormulaire id -> " + dto.getId(), locale));
			}

			// Verify if typeDocument exist
			if (dto.getTypeDocumentId() != null && dto.getTypeDocumentId() > 0){
				TypeDocument existingTypeDocument = typeDocumentRepository.findOne(dto.getTypeDocumentId(), false);
				if (existingTypeDocument == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("typeDocument typeDocumentId -> " + dto.getTypeDocumentId(), locale));
				}
				entityToSave.setTypeDocument(existingTypeDocument);
			}
			if (Utilities.notBlank(dto.getNom())) {
				entityToSave.setNom(dto.getNom());
			}
			if (Utilities.notBlank(dto.getTypeChamp())) {
				entityToSave.setTypeChamp(dto.getTypeChamp());
			}
			if (dto.getObligatoire() != null) {
				entityToSave.setObligatoire(dto.getObligatoire());
			}
			if (Utilities.notBlank(dto.getFormatValidation())) {
				entityToSave.setFormatValidation(dto.getFormatValidation());
			}
			if (Utilities.notBlank(dto.getContraintes())) {
				entityToSave.setContraintes(dto.getContraintes());
			}
			if (dto.getOrdreAffichage() != null && dto.getOrdreAffichage() > 0) {
				entityToSave.setOrdreAffichage(dto.getOrdreAffichage());
			}
			if (Utilities.notBlank(dto.getValeurDefaut())) {
				entityToSave.setValeurDefaut(dto.getValeurDefaut());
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
			List<ChampFormulaire> itemsSaved = null;
			// maj les donnees en base
			itemsSaved = champFormulaireRepository.saveAll((Iterable<ChampFormulaire>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("champFormulaire", locale));
			}
			List<ChampFormulaireDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? ChampFormulaireTransformer.INSTANCE.toLiteDtos(itemsSaved) : ChampFormulaireTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end update ChampFormulaire-----");
		return response;
	}

	/**
	 * delete ChampFormulaire by using ChampFormulaireDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<ChampFormulaireDto> delete(Request<ChampFormulaireDto> request, Locale locale)  {
		log.info("----begin delete ChampFormulaire-----");

		Response<ChampFormulaireDto> response = new Response<ChampFormulaireDto>();
		List<ChampFormulaire>        items    = new ArrayList<ChampFormulaire>();
			
		for (ChampFormulaireDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la champFormulaire existe
			ChampFormulaire existingEntity = null;
			existingEntity = champFormulaireRepository.findOne(dto.getId(), false);
			if (existingEntity == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("champFormulaire -> " + dto.getId(), locale));
			}

			// -----------------------------------------------------------------------
			// ----------- CHECK IF DATA IS USED
			// -----------------------------------------------------------------------

			// valeurChamp
			List<ValeurChamp> listOfValeurChamp = valeurChampRepository.findByChampFormulaireId(existingEntity.getId(), false);
			if (listOfValeurChamp != null && !listOfValeurChamp.isEmpty()){
				throw new InternalErrorException(functionalError.DATA_NOT_DELETABLE("(" + listOfValeurChamp.size() + ")", locale));
			}


			existingEntity.setDeletedBy(request.getUser());
			existingEntity.setIsDeleted(true);
			items.add(existingEntity);
		}

		if (!items.isEmpty()) {
			// supprimer les donnees en base
			champFormulaireRepository.saveAll((Iterable<ChampFormulaire>) items);

			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setHasError(false);
			response.setHttpCode(HttpStatus.OK.value());
			response.setStatus(status);
		}

		log.info("----end delete ChampFormulaire-----");
		return response;
	}

	/**
	 * get ChampFormulaire by using ChampFormulaireDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<ChampFormulaireDto> getByCriteria(Request<ChampFormulaireDto> request, Locale locale)  throws Exception {
		log.info("----begin get ChampFormulaire-----");

		Response<ChampFormulaireDto> response = new Response<ChampFormulaireDto>();
		List<ChampFormulaire> items 			 = champFormulaireRepository.getByCriteria(request, em, locale);

		if (items != null && !items.isEmpty()) {
			List<ChampFormulaireDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? ChampFormulaireTransformer.INSTANCE.toLiteDtos(items) : ChampFormulaireTransformer.INSTANCE.toDtos(items);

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
			response.setCount(champFormulaireRepository.count(request, em, locale));
			response.setHasError(false);
		} else {
			response.setStatus(functionalError.DATA_EMPTY("champFormulaire", locale));
			response.setHasError(false);
			return response;
		}

		log.info("----end get ChampFormulaire-----");
		return response;
	}

	/**
	 * get full ChampFormulaireDto by using ChampFormulaire as object.
	 * 
	 * @param dto
	 * @param size
	 * @param isSimpleLoading
	 * @param locale
	 * @return
	 * @throws Exception
	 */
	public ChampFormulaireDto getFullInfos(ChampFormulaireDto dto, Integer size, Boolean isSimpleLoading, Locale locale) throws Exception {
		// put code here

		if (Utilities.isTrue(isSimpleLoading)) {
			return dto;
		}
		if (size > 1) {
			return dto;
		}

		return dto;
	}

	public Response<ChampFormulaireDto> custom(Request<ChampFormulaireDto> request, Locale locale) {
		log.info("----begin custom ChampFormulaireDto-----");
		Response<ChampFormulaireDto> response = new Response<ChampFormulaireDto>();
		
		response.setHasError(false);
		response.setCount(1L);
		response.setItems(Arrays.asList(new ChampFormulaireDto()));
		log.info("----end custom ChampFormulaireDto-----");
		return response;
	}
}
