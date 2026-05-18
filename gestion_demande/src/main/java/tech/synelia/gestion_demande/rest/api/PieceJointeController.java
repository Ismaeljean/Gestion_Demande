

/*
 * Java controller for entity table piece_jointe 
 * Created on 2025-08-18 ( Time 17:20:45 )
 * Generator tool : Telosys Tools Generator ( version 3.3.0 )
 * Copyright 2017 Savoir Faire Linux. All Rights Reserved.
 */

package tech.synelia.gestion_demande.rest.api;

import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.http.HttpHeaders;
import org.springframework.core.io.InputStreamResource;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.transaction.CannotCreateTransactionException;
import org.springframework.transaction.TransactionSystemException;

import java.io.File;
import java.io.FileInputStream;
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
import tech.synelia.gestion_demande.dao.entity.PieceJointe;
import tech.synelia.gestion_demande.dao.repository.PieceJointeRepository;

/**
Controller for table "piece_jointe"
 * 
 * @author SFL Back-End developper
 *
 */
@Log
@RestController
@RequestMapping(value="/pieceJointe")
public class PieceJointeController {

     @Autowired
	 private HttpServletRequest requestBasic;
	 @Autowired
	 private FunctionalError functionalError;
	 @Autowired
	 private ExceptionUtils exceptionUtils;

	 private Logger slf4jLogger = LoggerFactory.getLogger(getClass());

	@Autowired
    private ControllerFactory<PieceJointeDto> controllerFactory;
	@Autowired
	private PieceJointeBusiness pieceJointeBusiness;
	@Autowired
	private PieceJointeRepository pieceJointeRepository;

	@GetMapping("/download/{id}")
	public ResponseEntity<InputStreamResource> download(@PathVariable Integer id) throws Exception {
		log.info("start method /pieceJointe/download");
		PieceJointe pj = pieceJointeRepository.findById(id).orElse(null);
		if (pj == null) {
			return ResponseEntity.notFound().build();
		}
		File file = new File(pj.getCheminFichier());
		if (!file.exists()) {
			slf4jLogger.warn("Fichier introuvable: {}", pj.getCheminFichier());
			return ResponseEntity.notFound().build();
		}
		log.info("end method /pieceJointe/download");
		return ResponseEntity.ok()
				.contentType(MediaType.APPLICATION_OCTET_STREAM)
				.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + pj.getNomFichier() + "\"")
				.body(new InputStreamResource(new FileInputStream(file)));
	}

	@RequestMapping(value="/create",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public ResponseEntity<Response<PieceJointeDto>> create(@RequestBody Request<PieceJointeDto> request) throws Exception {
    	log.info("start method /pieceJointe/create");
        Response<PieceJointeDto> response = controllerFactory.create(pieceJointeBusiness, request, FunctionalityEnum.CREATE_PIECE_JOINTE);
		URI uri = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.buildAndExpand(response.getItems().get(0))
				.toUri();
		log.info("end method /pieceJointe/create");
        return ResponseEntity.created(uri).body(response);
    }

	@RequestMapping(value="/update",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<PieceJointeDto> update(@RequestBody Request<PieceJointeDto> request) throws Exception{
    	log.info("start method /pieceJointe/update");
        Response<PieceJointeDto> response = controllerFactory.update(pieceJointeBusiness, request, FunctionalityEnum.UPDATE_PIECE_JOINTE);
		log.info("end method /pieceJointe/update");
        return response;
    }

	@RequestMapping(value="/delete",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<PieceJointeDto> delete(@RequestBody Request<PieceJointeDto> request) throws Exception{
    	log.info("start method /pieceJointe/delete");
        Response<PieceJointeDto> response = controllerFactory.delete(pieceJointeBusiness, request, FunctionalityEnum.DELETE_PIECE_JOINTE);
		log.info("end method /pieceJointe/delete");
        return response;
    }

	@RequestMapping(value="/getByCriteria",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<PieceJointeDto> getByCriteria(@RequestBody Request<PieceJointeDto> request) throws Exception{
    	log.info("start method /pieceJointe/getByCriteria");
        Response<PieceJointeDto> response = controllerFactory.getByCriteria(pieceJointeBusiness, request, FunctionalityEnum.VIEW_PIECE_JOINTE);
		log.info("end method /pieceJointe/getByCriteria");
        return response;
    }

    @RequestMapping(value = "/custom", method = RequestMethod.POST, consumes = {
	   "application/json" }, produces = { "application/json" })
	 public Response<PieceJointeDto> custom(@RequestBody Request<PieceJointeDto> request) throws Exception{
	  log.info("PieceJointeDto method /$/custom");
	  Response<PieceJointeDto> response = new Response<PieceJointeDto>();
	  String languageID = (String) requestBasic.getAttribute("CURRENT_LANGUAGE_IDENTIFIER");
	  Locale locale = new Locale(languageID, "");
	  try {
	   response = Validate.validateList(request, response, functionalError, locale);
	   if (!response.isHasError()) {
	    response = pieceJointeBusiness.custom(request, locale);
	   } else {
	    slf4jLogger.info("Erreur| code: {} -  message: {}", response.getStatus().getCode(),
	      response.getStatus().getMessage());
	    return response;
	   }
	   if (!response.isHasError()) {
	    slf4jLogger.info("end method custom");
	    slf4jLogger.info("code: {} -  message: {}", StatusCode.SUCCESS, StatusMessage.SUCCESS);
	   } else {
	    slf4jLogger.info("Erreur| code: {} -  message: {}", response.getStatus().getCode(),
	      response.getStatus().getMessage());
	   }
	  } catch (CannotCreateTransactionException e) {
	   exceptionUtils.CANNOT_CREATE_TRANSACTION_EXCEPTION(response, locale, e);
	  } catch (TransactionSystemException e) {
	   exceptionUtils.TRANSACTION_SYSTEM_EXCEPTION(response, locale, e);
	  }
	  slf4jLogger.info("end method /PieceJointeDto/custom");
	  return response;
	 }
}
