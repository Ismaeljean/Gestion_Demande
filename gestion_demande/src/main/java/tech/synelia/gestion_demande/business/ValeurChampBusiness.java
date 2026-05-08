                                                    											
/*
 * Java business for entity table valeur_champ 
 * Created on 2025-08-18 ( Time 17:20:47 )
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
import tech.synelia.gestion_demande.dao.entity.ValeurChamp;
import tech.synelia.gestion_demande.dao.entity.ChampFormulaire;
import tech.synelia.gestion_demande.dao.entity.Demande;
import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.*;

/**
BUSINESS for table "valeur_champ"
 * 
 * @author Geo
 *
 */
@Log
@Component
public class ValeurChampBusiness implements IBasicBusiness<Request<ValeurChampDto>, Response<ValeurChampDto>> {

	private Response<ValeurChampDto> response;
	@Autowired
	private ValeurChampRepository valeurChampRepository;
	@Autowired
	private ChampFormulaireRepository champFormulaireRepository;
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

	public ValeurChampBusiness() {
		dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	}
	
	/**
	 * create ValeurChamp by using ValeurChampDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<ValeurChampDto> create(Request<ValeurChampDto> request, Locale locale)  throws ParseException {
		log.info("----begin create ValeurChamp-----");

		Response<ValeurChampDto> response = new Response<ValeurChampDto>();
		List<ValeurChamp>        items    = new ArrayList<ValeurChamp>();
			
		for (ValeurChampDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("valeur", dto.getValeur());
			fieldsToVerify.put("demandeId", dto.getDemandeId());
			fieldsToVerify.put("champFormulaireId", dto.getChampFormulaireId());
			// fieldsToVerify.put("deletedBy", dto.getDeletedBy());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verify if valeurChamp to insert do not exist
			ValeurChamp existingEntity = null;
			if (existingEntity != null) {
				throw new InternalErrorException(functionalError.DATA_EXIST("valeurChamp id -> " + dto.getId(), locale));
			}

			// Verify if champFormulaire exist
			ChampFormulaire existingChampFormulaire = null;
			if (dto.getChampFormulaireId() != null && dto.getChampFormulaireId() > 0){
				existingChampFormulaire = champFormulaireRepository.findOne(dto.getChampFormulaireId(), false);
				if (existingChampFormulaire == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("champFormulaire champFormulaireId -> " + dto.getChampFormulaireId(), locale));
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
				ValeurChamp entityToSave = null;
			entityToSave = ValeurChampTransformer.INSTANCE.toEntity(dto, existingChampFormulaire, existingDemande);
			entityToSave.setCreatedBy(request.getUser());
			entityToSave.setCreatedAt(Utilities.getCurrentDate());
			entityToSave.setIsDeleted(false);
			items.add(entityToSave);
		}

		if (!items.isEmpty()) {
			List<ValeurChamp> itemsSaved = null;
			// inserer les donnees en base de donnees
			itemsSaved = valeurChampRepository.saveAll((Iterable<ValeurChamp>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("valeurChamp", locale));
			}
			List<ValeurChampDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? ValeurChampTransformer.INSTANCE.toLiteDtos(itemsSaved) : ValeurChampTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end create ValeurChamp-----");
		return response;
	}

	/**
	 * update ValeurChamp by using ValeurChampDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<ValeurChampDto> update(Request<ValeurChampDto> request, Locale locale)  throws ParseException {
		log.info("----begin update ValeurChamp-----");

		Response<ValeurChampDto> response = new Response<ValeurChampDto>();
		List<ValeurChamp>        items    = new ArrayList<ValeurChamp>();
			
		for (ValeurChampDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la valeurChamp existe
			ValeurChamp entityToSave = null;
			entityToSave = valeurChampRepository.findOne(dto.getId(), false);
			if (entityToSave == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("valeurChamp id -> " + dto.getId(), locale));
			}

			// Verify if champFormulaire exist
			if (dto.getChampFormulaireId() != null && dto.getChampFormulaireId() > 0){
				ChampFormulaire existingChampFormulaire = champFormulaireRepository.findOne(dto.getChampFormulaireId(), false);
				if (existingChampFormulaire == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("champFormulaire champFormulaireId -> " + dto.getChampFormulaireId(), locale));
				}
				entityToSave.setChampFormulaire(existingChampFormulaire);
			}
			// Verify if demande exist
			if (dto.getDemandeId() != null && dto.getDemandeId() > 0){
				Demande existingDemande = demandeRepository.findOne(dto.getDemandeId(), false);
				if (existingDemande == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("demande demandeId -> " + dto.getDemandeId(), locale));
				}
				entityToSave.setDemande(existingDemande);
			}
			if (Utilities.notBlank(dto.getValeur())) {
				entityToSave.setValeur(dto.getValeur());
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
			List<ValeurChamp> itemsSaved = null;
			// maj les donnees en base
			itemsSaved = valeurChampRepository.saveAll((Iterable<ValeurChamp>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("valeurChamp", locale));
			}
			List<ValeurChampDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? ValeurChampTransformer.INSTANCE.toLiteDtos(itemsSaved) : ValeurChampTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end update ValeurChamp-----");
		return response;
	}

	/**
	 * delete ValeurChamp by using ValeurChampDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<ValeurChampDto> delete(Request<ValeurChampDto> request, Locale locale)  {
		log.info("----begin delete ValeurChamp-----");

		Response<ValeurChampDto> response = new Response<ValeurChampDto>();
		List<ValeurChamp>        items    = new ArrayList<ValeurChamp>();
			
		for (ValeurChampDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la valeurChamp existe
			ValeurChamp existingEntity = null;
			existingEntity = valeurChampRepository.findOne(dto.getId(), false);
			if (existingEntity == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("valeurChamp -> " + dto.getId(), locale));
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
			valeurChampRepository.saveAll((Iterable<ValeurChamp>) items);

			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setHasError(false);
			response.setHttpCode(HttpStatus.OK.value());
			response.setStatus(status);
		}

		log.info("----end delete ValeurChamp-----");
		return response;
	}

	/**
	 * get ValeurChamp by using ValeurChampDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<ValeurChampDto> getByCriteria(Request<ValeurChampDto> request, Locale locale)  throws Exception {
		log.info("----begin get ValeurChamp-----");

		Response<ValeurChampDto> response = new Response<ValeurChampDto>();
		List<ValeurChamp> items 			 = valeurChampRepository.getByCriteria(request, em, locale);

		if (items != null && !items.isEmpty()) {
			List<ValeurChampDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? ValeurChampTransformer.INSTANCE.toLiteDtos(items) : ValeurChampTransformer.INSTANCE.toDtos(items);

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
			response.setCount(valeurChampRepository.count(request, em, locale));
			response.setHasError(false);
		} else {
			response.setStatus(functionalError.DATA_EMPTY("valeurChamp", locale));
			response.setHasError(false);
			return response;
		}

		log.info("----end get ValeurChamp-----");
		return response;
	}

	/**
	 * get full ValeurChampDto by using ValeurChamp as object.
	 * 
	 * @param dto
	 * @param size
	 * @param isSimpleLoading
	 * @param locale
	 * @return
	 * @throws Exception
	 */
	public ValeurChampDto getFullInfos(ValeurChampDto dto, Integer size, Boolean isSimpleLoading, Locale locale) throws Exception {
		// put code here

		if (Utilities.isTrue(isSimpleLoading)) {
			return dto;
		}
		if (size > 1) {
			return dto;
		}

		return dto;
	}

	public Response<ValeurChampDto> custom(Request<ValeurChampDto> request, Locale locale) {
		log.info("----begin custom ValeurChampDto-----");
		Response<ValeurChampDto> response = new Response<ValeurChampDto>();
		
		response.setHasError(false);
		response.setCount(1L);
		response.setItems(Arrays.asList(new ValeurChampDto()));
		log.info("----end custom ValeurChampDto-----");
		return response;
	}
}
