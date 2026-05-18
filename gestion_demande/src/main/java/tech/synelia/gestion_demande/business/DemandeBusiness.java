                                                                                																		
/*
 * Java business for entity table demande 
 * Created on 2025-08-18 ( Time 17:20:42 )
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
import tech.synelia.gestion_demande.dao.entity.Demande;
import tech.synelia.gestion_demande.dao.entity.TypeDocument;
import tech.synelia.gestion_demande.dao.entity.User;
import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.*;

import java.util.stream.Collectors;

/**
BUSINESS for table "demande"
 * 
 * @author Geo
 *
 */
@Log
@Component
public class DemandeBusiness implements IBasicBusiness<Request<DemandeDto>, Response<DemandeDto>> {

	private Response<DemandeDto> response;
	@Autowired
	private DemandeRepository demandeRepository;
	@Autowired
	private NotificationRepository notificationRepository;
	@Autowired
	private ValeurChampRepository valeurChampRepository;
	@Autowired
	private HistoriqueActionRepository historiqueActionRepository;
	@Autowired
	private PieceJointeRepository pieceJointeRepository;
	@Autowired
	private TypeDocumentRepository typeDocumentRepository;
	@Autowired
	private EtapeValidationRepository etapeValidationRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private JournalAuditRepository journalAuditRepository;
	@Autowired
	private ChampFormulaireRepository champFormulaireRepository;
	@Autowired
	private PieceRequiseRepository pieceRequiseRepository;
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

	public DemandeBusiness() {
		dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	}
	
