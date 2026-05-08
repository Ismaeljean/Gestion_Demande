

/*
 * Java controller for entity table valeur_champ 
 * Created on 2025-08-18 ( Time 17:20:47 )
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
Controller for table "valeur_champ"
 * 
 * @author SFL Back-End developper
 *
 */
@Log
@RestController
@RequestMapping(value="/valeurChamp")
public class ValeurChampController {

     @Autowired
	 private HttpServletRequest requestBasic;
	 @Autowired
	 private FunctionalError functionalError;
	 @Autowired
	 private ExceptionUtils exceptionUtils;

	 private Logger slf4jLogger = LoggerFactory.getLogger(getClass());

	@Autowired
    private ControllerFactory<ValeurChampDto> controllerFactory;
	@Autowired
	private ValeurChampBusiness valeurChampBusiness;

	@RequestMapping(value="/create",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public ResponseEntity<Response<ValeurChampDto>> create(@RequestBody Request<ValeurChampDto> request) throws Exception {
    	log.info("start method /valeurChamp/create");
        Response<ValeurChampDto> response = controllerFactory.create(valeurChampBusiness, request, FunctionalityEnum.CREATE_VALEUR_CHAMP);
		URI uri = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.buildAndExpand(response.getItems().get(0))
				.toUri();
		log.info("end method /valeurChamp/create");
        return ResponseEntity.created(uri).body(response);
    }

	@RequestMapping(value="/update",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<ValeurChampDto> update(@RequestBody Request<ValeurChampDto> request) throws Exception{
    	log.info("start method /valeurChamp/update");
        Response<ValeurChampDto> response = controllerFactory.update(valeurChampBusiness, request, FunctionalityEnum.UPDATE_VALEUR_CHAMP);
		log.info("end method /valeurChamp/update");
        return response;
    }

	@RequestMapping(value="/delete",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<ValeurChampDto> delete(@RequestBody Request<ValeurChampDto> request) throws Exception{
    	log.info("start method /valeurChamp/delete");
        Response<ValeurChampDto> response = controllerFactory.delete(valeurChampBusiness, request, FunctionalityEnum.DELETE_VALEUR_CHAMP);
		log.info("end method /valeurChamp/delete");
        return response;
    }

	@RequestMapping(value="/getByCriteria",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<ValeurChampDto> getByCriteria(@RequestBody Request<ValeurChampDto> request) throws Exception{
    	log.info("start method /valeurChamp/getByCriteria");
        Response<ValeurChampDto> response = controllerFactory.getByCriteria(valeurChampBusiness, request, FunctionalityEnum.VIEW_VALEUR_CHAMP);
		log.info("end method /valeurChamp/getByCriteria");
        return response;
    }

    @RequestMapping(value = "/custom", method = RequestMethod.POST, consumes = {
	   "application/json" }, produces = { "application/json" })
	 public Response<ValeurChampDto> custom(@RequestBody Request<ValeurChampDto> request) throws Exception{
	  log.info("ValeurChampDto method /$/custom");
	  Response<ValeurChampDto> response = new Response<ValeurChampDto>();
	  String languageID = (String) requestBasic.getAttribute("CURRENT_LANGUAGE_IDENTIFIER");
	  Locale locale = new Locale(languageID, "");
	  try {
	   response = Validate.validateList(request, response, functionalError, locale);
	   if (!response.isHasError()) {
	    response = valeurChampBusiness.custom(request, locale);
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
	  slf4jLogger.info("end method /ValeurChampDto/custom");
	  return response;
	 }
}
