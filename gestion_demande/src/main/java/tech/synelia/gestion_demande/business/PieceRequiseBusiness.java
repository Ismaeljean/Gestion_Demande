/*
 * Java business for entity table piece_requise 
 * Created on 2026-04-23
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
import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.*;

/**
 * BUSINESS for table "piece_requise"
 */
@Log
@Component
public class PieceRequiseBusiness implements IBasicBusiness<Request<PieceRequiseDto>, Response<PieceRequiseDto>> {

    private Response<PieceRequiseDto> response;
    @Autowired
    private PieceRequiseRepository pieceRequiseRepository;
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

    public PieceRequiseBusiness() {
        dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    }
    
    @Override
    public Response<PieceRequiseDto> create(Request<PieceRequiseDto> request, Locale locale) throws ParseException {
        log.info("----begin create PieceRequise-----");

        Response<PieceRequiseDto> response = new Response<PieceRequiseDto>();
        List<PieceRequise> items = new ArrayList<PieceRequise>();
            
        for (PieceRequiseDto dto : request.getDatas()) {
            Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
            fieldsToVerify.put("nom", dto.getNom());
            fieldsToVerify.put("typeDocumentId", dto.getTypeDocumentId());
            
            if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
                throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
            }

            TypeDocument existingTypeDocument = null;
            if (dto.getTypeDocumentId() != null && dto.getTypeDocumentId() > 0) {
                existingTypeDocument = typeDocumentRepository.findOne(dto.getTypeDocumentId(), false);
                if (existingTypeDocument == null) {
                    throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("typeDocument typeDocumentId -> " + dto.getTypeDocumentId(), locale));
                }
            }
            