	/**
	 * create Demande by using DemandeDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<DemandeDto> create(Request<DemandeDto> request, Locale locale)  throws ParseException {
		log.info("----begin create Demande-----");

		Response<DemandeDto> response = new Response<DemandeDto>();
		List<Demande>        items    = new ArrayList<Demande>();
			
		for (DemandeDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("statut", dto.getStatut());
			fieldsToVerify.put("numeroReference", dto.getNumeroReference());
			fieldsToVerify.put("commentaireDemandeur", dto.getCommentaireDemandeur());
			fieldsToVerify.put("dateBrouillon", dto.getDateBrouillon());
			fieldsToVerify.put("dateEnCours", dto.getDateEnCours());
			fieldsToVerify.put("dateSoumission", dto.getDateSoumission());
			fieldsToVerify.put("dateApprouve", dto.getDateApprouve());
			fieldsToVerify.put("dateRejet", dto.getDateRejet());
			fieldsToVerify.put("userId", dto.getUserId());
			fieldsToVerify.put("typeDocumentId", dto.getTypeDocumentId());
			// fieldsToVerify.put("deletedBy", dto.getDeletedBy());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verify if demande to insert do not exist
			Demande existingEntity = null;
			if (existingEntity != null) {
				throw new InternalErrorException(functionalError.DATA_EXIST("demande id -> " + dto.getId(), locale));
			}

			// Verify if typeDocument exist
			TypeDocument existingTypeDocument = null;
			if (dto.getTypeDocumentId() != null && dto.getTypeDocumentId() > 0){
				existingTypeDocument = typeDocumentRepository.findOne(dto.getTypeDocumentId(), false);
				if (existingTypeDocument == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("typeDocument typeDocumentId -> " + dto.getTypeDocumentId(), locale));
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
				Demande entityToSave = null;
			entityToSave = DemandeTransformer.INSTANCE.toEntity(dto, existingTypeDocument, existingUser);
			entityToSave.setCreatedBy(request.getUser());
			entityToSave.setCreatedAt(Utilities.getCurrentDate());
			entityToSave.setIsDeleted(false);
			items.add(entityToSave);
		}

		if (!items.isEmpty()) {
			List<Demande> itemsSaved = null;
			// inserer les donnees en base de donnees
			itemsSaved = demandeRepository.saveAll((Iterable<Demande>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("demande", locale));
			}
			List<DemandeDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? DemandeTransformer.INSTANCE.toLiteDtos(itemsSaved) : DemandeTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end create Demande-----");
		return response;
	}

	/**
	 * update Demande by using DemandeDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<DemandeDto> update(Request<DemandeDto> request, Locale locale)  throws ParseException {
		log.info("----begin update Demande-----");

		Response<DemandeDto> response = new Response<DemandeDto>();
		List<Demande>        items    = new ArrayList<Demande>();
			
		for (DemandeDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la demande existe
			Demande entityToSave = null;
			entityToSave = demandeRepository.findOne(dto.getId(), false);
			if (entityToSave == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("demande id -> " + dto.getId(), locale));
			}

			// Verify if typeDocument exist
			if (dto.getTypeDocumentId() != null && dto.getTypeDocumentId() > 0){
				TypeDocument existingTypeDocument = typeDocumentRepository.findOne(dto.getTypeDocumentId(), false);
				if (existingTypeDocument == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("typeDocument typeDocumentId -> " + dto.getTypeDocumentId(), locale));
				}
				entityToSave.setTypeDocument(existingTypeDocument);
			}
			// Verify if user exist
			if (dto.getUserId() != null && dto.getUserId() > 0){
				User existingUser = userRepository.findOne(dto.getUserId(), false);
				if (existingUser == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("user userId -> " + dto.getUserId(), locale));
				}
				entityToSave.setUser(existingUser);
			}
			if (Utilities.notBlank(dto.getStatut())) {
				entityToSave.setStatut(dto.getStatut());
			}
			if (Utilities.notBlank(dto.getNumeroReference())) {
				entityToSave.setNumeroReference(dto.getNumeroReference());
			}
			if (Utilities.notBlank(dto.getCommentaireDemandeur())) {
				entityToSave.setCommentaireDemandeur(dto.getCommentaireDemandeur());
			}
			if (Utilities.notBlank(dto.getDateBrouillon())) {
				entityToSave.setDateBrouillon(dateFormat.parse(dto.getDateBrouillon()));
			}
			if (Utilities.notBlank(dto.getDateEnCours())) {
				entityToSave.setDateEnCours(dateFormat.parse(dto.getDateEnCours()));
			}
			if (Utilities.notBlank(dto.getDateSoumission())) {
				entityToSave.setDateSoumission(dateFormat.parse(dto.getDateSoumission()));
			}
			if (Utilities.notBlank(dto.getDateApprouve())) {
				entityToSave.setDateApprouve(dateFormat.parse(dto.getDateApprouve()));
			}
			if (Utilities.notBlank(dto.getDateRejet())) {
				entityToSave.setDateRejet(dateFormat.parse(dto.getDateRejet()));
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
			List<Demande> itemsSaved = null;
			// maj les donnees en base
			itemsSaved = demandeRepository.saveAll((Iterable<Demande>) items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("demande", locale));
			}
			List<DemandeDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? DemandeTransformer.INSTANCE.toLiteDtos(itemsSaved) : DemandeTransformer.INSTANCE.toDtos(itemsSaved);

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

		log.info("----end update Demande-----");
		return response;
	}

	/**
	 * delete Demande by using DemandeDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<DemandeDto> delete(Request<DemandeDto> request, Locale locale)  {
		log.info("----begin delete Demande-----");

		Response<DemandeDto> response = new Response<DemandeDto>();
		List<Demande>        items    = new ArrayList<Demande>();
			
		for (DemandeDto dto : request.getDatas()) {
			// Definir les parametres obligatoires
			Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
			fieldsToVerify.put("id", dto.getId());
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verifier si la demande existe
			Demande existingEntity = null;
			existingEntity = demandeRepository.findOne(dto.getId(), false);
			if (existingEntity == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("demande -> " + dto.getId(), locale));
			}

			// -----------------------------------------------------------------------
			// ----------- CHECK IF DATA IS USED
			// -----------------------------------------------------------------------

			// notification
			List<Notification> listOfNotification = notificationRepository.findByDemandeId(existingEntity.getId(), false);
			if (listOfNotification != null && !listOfNotification.isEmpty()){
				throw new InternalErrorException(functionalError.DATA_NOT_DELETABLE("(" + listOfNotification.size() + ")", locale));
			}
			// valeurChamp
			List<ValeurChamp> listOfValeurChamp = valeurChampRepository.findByDemandeId(existingEntity.getId(), false);
			if (listOfValeurChamp != null && !listOfValeurChamp.isEmpty()){
				throw new InternalErrorException(functionalError.DATA_NOT_DELETABLE("(" + listOfValeurChamp.size() + ")", locale));
			}
			// historiqueAction
			List<HistoriqueAction> listOfHistoriqueAction = historiqueActionRepository.findByDemandeId(existingEntity.getId(), false);
			if (listOfHistoriqueAction != null && !listOfHistoriqueAction.isEmpty()){
				throw new InternalErrorException(functionalError.DATA_NOT_DELETABLE("(" + listOfHistoriqueAction.size() + ")", locale));
			}
			// pieceJointe
			List<PieceJointe> listOfPieceJointe = pieceJointeRepository.findByDemandeId(existingEntity.getId(), false);
			if (listOfPieceJointe != null && !listOfPieceJointe.isEmpty()){
				throw new InternalErrorException(functionalError.DATA_NOT_DELETABLE("(" + listOfPieceJointe.size() + ")", locale));
			}
			// etapeValidation
			List<EtapeValidation> listOfEtapeValidation = etapeValidationRepository.findByDemandeId(existingEntity.getId(), false);
			if (listOfEtapeValidation != null && !listOfEtapeValidation.isEmpty()){
				throw new InternalErrorException(functionalError.DATA_NOT_DELETABLE("(" + listOfEtapeValidation.size() + ")", locale));
			}
			// journalAudit
			List<JournalAudit> listOfJournalAudit = journalAuditRepository.findByDemandeId(existingEntity.getId(), false);
			if (listOfJournalAudit != null && !listOfJournalAudit.isEmpty()){
				throw new InternalErrorException(functionalError.DATA_NOT_DELETABLE("(" + listOfJournalAudit.size() + ")", locale));
			}


			existingEntity.setDeletedBy(request.getUser());
			existingEntity.setIsDeleted(true);
			items.add(existingEntity);
		}

		if (!items.isEmpty()) {
			// supprimer les donnees en base
			demandeRepository.saveAll((Iterable<Demande>) items);

			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setHasError(false);
			response.setHttpCode(HttpStatus.OK.value());
			response.setStatus(status);
		}

		log.info("----end delete Demande-----");
		return response;
	}

	/**
	 * get Demande by using DemandeDto as object.
	 * 
	 * @param request
	 * @return response
	 * 
	 */
	@Override
	public Response<DemandeDto> getByCriteria(Request<DemandeDto> request, Locale locale)  throws Exception {
		log.info("----begin get Demande-----");

		Response<DemandeDto> response = new Response<DemandeDto>();
		List<Demande> items 			 = demandeRepository.getByCriteria(request, em, locale);

		if (items != null && !items.isEmpty()) {
			List<DemandeDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) ? DemandeTransformer.INSTANCE.toLiteDtos(items) : DemandeTransformer.INSTANCE.toDtos(items);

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
			response.setCount(demandeRepository.count(request, em, locale));
			response.setHasError(false);
		} else {
			response.setStatus(functionalError.DATA_EMPTY("demande", locale));
			response.setHasError(false);
			return response;
		}

