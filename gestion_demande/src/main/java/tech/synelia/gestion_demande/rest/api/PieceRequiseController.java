/*
 * Java controller for entity table piece_requise 
 * Created on 2026-04-23
 */

package tech.synelia.gestion_demande.rest.api;

import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.http.ResponseEntity;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.transaction.CannotCreateTransactionException;
import org.springframework.transaction.TransactionSystemException;

import java.net.URI;
import java.util.Locale;

import tech.synelia.gestion_demande.utils.*;
import tech.synelia.gestion_demande.utils.dto.*;
import tech.synelia.gestion_demande.utils.contract.*;
import tech.synelia.gestion_demande.utils.contract.Request;
import tech.synelia.gestion_demande.utils.contract.Response;
import tech.synelia.gestion_demande.utils.enums.FunctionalityEnum;
import tech.synelia.gestion_demande.business.*;
import tech.synelia.gestion_demande.rest.fact.ControllerFactory;

/**
 * Controller for table "piece_requise"
 */
@Log
@RestController
@RequestMapping(value="/pieceRequise")
public class PieceRequiseController {

    @Autowired
    private HttpServletRequest requestBasic;
    @Autowired
    private FunctionalError functionalError;
    @Autowired
    private ExceptionUtils exceptionUtils;

    private Logger slf4jLogger = LoggerFactory.getLogger(getClass());

    @Autowired
    private ControllerFactory<PieceRequiseDto> controllerFactory;
    @Autowired
    private PieceRequiseBusiness pieceRequiseBusiness;

    @RequestMapping(value="/create",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public ResponseEntity<Response<PieceRequiseDto>> create(@RequestBody Request<PieceRequiseDto> request) throws Exception {
        log.info("start method /pieceRequise/create");
        Response<PieceRequiseDto> response = controllerFactory.create(pieceRequiseBusiness, request, FunctionalityEnum.CREATE_PIECE_REQUISE);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .buildAndExpand(response.getItems().get(0))
                .toUri();
        log.info("end method /pieceRequise/create");
        return ResponseEntity.created(uri).body(response);
    }

    @RequestMapping(value="/update",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<PieceRequiseDto> update(@RequestBody Request<PieceRequiseDto> request) throws Exception{
        log.info("start method /pieceRequise/update");
        Response<PieceRequiseDto> response = controllerFactory.update(pieceRequiseBusiness, request, FunctionalityEnum.UPDATE_PIECE_REQUISE);
        log.info("end method /pieceRequise/update");
        return response;
    }

    @RequestMapping(value="/delete",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<PieceRequiseDto> delete(@RequestBody Request<PieceRequiseDto> request) throws Exception{
        log.info("start method /pieceRequise/delete");
        Response<PieceRequiseDto> response = controllerFactory.delete(pieceRequiseBusiness, request, FunctionalityEnum.DELETE_PIECE_REQUISE);
        log.info("end method /pieceRequise/delete");
        return response;
    }

    @RequestMapping(value="/getByCriteria",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<PieceRequiseDto> getByCriteria(@RequestBody Request<PieceRequiseDto> request) throws Exception{
        log.info("start method /pieceRequise/getByCriteria");
        Response<PieceRequiseDto> response = controllerFactory.getByCriteria(pieceRequiseBusiness, request, FunctionalityEnum.VIEW_PIECE_REQUISE);
        log.info("end method /pieceRequise/getByCriteria");
        return response;
    }
}