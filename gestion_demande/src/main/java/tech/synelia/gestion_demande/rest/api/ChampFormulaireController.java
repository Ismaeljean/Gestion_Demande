

/*
 * Java controller for entity table champ_formulaire 
 * Created on 2025-08-18 ( Time 17:20:41 )
 * Generator tool : Telosys Tools Generator ( version 3.3.0 )
 * Copyright 2017 Savoir Faire Linux. All Rights Reserved.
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
Controller for table "champ_formulaire"
 * 
 * @author SFL Back-End developper
 *
 */
@Log
@RestController
@RequestMapping(value="/champFormulaire")
public class ChampFormulaireController {

     @Autowired
	 private HttpServletRequest requestBasic;
	 @Autowired
	 private FunctionalError functionalError;
	 @Autowired
	 private ExceptionUtils exceptionUtils;

	 private Logger slf4jLogger = LoggerFactory.getLogger(getClass());

	@Autowired
    private ControllerFactory<ChampFormulaireDto> controllerFactory;
	@Autowired
	private ChampFormulaireBusiness champFormulaireBusiness;

	@RequestMapping(value="/create",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public ResponseEntity<Response<ChampFormulaireDto>> create(@RequestBody Request<ChampFormulaireDto> request) throws Exception {
    	log.info("start method /champFormulaire/create");
        Response<ChampFormulaireDto> response = controllerFactory.create(champFormulaireBusiness, request, FunctionalityEnum.CREATE_CHAMP_FORMULAIRE);
		URI uri = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.buildAndExpand(response.getItems().get(0))
				.toUri();
		log.info("end method /champFormulaire/create");
        return ResponseEntity.created(uri).body(response);
    }

	@RequestMapping(value="/update",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<ChampFormulaireDto> update(@RequestBody Request<ChampFormulaireDto> request) throws Exception{
    	log.info("start method /champFormulaire/update");
        Response<ChampFormulaireDto> response = controllerFactory.update(champFormulaireBusiness, request, FunctionalityEnum.UPDATE_CHAMP_FORMULAIRE);
		log.info("end method /champFormulaire/update");
        return response;
    }

	@RequestMapping(value="/delete",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<ChampFormulaireDto> delete(@RequestBody Request<ChampFormulaireDto> request) throws Exception{
    	log.info("start method /champFormulaire/delete");
        Response<ChampFormulaireDto> response = controllerFactory.delete(champFormulaireBusiness, request, FunctionalityEnum.DELETE_CHAMP_FORMULAIRE);
		log.info("end method /champFormulaire/delete");
        return response;
    }

	@RequestMapping(value="/getByCriteria",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<ChampFormulaireDto> getByCriteria(@RequestBody Request<ChampFormulaireDto> request) throws Exception{
    	log.info("start method /champFormulaire/getByCriteria");
        Response<ChampFormulaireDto> response = controllerFactory.getByCriteria(champFormulaireBusiness, request, FunctionalityEnum.VIEW_CHAMP_FORMULAIRE);
		log.info("end method /champFormulaire/getByCriteria");
        return response;
    }

    @RequestMapping(value = "/custom", method = RequestMethod.POST, consumes = {
	   "application/json" }, produces = { "application/json" })
	 public Response<ChampFormulaireDto> custom(@RequestBody Request<ChampFormulaireDto> request) throws Exception{
	  log.info("ChampFormulaireDto method /$/custom");
	  Response<ChampFormulaireDto> response = new Response<ChampFormulaireDto>();
	  String languageID = (String) requestBasic.getAttribute("CURRENT_LANGUAGE_IDENTIFIER");
	  Locale locale = new Locale(languageID, "");
	  try {
	   response = Validate.validateList(request, response, functionalError, locale);
	   if (!response.isHasError()) {
	    response = champFormulaireBusiness.custom(request, locale);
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
	  slf4jLogger.info("end method /ChampFormulaireDto/custom");
	  return response;
	 }
}