		log.info("----end get Demande-----");
		return response;
	}

	/**
	 * get full DemandeDto by using Demande as object.
	 * 
	 * @param dto
	 * @param size
	 * @param isSimpleLoading
	 * @param locale
	 * @return
	 * @throws Exception
	 */
	public DemandeDto getFullInfos(DemandeDto dto, Integer size, Boolean isSimpleLoading, Locale locale) throws Exception {
		// put code here

		if (Utilities.isTrue(isSimpleLoading)) {
			return dto;
		}
		if (size > 1) {
			return dto;
		}

		return dto;
	}

	public Response<DemandeDto> custom(Request<DemandeDto> request, Locale locale) {
		log.info("----begin custom DemandeDto-----");
		Response<DemandeDto> response = new Response<DemandeDto>();
		
		response.setHasError(false);
		response.setCount(1L);
		response.setItems(Arrays.asList(new DemandeDto()));
		log.info("----end custom DemandeDto-----");
		return response;
	}

	/**
	 * Save demande as brouillon (draft).
	 * Only requires typeDocumentId and userId.
	 * 
	 * @param request
	 * @param locale
	 * @return response
	 */
	public Response<DemandeDto> saveBrouillon(Request<DemandeDto> request, Locale locale) throws ParseException {
		log.info("----begin saveBrouillon Demande-----");
		Response<DemandeDto> response = new Response<>();
		List<Demande> items = new ArrayList<>();

		for (DemandeDto dto : request.getDatas()) {
			// Required fields for brouillon
			Map<String, Object> fieldsToVerify = new HashMap<>();
			fieldsToVerify.put("typeDocumentId", dto.getTypeDocumentId());
			fieldsToVerify.put("userId", dto.getUserId());
			
			if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
			}

			// Verify if typeDocument exist
			TypeDocument existingTypeDocument = null;
			if (dto.getTypeDocumentId() != null && dto.getTypeDocumentId() > 0) {
				existingTypeDocument = typeDocumentRepository.findOne(dto.getTypeDocumentId(), false);
				if (existingTypeDocument == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("typeDocument typeDocumentId -> " + dto.getTypeDocumentId(), locale));
				}
			}

			// Verify if user exist
			User existingUser = null;
			if (dto.getUserId() != null && dto.getUserId() > 0) {
				existingUser = userRepository.findOne(dto.getUserId(), false);
				if (existingUser == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("user userId -> " + dto.getUserId(), locale));
				}
			}

			Demande entityToSave = DemandeTransformer.INSTANCE.toEntity(dto, existingTypeDocument, existingUser);
			entityToSave.setCreatedBy(request.getUser());
			entityToSave.setCreatedAt(Utilities.getCurrentDate());
			entityToSave.setIsDeleted(false);
			entityToSave.setStatut("BROUILLON");
			entityToSave.setDateBrouillon(new Date());
			// Generate numeroReference for brouillon
			if (entityToSave.getNumeroReference() == null) {
				entityToSave.setNumeroReference(generateNumeroReference());
			}
			
			items.add(entityToSave);
		}

		if (!items.isEmpty()) {
			// Pour chaque demande, associer les pièces jointes avant sauvegarde (cascade ALL)
			for (int i = 0; i < items.size(); i++) {
				Demande demande = items.get(i);
				DemandeDto dto = request.getDatas().get(i);

				// Nettoyer les collections auto-peuplées par le DemandeTransformer (qui copie les IDs)
				demande.setValeursChamps(new ArrayList<>());
				demande.setPiecesJointes(new ArrayList<>());

				// Ajouter les ValeurChamps à la demande (cascade ALL s'occupe de la sauvegarde)
				if (dto.getValeursChamps() != null && !dto.getValeursChamps().isEmpty()) {
					for (ValeurChampDto vcDto : dto.getValeursChamps()) {
						if (vcDto.getChampFormulaireId() != null && vcDto.getChampFormulaireId() > 0) {
							ChampFormulaire cf = champFormulaireRepository.findById(vcDto.getChampFormulaireId()).orElse(null);
							if (cf != null) {
								ValeurChamp vc = ValeurChampTransformer.INSTANCE.toEntity(vcDto, cf, demande);
								// S'assurer que l'ID est null pour une nouvelle entité
								if (vcDto.getId() == null || vcDto.getId() <= 0) {
									vc.setId(null);
								}
								vc.setCreatedBy(request.getUser());
								vc.setCreatedAt(Utilities.getCurrentDate());
								vc.setIsDeleted(false);
								demande.getValeursChamps().add(vc);
							}
						}
					}
				}

				// Ajouter les PieceJointes à la demande (cascade ALL s'occupe de la sauvegarde)
				if (dto.getPiecesJointes() != null && !dto.getPiecesJointes().isEmpty()) {
					for (PieceJointeDto pjDto : dto.getPiecesJointes()) {
						PieceJointe pj = PieceJointeTransformer.INSTANCE.toEntity(pjDto, demande);
						// S'assurer que l'ID est null pour une nouvelle entité
						if (pjDto.getId() == null || pjDto.getId() <= 0) {
							pj.setId(null);
						}
						pj.setCreatedBy(request.getUser());
						pj.setCreatedAt(Utilities.getCurrentDate());
						pj.setIsDeleted(false);
						// Fallback pour cheminFichier si non fourni (nullable=false en DB)
						if (pj.getCheminFichier() == null) {
							pj.setCheminFichier(pj.getNomFichier());
						}
						// Gérer pieceRequise manuellement
						if (pjDto.getPieceRequiseId() != null && pjDto.getPieceRequiseId() > 0) {
							PieceRequise pr = pieceRequiseRepository.findById(pjDto.getPieceRequiseId()).orElse(null);
							if (pr != null) {
								pj.setPieceRequise(pr);
							}
						}
						demande.getPiecesJointes().add(pj);
					}
				}
			}

			// Sauvegarder toutes les demandes (le cascade sauvegardera aussi les associations)
			List<Demande> itemsSaved = demandeRepository.saveAll(items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("demande", locale));
			}

			List<DemandeDto> itemsDto = DemandeTransformer.INSTANCE.toDtos(itemsSaved);
			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setHttpCode(HttpStatus.CREATED.value());
			response.setStatus(status);
			response.setItems(itemsDto);
			response.setHasError(false);
		}

		log.info("----end saveBrouillon Demande-----");
		return response;
	}

	/**
	 * Update an existing brouillon (draft).
	 * Only allows update if statut is "BROUILLON".
	 * Merges valeursChamps (keeps existing ones not modified).
	 * Does NOT change the statut, typeDocument, or create audit/history.
	 * 
	 * @param request
	 * @param locale
	 * @return response with updated brouillon
	 * @throws ParseException
	 */
	public Response<DemandeDto> updateBrouillon(Request<DemandeDto> request, Locale locale) throws ParseException {
		log.info("----begin updateBrouillon Demande-----");
		Response<DemandeDto> response = new Response<>();
		List<Demande> items = new ArrayList<>();

		for (DemandeDto dto : request.getDatas()) {
			// Required: id must be provided
			if (dto.getId() == null || dto.getId() <= 0) {
				throw new InvalidEntityException(functionalError.FIELD_EMPTY("id", locale));
			}

			// Load existing demande
			Demande entityToSave = demandeRepository.findOne(dto.getId(), false);
			if (entityToSave == null) {
				throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("demande id -> " + dto.getId(), locale));
			}

			// Verify statut is BROUILLON
			if (!"BROUILLON".equals(entityToSave.getStatut())) {
				throw new InvalidEntityException(functionalError.DATA_NOT_EXIST("demande id -> " + dto.getId() + " n'est pas un brouillon", locale));
			}

			// Update commentaireDemandeur if provided
			if (Utilities.notBlank(dto.getCommentaireDemandeur())) {
				entityToSave.setCommentaireDemandeur(dto.getCommentaireDemandeur());
			}

			// Update valeursChamps: merge with existing ones
			if (dto.getValeursChamps() != null && !dto.getValeursChamps().isEmpty()) {
				// Get existing valeursChamps for this demande
				List<ValeurChamp> existingVcs = valeurChampRepository.findByDemandeId(dto.getId(), false);
				Map<Long, ValeurChamp> existingVcMap = new HashMap<>();
				for (ValeurChamp vc : existingVcs) {
					if (vc.getChampFormulaire() != null && vc.getChampFormulaire().getId() != null) {
						existingVcMap.put(vc.getChampFormulaire().getId().longValue(), vc);
					}
				}

				// Update or create valeursChamps from dto
				for (ValeurChampDto vcDto : dto.getValeursChamps()) {
					if (vcDto.getChampFormulaireId() != null && vcDto.getChampFormulaireId() > 0) {
						ValeurChamp existingVc = existingVcMap.get(vcDto.getChampFormulaireId());
						
						if (existingVc != null) {
							// Update existing valeurChamp (toujours mettre à jour, même si vide)
							existingVc.setValeur(vcDto.getValeur());
							existingVc.setUpdatedBy(request.getUser());
							existingVc.setUpdatedAt(Utilities.getCurrentDate());
							valeurChampRepository.save(existingVc);
						} else {
							// Create new valeurChamp
							ChampFormulaire cf = null;
							if (vcDto.getChampFormulaireId() > 0) {
								cf = champFormulaireRepository.findById(vcDto.getChampFormulaireId()).orElse(null);
							}
							ValeurChamp newVc = ValeurChampTransformer.INSTANCE.toEntity(vcDto, cf, entityToSave);
							newVc.setCreatedBy(request.getUser());
							newVc.setCreatedAt(Utilities.getCurrentDate());
							newVc.setIsDeleted(false);
							valeurChampRepository.save(newVc);
						}
					}
				}
			}

			// Update piecesJointes: add new ones (keep existing)
			if (dto.getPiecesJointes() != null && !dto.getPiecesJointes().isEmpty()) {
				// Get existing piecesJointes for this demande
				List<PieceJointe> existingPjs = pieceJointeRepository.findByDemandeId(dto.getId(), false);
				
				for (PieceJointeDto pjDto : dto.getPiecesJointes()) {
					// Check if pieceJointe already exists (by nomFichier or id)
					boolean exists = false;
					for (PieceJointe existingPj : existingPjs) {
						if ((pjDto.getId() != null && pjDto.getId().equals(existingPj.getId())) ||
							(pjDto.getNomFichier() != null && pjDto.getNomFichier().equals(existingPj.getNomFichier()))) {
							exists = true;
							break;
						}
					}
					
					if (!exists) {
						PieceJointe pj = PieceJointeTransformer.INSTANCE.toEntity(pjDto, entityToSave);
						pj.setCreatedBy(request.getUser());
						pj.setCreatedAt(Utilities.getCurrentDate());
						pj.setIsDeleted(false);
						pieceJointeRepository.save(pj);
					}
				}
			}

			// Keep statut as BROUILLON (do not change)
			// Keep typeDocument unchanged (do not update)
			
			entityToSave.setUpdatedBy(request.getUser());
			entityToSave.setUpdatedAt(Utilities.getCurrentDate());
			items.add(entityToSave);
		}

		if (!items.isEmpty()) {
			List<Demande> itemsSaved = demandeRepository.saveAll(items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("demande", locale));
			}

			List<DemandeDto> itemsDto = DemandeTransformer.INSTANCE.toDtos(itemsSaved);
			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setHttpCode(HttpStatus.OK.value());
			response.setStatus(status);
			response.setItems(itemsDto);
			response.setHasError(false);
		}

		log.info("----end updateBrouillon Demande-----");
		return response;
	}

	/**
	 * Submit demande (from brouillon or new).
	 * Validates form fields, creates workflow steps, sends notification.
	 * 
	 * @param request
	 * @param locale
	 * @return response
	 */
	public Response<DemandeDto> submitDemande(Request<DemandeDto> request, Locale locale) throws ParseException {
		log.info("----begin submitDemande Demande-----");
		Response<DemandeDto> response = new Response<>();
		List<Demande> items = new ArrayList<>();

		for (DemandeDto dto : request.getDatas()) {
			Demande entityToSave = null;

			// If id is provided, load existing brouillon
			if (dto.getId() != null && dto.getId() > 0) {
				entityToSave = demandeRepository.findOne(dto.getId(), false);
				if (entityToSave == null) {
					throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("demande id -> " + dto.getId(), locale));
				}
				// Update fields from dto
				if (dto.getCommentaireDemandeur() != null) entityToSave.setCommentaireDemandeur(dto.getCommentaireDemandeur());
			} else {
				// Verify required fields for new demande
				Map<String, Object> fieldsToVerify = new HashMap<>();
				fieldsToVerify.put("typeDocumentId", dto.getTypeDocumentId());
				fieldsToVerify.put("userId", dto.getUserId());
				
				if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
					throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
				}

				entityToSave = new Demande();
				entityToSave.setValeursChamps(new ArrayList<>());
				entityToSave.setPiecesJointes(new ArrayList<>());
				entityToSave.setCreatedBy(request.getUser());
				entityToSave.setCreatedAt(Utilities.getCurrentDate());
				entityToSave.setIsDeleted(false);
				
				// Set typeDocument and user
				if (dto.getTypeDocumentId() != null && dto.getTypeDocumentId() > 0) {
					TypeDocument td = typeDocumentRepository.findOne(dto.getTypeDocumentId(), false);
					if (td == null) throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("typeDocument", locale));
					entityToSave.setTypeDocument(td);
				}
				if (dto.getUserId() != null && dto.getUserId() > 0) {
					User u = userRepository.findOne(dto.getUserId(), false);
					if (u == null) throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("user", locale));
					entityToSave.setUser(u);
				}
			}

		// Validate required ChampFormulaire values
		if (entityToSave.getTypeDocument() != null) {
			List<ChampFormulaire> requiredFields = champFormulaireRepository.findByTypeDocumentIdAndObligatoire(entityToSave.getTypeDocument().getId(), true, false);
			if (requiredFields != null) {
				for (ChampFormulaire cf : requiredFields) {
					boolean found = false;
					if (dto.getValeursChamps() != null) {
						for (ValeurChampDto vc : dto.getValeursChamps()) {
							if (vc.getChampFormulaireId() != null && vc.getChampFormulaireId().equals(cf.getId())) {
								found = true;
								break;
							}
						}
					}
					if (!found) {
						log.severe("Champ obligatoire manquant: " + cf.getNom() + " (id: " + cf.getId() + ") pour le type de document: " + entityToSave.getTypeDocument().getId());
						throw new InvalidEntityException(functionalError.FIELD_EMPTY("champFormulaire: " + cf.getNom(), locale));
					}
				}
			}

				// Validate required PieceRequise
				List<PieceRequise> requiredPieces = pieceRequiseRepository.findByTypeDocumentId(entityToSave.getTypeDocument().getId(), false);
				if (requiredPieces != null) {
					for (PieceRequise pr : requiredPieces) {
						if (Boolean.TRUE.equals(pr.getObligatoire())) {
							boolean found = false;
							if (dto.getPiecesJointes() != null) {
								for (PieceJointeDto pj : dto.getPiecesJointes()) {
									if (pj.getPieceRequiseId() != null && pj.getPieceRequiseId().equals(pr.getId())) {
										found = true;
										break;
									}
								}
							}
							if (!found) {
								throw new InvalidEntityException(functionalError.DATA_NOT_EXIST("pieceRequise: " + pr.getNom(), locale));
							}
						}
					}
				}
			}

			// Set submission data
			entityToSave.setStatut("SOUMISE");
			entityToSave.setDateSoumission(new Date());
			entityToSave.setDateEnCours(new Date());
			if (entityToSave.getNumeroReference() == null) {
				entityToSave.setNumeroReference(generateNumeroReference());
			}
			entityToSave.setUpdatedBy(request.getUser());
			entityToSave.setUpdatedAt(Utilities.getCurrentDate());

			items.add(entityToSave);
		}

		if (!items.isEmpty()) {
			// Pour chaque demande, associer les pièces jointes et valeurs de champs avant sauvegarde (cascade ALL)
			for (int i = 0; i < items.size(); i++) {
				Demande entityToSave = items.get(i);
				DemandeDto dto = request.getDatas().get(i);

				// Fusionner les ValeurChamps (merge au lieu de delete+recreate)
				List<ValeurChamp> existingVcs = new ArrayList<>();
				if (entityToSave.getId() != null && entityToSave.getId() > 0) {
					existingVcs = valeurChampRepository.findByDemandeId(entityToSave.getId(), false);
				}
				Map<Long, ValeurChamp> existingVcMap = new HashMap<>();
				for (ValeurChamp vc : existingVcs) {
					if (vc.getChampFormulaire() != null && vc.getChampFormulaire().getId() != null) {
						existingVcMap.put(vc.getChampFormulaire().getId().longValue(), vc);
					}
				}
				Set<Long> submittedChampIds = new HashSet<>();
				if (dto.getValeursChamps() != null && !dto.getValeursChamps().isEmpty()) {
					for (ValeurChampDto vcDto : dto.getValeursChamps()) {
						if (vcDto.getChampFormulaireId() != null && vcDto.getChampFormulaireId() > 0) {
							Long champId = vcDto.getChampFormulaireId().longValue();
							submittedChampIds.add(champId);
							ValeurChamp existingVc = existingVcMap.get(champId);
							if (existingVc != null) {
								existingVc.setValeur(vcDto.getValeur());
								existingVc.setUpdatedBy(request.getUser());
								existingVc.setUpdatedAt(Utilities.getCurrentDate());
							} else {
								ChampFormulaire cf = champFormulaireRepository.findById(vcDto.getChampFormulaireId()).orElse(null);
								if (cf != null) {
									ValeurChamp newVc = ValeurChampTransformer.INSTANCE.toEntity(vcDto, cf, entityToSave);
									newVc.setId(null);
									newVc.setCreatedBy(request.getUser());
									newVc.setCreatedAt(Utilities.getCurrentDate());
									newVc.setIsDeleted(false);
									entityToSave.getValeursChamps().add(newVc);
								}
							}
						}
					}
				}
				// Soft-delete les VC qui ne sont plus dans la soumission
				for (ValeurChamp vc : existingVcs) {
					Long champId = vc.getChampFormulaire() != null && vc.getChampFormulaire().getId() != null
							? vc.getChampFormulaire().getId().longValue() : null;
					if (champId != null && !submittedChampIds.contains(champId)) {
						vc.setIsDeleted(true);
						vc.setUpdatedBy(request.getUser());
						vc.setUpdatedAt(Utilities.getCurrentDate());
					}
				}

				// Ajouter les PieceJointes à la demande (cascade ALL s'occupe de la sauvegarde)
				if (dto.getPiecesJointes() != null && !dto.getPiecesJointes().isEmpty()) {
					for (PieceJointeDto pjDto : dto.getPiecesJointes()) {
						PieceJointe pj = PieceJointeTransformer.INSTANCE.toEntity(pjDto, entityToSave);
						// S'assurer que l'ID est null pour une nouvelle entité
						if (pjDto.getId() == null || pjDto.getId() <= 0) {
							pj.setId(null);
						}
						pj.setCreatedBy(request.getUser());
						pj.setCreatedAt(Utilities.getCurrentDate());
						pj.setIsDeleted(false);
						// Fallback pour cheminFichier si non fourni (nullable=false en DB)
						if (pj.getCheminFichier() == null) {
							pj.setCheminFichier(pj.getNomFichier());
						}
						// Gérer pieceRequise manuellement
						if (pjDto.getPieceRequiseId() != null && pjDto.getPieceRequiseId() > 0) {
							PieceRequise pr = pieceRequiseRepository.findById(pjDto.getPieceRequiseId()).orElse(null);
							if (pr != null) {
								pj.setPieceRequise(pr);
							}
						}
						entityToSave.getPiecesJointes().add(pj);
					}
				}
			}

			// Sauvegarder toutes les demandes (le cascade sauvegardera aussi les associations)
			List<Demande> itemsSaved = demandeRepository.saveAll(items);
			if (itemsSaved == null) {
				throw new InternalErrorException(functionalError.SAVE_FAIL("demande", locale));
			}

		// Create EtapeValidation, notifications, historique and audit for each saved demande
			for (Demande savedDemande : itemsSaved) {
				// Create EtapeValidation from EtapeWorkflow (only if none exist yet, to prevent duplicates)
				if (savedDemande.getTypeDocument() != null) {
					List<EtapeValidation> existingEtapes = etapeValidationRepository.findByDemandeId(savedDemande.getId(), false);
					if (existingEtapes == null || existingEtapes.isEmpty()) {
						List<EtapeWorkflow> workflows = etapeWorkflowRepository.findByTypeDocumentId(savedDemande.getTypeDocument().getId(), false);
						if (workflows != null && !workflows.isEmpty()) {
							// Sort by niveau
							workflows.sort((a, b) -> Integer.compare(a.getNiveau(), b.getNiveau()));
							
							for (EtapeWorkflow ew : workflows) {
								EtapeValidation ev = new EtapeValidation();
								ev.setNiveau(ew.getNiveau());
								ev.setStatut("EN_ATTENTE");
								ev.setDateDebut(new Date());
								ev.setDemande(savedDemande);
								ev.setEtapeWorkflow(ew);
								
								// Find validator by role
								if (ew.getRoleValidateur() != null) {
									List<User> validators = userRepository.findByRole(ew.getRoleValidateur(), false);
									if (validators != null && !validators.isEmpty()) {
										ev.setUser(validators.get(0)); // Assign first validator
										
										// Notify ALL validators with the matching role
										for (User v : validators) {
											Notification notif = new Notification();
											notif.setCanal("IN_APP");
											notif.setType("VALIDATION_REQUIRED");
											notif.setMessage("Nouvelle demande à valider: " + savedDemande.getNumeroReference());
											notif.setStatutEnvoi("NON_LU");
											notif.setDateEnvoi(new Date());
											notif.setUser(v);
											notif.setDemande(savedDemande);
											notif.setCreatedBy(request.getUser());
											notif.setCreatedAt(Utilities.getCurrentDate());
											notif.setIsDeleted(false);
											notificationRepository.save(notif);
										}
									}
								}
								ev.setCreatedBy(request.getUser());
								ev.setCreatedAt(Utilities.getCurrentDate());
								ev.setIsDeleted(false);
								etapeValidationRepository.save(ev);
							}
						}
					}
				}

				// Create HistoriqueAction
				HistoriqueAction ha = new HistoriqueAction();
				ha.setAction("SOUMISE");
				ha.setDateAction(new Date());
				ha.setCommentaire("Demande soumise pour validation");
				ha.setDemande(savedDemande);
				if (savedDemande.getUser() != null) {
					ha.setUser(savedDemande.getUser());
				}
				ha.setCreatedBy(request.getUser());
				ha.setCreatedAt(Utilities.getCurrentDate());
				ha.setIsDeleted(false);
				historiqueActionRepository.save(ha);

				// Create JournalAudit
				JournalAudit ja = new JournalAudit();
				ja.setEntite("Demande");
				ja.setEntiteId(savedDemande.getId());
				ja.setAction("SUBMIT");
				ja.setDateAction(new Date());
				ja.setNouvelleValeur("Statut: SOUMISE, Reference: " + savedDemande.getNumeroReference());
				ja.setDemande(savedDemande);
				if (savedDemande.getUser() != null) {
					ja.setUser(savedDemande.getUser());
				}
				ja.setCreatedBy(request.getUser());
				ja.setCreatedAt(Utilities.getCurrentDate());
				ja.setIsDeleted(false);
				journalAuditRepository.save(ja);
			}

			List<DemandeDto> itemsDto = DemandeTransformer.INSTANCE.toDtos(itemsSaved);
			Status status = new Status();
			status.setCode(StatusCode.SUCCESS);
			status.setMessage(StatusMessage.SUCCESS);

			response.setHttpCode(HttpStatus.CREATED.value());
			response.setStatus(status);
			response.setItems(itemsDto);
			response.setHasError(false);
		}

		log.info("----end submitDemande Demande-----");
		return response;
	}

	private String generateNumeroReference() {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
		String datePart = sdf.format(new Date());
		String prefix = "DEM-" + datePart + "-";
		// Count existing references for this month
		try {
			List<Demande> existing = demandeRepository.findByNumeroReferenceStartingWith(prefix);
			int nextNum = existing.size() + 1;
			return prefix + String.format("%04d", nextNum);
		} catch (Exception e) {
			// Fallback to random if error
			return prefix + String.format("%04d", (int)(Math.random() * 10000));
		}
	}
}
