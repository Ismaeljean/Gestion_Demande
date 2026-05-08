                                                            													
/*
 * Java business for entity table type_document 
 * Created on 2025-08-18 ( Time 17:20:46 )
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
import tech.synelia.gestion_demande.dao.entity.TypeDocument;
import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.*;

/**
BUSINESS for table "type_document"
 * 
 * @author Geo
 *
 */
@Log
@Component
public class TypeDocumentBusiness implements IBasicBusiness<Request<TypeDocumentDto>, Response<TypeDocumentDto>> {

	private Response<TypeDocumentDto> response;
	@Autowired
	private TypeDocumentRepository typeDocumentRepository;
	@Autowired
	private DemandeRepository demandeRepository;
	@Autowired
	private EtapeWorkflowRepository etapeWorkflowRepository;
	@Autowired
	private ChampFormulaireRepository champFormulaireRepository;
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

	public TypeDocumentBusiness() {
		dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	}
	
	/**
	 * create TypeDocument by using TypeDocumentDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<TypeDocumentDto> create(Request<TypeDocumentDto> request, Locale locale)  throws ParseException {
		log.info("----begin create TypeDocument-----");

		Response<TypeDocumentDto> response = new Response<TypeDocumentDto>();
		List<TypeDocument>        items    = new ArrayList<TypeDocument>();
			
		for (TypeDocumentDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("libelle", dto.getLibelle());
			fieldsToVerify.put("description", dto.getDescription());
			fieldsToVerify.put("categorie", dto.getCategorie());
			fieldsToVerify.put("service", dto.getService());
			// fieldsToVerify.put("modelePdf", dto.getModelePdf());
			// fieldsToVerify.put("deletedBy", dto.getDeletedBy());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verify if typeDocument to insert do not exist
			TypeDocument existingEntity = null;
			if (existingEntity != null) {
				throw new InternalErrorException(functionalError.DATA_EXIST("typeDocument id -> " + dto.getId(), locale));
			}

			// verif unique libelle in db
			existingEntity = typeDocumentRepository.findByLibelle(dto.getLibelle(), false);
			if (existingEntity != null) {
				throw new InternalErrorException(functionalError.DATA_EXIST("typeDocument libelle -> " + dto.getLibelle(), locale));
			}
			// verif unique libelle in items to save
			if (items.stream().anyMatch(a -> a.getLibelle().equalsIgnoreCase(dto.getLibelle()))) {
				throw new InternalErrorException(functionalError.DATA_DUPLICATE(" libelle ", locale));
			}

				TypeDocument entityToSave = null;
			entityToSave = TypeDocumentTransformer.INSTANCE.toEntity(dto);
			entityToSave.setCreatedBy(request.getUser());
			entityToSave.setCreatedAt(Utilities.getCurrentDate());
			entityToSave.setIsDeleted(false);
			items.add(entityToSave);
		}

		if (!items.isEmpty()) {
			List<TypeDocument> itemsSaved = null;
			// inserer les donnees en base de donnees
			itemsSaved = typeDocumentRepository.saveAll((Iterable<TypeDocument>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("typeDocument", locale));
			}
			List<TypeDocumentDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? TypeDocumentTransformer.INSTANCE.toLiteDtos(itemsSaved) : TypeDocumentTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end create TypeDocument-----");
		return response;
	}

	/**
	 * update TypeDocument by using TypeDocumentDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<TypeDocumentDto> update(Request<TypeDocumentDto> request, Locale locale)  throws ParseException {
		log.info("----begin update TypeDocument-----");

		Response<TypeDocumentDto> response = new Response<TypeDocumentDto>();
		List<TypeDocument>        items    = new ArrayList<TypeDocument>();
			
		for (TypeDocumentDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la typeDocument existe
			TypeDocument entityToSave = null;
			entityToSave = typeDocumentRepository.findOne(dto.getId(), false);
			if (entityToSave == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("typeDocument id -> " + dto.getId(), locale));
			}

			if (Utilities.notBlank(dto.getLibelle())) {
				entityToSave.setLibelle(dto.getLibelle());
			}
			if (Utilities.notBlank(dto.getDescription())) {
				entityToSave.setDescription(dto.getDescription());
			}
			if (Utilities.notBlank(dto.getCategorie())) {
				entityToSave.setCategorie(dto.getCategorie());
			}
			if (Utilities.notBlank(dto.getService())) {
				entityToSave.setService(dto.getService());
			}
			if (Utilities.notBlank(dto.getModelePdf())) {
				entityToSave.setModelePdf(dto.getModelePdf());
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
			List<TypeDocument> itemsSaved = null;
			// maj les donnees en base
			itemsSaved = typeDocumentRepository.saveAll((Iterable<TypeDocument>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("typeDocument", locale));
			}
			List<TypeDocumentDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? TypeDocumentTransformer.INSTANCE.toLiteDtos(itemsSaved) : TypeDocumentTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end update TypeDocument-----");
		return response;
	}

	/**
	 * delete TypeDocument by using TypeDocumentDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<TypeDocumentDto> delete(Request<TypeDocumentDto> request, Locale locale)  {
		log.info("----begin delete TypeDocument-----");

		Response<TypeDocumentDto> response = new Response<TypeDocumentDto>();
		List<TypeDocument>        items    = new ArrayList<TypeDocument>();
			
		for (TypeDocumentDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la typeDocument existe
			TypeDocument existingEntity = null;
			existingEntity = typeDocumentRepository.findOne(dto.getId(), false);
			if (existingEntity == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("typeDocument -> " + dto.getId(), locale));
			}

			// -----------------------------------------------------------------------
			// ----------- CHECK IF DATA IS USED
			// -----------------------------------------------------------------------

			// demande
			List<Demande> listOfDemande = demandeRepository.findByTypeDocumentId(existingEntity.getId(), false);
			if (listOfDemande != null && !listOfDemande.isEmpty()){
				throw new InternalErrorException(functionalError.DATA_NOT_DELETABLE("(" + listOfDemande.size() + ")", locale));
			}
			// etapeWorkflow
			List<EtapeWorkflow> listOfEtapeWorkflow = etapeWorkflowRepository.findByTypeDocumentId(existingEntity.getId(), false);
			if (listOfEtapeWorkflow != null && !listOfEtapeWorkflow.isEmpty()){
				throw new InternalErrorException(functionalError.DATA_NOT_DELETABLE("(" + listOfEtapeWorkflow.size() + ")", locale));
			}
			// champFormulaire
			List<ChampFormulaire> listOfChampFormulaire = champFormulaireRepository.findByTypeDocumentId(existingEntity.getId(), false);
			if (listOfChampFormulaire != null && !listOfChampFormulaire.isEmpty()){
				throw new InternalErrorException(functionalError.DATA_NOT_DELETABLE("(" + listOfChampFormulaire.size() + ")", locale));
			}


			existingEntity.setDeletedBy(request.getUser());
			existingEntity.setIsDeleted(true);
			items.add(existingEntity);
		}

		if (!items.isEmpty()) {
			// supprimer les donnees en base
			typeDocumentRepository.saveAll((Iterable<TypeDocument>) items);

			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setHasError(false);
			response.setHttpCode(HttpStatus.OK.value());
			response.setStatus(status);
		}

		log.info("----end delete TypeDocument-----");
		return response;
	}

	/**
	 * get TypeDocument by using TypeDocumentDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<TypeDocumentDto> getByCriteria(Request<TypeDocumentDto> request, Locale locale)  throws Exception {
		log.info("----begin get TypeDocument-----");

		Response<TypeDocumentDto> response = new Response<TypeDocumentDto>();
		List<TypeDocument> items 			 = typeDocumentRepository.getByCriteria(request, em, locale);

		if (items != null && !items.isEmpty()) {
			List<TypeDocumentDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? TypeDocumentTransformer.INSTANCE.toLiteDtos(items) : TypeDocumentTransformer.INSTANCE.toDtos(items);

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
			response.setCount(typeDocumentRepository.count(request, em, locale));
			response.setHasError(false);
		} else {
			response.setStatus(functionalError.DATA_EMPTY("typeDocument", locale));
			response.setHasError(false);
			return response;
		}

		log.info("----end get TypeDocument-----");
		return response;
	}

	/**
	 * get full TypeDocumentDto by using TypeDocument as object.
	 * 
	 * @param dto
	 * @param size
	 * @param isSimpleLoading
	 * @param locale
	 * @return
	 * @throws Exception
	 */
	public TypeDocumentDto getFullInfos(TypeDocumentDto dto, Integer size, Boolean isSimpleLoading, Locale locale) throws Exception {
		// put code here

		if (Utilities.isTrue(isSimpleLoading)) {
			return dto;
		}
		if (size > 1) {
			return dto;
		}

		return dto;
	}

	public Response<TypeDocumentDto> custom(Request<TypeDocumentDto> request, Locale locale) {
		log.info("----begin custom TypeDocumentDto-----");
		Response<TypeDocumentDto> response = new Response<TypeDocumentDto>();
		
		response.setHasError(false);
		response.setCount(1L);
		response.setItems(Arrays.asList(new TypeDocumentDto()));
		log.info("----end custom TypeDocumentDto-----");
		return response;
	}
}