            PieceRequise entityToSave = null;
            entityToSave = PieceRequiseTransformer.INSTANCE.toEntity(dto, existingTypeDocument);
            entityToSave.setCreatedBy(request.getUser());
            entityToSave.setCreatedAt(Utilities.getCurrentDate());
            entityToSave.setIsDeleted(false);
            items.add(entityToSave);
        }

        if (!items.isEmpty()) {
            List<PieceRequise> itemsSaved = pieceRequiseRepository.saveAll((Iterable<PieceRequise>) items);
            if (itemsSaved == null) {
                throw new InternalErrorException(functionalError.SAVE_FAIL("pieceRequise", locale));
            }
            List<PieceRequiseDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) 
                ? PieceRequiseTransformer.INSTANCE.toLiteDtos(itemsSaved) 
                : PieceRequiseTransformer.INSTANCE.toDtos(itemsSaved);

            Status status = new Status();
            status.setCode(StatusCode.SUCCESS);
            status.setMessage(StatusMessage.SUCCESS);

            response.setHttpCode(HttpStatus.CREATED.value());
            response.setStatus(status);
            response.setItems(itemsDto);
            response.setHasError(false);
        }

        log.info("----end create PieceRequise-----");
        return response;
    }

    @Override
    public Response<PieceRequiseDto> update(Request<PieceRequiseDto> request, Locale locale) throws ParseException {
        log.info("----begin update PieceRequise-----");

        Response<PieceRequiseDto> response = new Response<PieceRequiseDto>();
        List<PieceRequise> items = new ArrayList<PieceRequise>();
            
        for (PieceRequiseDto dto : request.getDatas()) {
            Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
            fieldsToVerify.put("id", dto.getId());
            if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
                throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
            }

            PieceRequise entityToSave = null;
            entityToSave = pieceRequiseRepository.findOne(dto.getId(), false);
            if (entityToSave == null) {
                throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("pieceRequise id -> " + dto.getId(), locale));
            }

            if (Utilities.notBlank(dto.getNom())) {
                entityToSave.setNom(dto.getNom());
            }
            if (dto.getDescription() != null) {
                entityToSave.setDescription(dto.getDescription());
            }
            if (dto.getObligatoire() != null) {
                entityToSave.setObligatoire(dto.getObligatoire());
            }
            if (Utilities.notBlank(dto.getFormatAutorise())) {
                entityToSave.setFormatAutorise(dto.getFormatAutorise());
            }
            if (dto.getTailleMaxMo() != null) {
                entityToSave.setTailleMaxMo(dto.getTailleMaxMo());
            }
            
            entityToSave.setUpdatedBy(request.getUser());
            entityToSave.setUpdatedAt(Utilities.getCurrentDate());
            items.add(entityToSave);
        }

        if (!items.isEmpty()) {
            List<PieceRequise> itemsSaved = pieceRequiseRepository.saveAll((Iterable<PieceRequise>) items);
            if (itemsSaved == null) {
                throw new InternalErrorException(functionalError.SAVE_FAIL("pieceRequise", locale));
            }
            List<PieceRequiseDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) 
                ? PieceRequiseTransformer.INSTANCE.toLiteDtos(itemsSaved) 
                : PieceRequiseTransformer.INSTANCE.toDtos(itemsSaved);

            Status status = new Status();
            status.setCode(StatusCode.SUCCESS);
            status.setMessage(StatusMessage.SUCCESS);

            response.setHttpCode(HttpStatus.OK.value());
            response.setStatus(status);
            response.setItems(itemsDto);
            response.setHasError(false);
        }

        log.info("----end update PieceRequise-----");
        return response;
    }

    @Override
    public Response<PieceRequiseDto> delete(Request<PieceRequiseDto> request, Locale locale) {
        log.info("----begin delete PieceRequise-----");

        Response<PieceRequiseDto> response = new Response<PieceRequiseDto>();
        List<PieceRequise> items = new ArrayList<PieceRequise>();
            
        for (PieceRequiseDto dto : request.getDatas()) {
            Map<String, java.lang.Object> fieldsToVerify = new HashMap<String, java.lang.Object>();
            fieldsToVerify.put("id", dto.getId());
            if (!Validate.RequiredValue(fieldsToVerify).isGood()) {
                throw new InvalidEntityException(functionalError.FIELD_EMPTY(Validate.getValidate().getField(), locale));
            }

            PieceRequise existingEntity = pieceRequiseRepository.findOne(dto.getId(), false);
            if (existingEntity == null) {
                throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("pieceRequise -> " + dto.getId(), locale));
            }

            existingEntity.setDeletedBy(request.getUser());
            existingEntity.setIsDeleted(true);
            items.add(existingEntity);
        }

        if (!items.isEmpty()) {
            pieceRequiseRepository.saveAll((Iterable<PieceRequise>) items);

            Status status = new Status();
            status.setCode(StatusCode.SUCCESS);
            status.setMessage(StatusMessage.SUCCESS);

            response.setHttpCode(HttpStatus.OK.value());
            response.setStatus(status);
            response.setHasError(false);
        }

        log.info("----end delete PieceRequise-----");
        return response;
    }

    @Override
    public Response<PieceRequiseDto> getByCriteria(Request<PieceRequiseDto> request, Locale locale) throws Exception {
        log.info("----begin get PieceRequise-----");

        Response<PieceRequiseDto> response = new Response<PieceRequiseDto>();
        List<PieceRequise> items = pieceRequiseRepository.getByCriteria(request, em, locale);

        if (items != null && !items.isEmpty()) {
            List<PieceRequiseDto> itemsDto = (Utilities.isTrue(request.getIsSimpleLoading())) 
                ? PieceRequiseTransformer.INSTANCE.toLiteDtos(items) 
                : PieceRequiseTransformer.INSTANCE.toDtos(items);

            Status status = new Status();
            status.setCode(StatusCode.SUCCESS);
            status.setMessage(StatusMessage.SUCCESS);

            response.setItems(itemsDto);
            response.setHasError(false);
            response.setHttpCode(HttpStatus.OK.value());
            response.setStatus(status);
            response.setCount(pieceRequiseRepository.count(request, em, locale));
        } else {
            response.setStatus(functionalError.DATA_EMPTY("pieceRequise", locale));
            response.setHasError(false);
            return response;
        }

        log.info("----end get PieceRequise-----");
        return response;
    }
}