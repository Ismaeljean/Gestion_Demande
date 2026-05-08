                                                        												
/*
 * Java business for entity table piece_jointe 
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
import tech.synelia.gestion_demande.dao.entity.PieceJointe;
import tech.synelia.gestion_demande.dao.entity.Demande;
import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.*;

/**
BUSINESS for table "piece_jointe"
 * 
 * @author Geo
 *
 */
@Log
@Component
public class PieceJointeBusiness implements IBasicBusiness<Request<PieceJointeDto>, Response<PieceJointeDto>> {

	private Response<PieceJointeDto> response;
	@Autowired
	private PieceJointeRepository pieceJointeRepository;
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

	public PieceJointeBusiness() {
		dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	}
	
	/**
	 * create PieceJointe by using PieceJointeDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<PieceJointeDto> create(Request<PieceJointeDto> request, Locale locale)  throws ParseException {
		log.info("----begin create PieceJointe-----");

		Response<PieceJointeDto> response = new Response<PieceJointeDto>();
		List<PieceJointe>        items    = new ArrayList<PieceJointe>();
			
		for (PieceJointeDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("nomFichier", dto.getNomFichier());
			// fieldsToVerify.put("cheminFichier", dto.getCheminFichier());
			// fieldsToVerify.put("dateUpload", dto.getDateUpload());
			// fieldsToVerify.put("demandeId", dto.getDemandeId());
			// fieldsToVerify.put("deletedBy", dto.getDeletedBy());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verify if pieceJointe to insert do not exist
			PieceJointe existingEntity = null;
			if (existingEntity != null) {
				throw new InternalErrorException(functionalError.DATA_EXIST("pieceJointe id -> " + dto.getId(), locale));
			}

			// Verify if demande exist
			Demande existingDemande = null;
			if (dto.getDemandeId() != null && dto.getDemandeId() > 0){
				existingDemande = demandeRepository.findOne(dto.getDemandeId(), false);
				if (existingDemande == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("demande demandeId -> " + dto.getDemandeId(), locale));
				}
			}
				PieceJointe entityToSave = null;
			entityToSave = PieceJointeTransformer.INSTANCE.toEntity(dto, existingDemande);
			entityToSave.setCreatedBy(request.getUser());
			entityToSave.setCreatedAt(Utilities.getCurrentDate());
			entityToSave.setIsDeleted(false);
			items.add(entityToSave);
		}

		if (!items.isEmpty()) {
			List<PieceJointe> itemsSaved = null;
			// inserer les donnees en base de donnees
			itemsSaved = pieceJointeRepository.saveAll((Iterable<PieceJointe>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("pieceJointe", locale));
			}
			List<PieceJointeDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? PieceJointeTransformer.INSTANCE.toLiteDtos(itemsSaved) : PieceJointeTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end create PieceJointe-----");
		return response;
	}

	/**
	 * update PieceJointe by using PieceJointeDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<PieceJointeDto> update(Request<PieceJointeDto> request, Locale locale)  throws ParseException {
		log.info("----begin update PieceJointe-----");

		Response<PieceJointeDto> response = new Response<PieceJointeDto>();
		List<PieceJointe>        items    = new ArrayList<PieceJointe>();
			
		for (PieceJointeDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la pieceJointe existe
			PieceJointe entityToSave = null;
			entityToSave = pieceJointeRepository.findOne(dto.getId(), false);
			if (entityToSave == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("pieceJointe id -> " + dto.getId(), locale));
			}

			// Verify if demande exist
			if (dto.getDemandeId() != null && dto.getDemandeId() > 0){
				Demande existingDemande = demandeRepository.findOne(dto.getDemandeId(), false);
				if (existingDemande == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("demande demandeId -> " + dto.getDemandeId(), locale));
				}
				entityToSave.setDemande(existingDemande);
			}
			if (Utilities.notBlank(dto.getNomFichier())) {
				entityToSave.setNomFichier(dto.getNomFichier());
			}
			if (Utilities.notBlank(dto.getCheminFichier())) {
				entityToSave.setCheminFichier(dto.getCheminFichier());
			}
			if (Utilities.notBlank(dto.getDateUpload())) {
				entityToSave.setDateUpload(dateFormat.parse(dto.getDateUpload()));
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
			List<PieceJointe> itemsSaved = null;
			// maj les donnees en base
			itemsSaved = pieceJointeRepository.saveAll((Iterable<PieceJointe>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("pieceJointe", locale));
			}
			List<PieceJointeDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? PieceJointeTransformer.INSTANCE.toLiteDtos(itemsSaved) : PieceJointeTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end update PieceJointe-----");
		return response;
	}

	/**
	 * delete PieceJointe by using PieceJointeDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<PieceJointeDto> delete(Request<PieceJointeDto> request, Locale locale)  {
		log.info("----begin delete PieceJointe-----");

		Response<PieceJointeDto> response = new Response<PieceJointeDto>();
		List<PieceJointe>        items    = new ArrayList<PieceJointe>();
			
		for (PieceJointeDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la pieceJointe existe
			PieceJointe existingEntity = null;
			existingEntity = pieceJointeRepository.findOne(dto.getId(), false);
			if (existingEntity == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("pieceJointe -> " + dto.getId(), locale));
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
			pieceJointeRepository.saveAll((Iterable<PieceJointe>) items);

			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setHasError(false);
			response.setHttpCode(HttpStatus.OK.value());
			response.setStatus(status);
		}

		log.info("----end delete PieceJointe-----");
		return response;
	}

	/**
	 * get PieceJointe by using PieceJointeDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<PieceJointeDto> getByCriteria(Request<PieceJointeDto> request, Locale locale)  throws Exception {
		log.info("----begin get PieceJointe-----");

		Response<PieceJointeDto> response = new Response<PieceJointeDto>();
		List<PieceJointe> items 			 = pieceJointeRepository.getByCriteria(request, em, locale);

		if (items != null && !items.isEmpty()) {
			List<PieceJointeDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? PieceJointeTransformer.INSTANCE.toLiteDtos(items) : PieceJointeTransformer.INSTANCE.toDtos(items);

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
			response.setCount(pieceJointeRepository.count(request, em, locale));
			response.setHasError(false);
		} else {
			response.setStatus(functionalError.DATA_EMPTY("pieceJointe", locale));
			response.setHasError(false);
			return response;
		}

		log.info("----end get PieceJointe-----");
		return response;
	}

	/**
	 * get full PieceJointeDto by using PieceJointe as object.
	 * 
	 * @param dto
	 * @param size
	 * @param isSimpleLoading
	 * @param locale
	 * @return
	 * @throws Exception
	 */
	public PieceJointeDto getFullInfos(PieceJointeDto dto, Integer size, Boolean isSimpleLoading, Locale locale) throws Exception {
		// put code here

		if (Utilities.isTrue(isSimpleLoading)) {
			return dto;
		}
		if (size > 1) {
			return dto;
		}

		return dto;
	}

	public Response<PieceJointeDto> custom(Request<PieceJointeDto> request, Locale locale) {
		log.info("----begin custom PieceJointeDto-----");
		Response<PieceJointeDto> response = new Response<PieceJointeDto>();
		
		response.setHasError(false);
		response.setCount(1L);
		response.setItems(Arrays.asList(new PieceJointeDto()));
		log.info("----end custom PieceJointeDto-----");
		return response;
	}
}
