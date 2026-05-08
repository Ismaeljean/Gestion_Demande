

/*
 * Java controller for entity table historique_action 
 * Created on 2025-08-18 ( Time 17:20:44 )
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
Controller for table "historique_action"
 * 
 * @author SFL Back-End developper
 *
 */
@Log
@RestController
@RequestMapping(value="/historiqueAction")
public class HistoriqueActionController {

     @Autowired
	 private HttpServletRequest requestBasic;
	 @Autowired
	 private FunctionalError functionalError;
	 @Autowired
	 private ExceptionUtils exceptionUtils;

	 private Logger slf4jLogger = LoggerFactory.getLogger(getClass());

	@Autowired
    private ControllerFactory<HistoriqueActionDto> controllerFactory;
	@Autowired
	private HistoriqueActionBusiness historiqueActionBusiness;

	@RequestMapping(value="/create",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public ResponseEntity<Response<HistoriqueActionDto>> create(@RequestBody Request<HistoriqueActionDto> request) throws Exception {
    	log.info("start method /historiqueAction/create");
        Response<HistoriqueActionDto> response = controllerFactory.create(historiqueActionBusiness, request, FunctionalityEnum.CREATE_HISTORIQUE_ACTION);
		URI uri = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.buildAndExpand(response.getItems().get(0))
				.toUri();
		log.info("end method /historiqueAction/create");
        return ResponseEntity.created(uri).body(response);
    }

	@RequestMapping(value="/update",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<HistoriqueActionDto> update(@RequestBody Request<HistoriqueActionDto> request) throws Exception{
    	log.info("start method /historiqueAction/update");
        Response<HistoriqueActionDto> response = controllerFactory.update(historiqueActionBusiness, request, FunctionalityEnum.UPDATE_HISTORIQUE_ACTION);
		log.info("end method /historiqueAction/update");
        return response;
    }

	@RequestMapping(value="/delete",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<HistoriqueActionDto> delete(@RequestBody Request<HistoriqueActionDto> request) throws Exception{
    	log.info("start method /historiqueAction/delete");
        Response<HistoriqueActionDto> response = controllerFactory.delete(historiqueActionBusiness, request, FunctionalityEnum.DELETE_HISTORIQUE_ACTION);
		log.info("end method /historiqueAction/delete");
        return response;
    }

	@RequestMapping(value="/getByCriteria",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<HistoriqueActionDto> getByCriteria(@RequestBody Request<HistoriqueActionDto> request) throws Exception{
    	log.info("start method /historiqueAction/getByCriteria");
        Response<HistoriqueActionDto> response = controllerFactory.getByCriteria(historiqueActionBusiness, request, FunctionalityEnum.VIEW_HISTORIQUE_ACTION);
		log.info("end method /historiqueAction/getByCriteria");
        return response;
    }

    @RequestMapping(value = "/custom", method = RequestMethod.POST, consumes = {
	   "application/json" }, produces = { "application/json" })
	 public Response<HistoriqueActionDto> custom(@RequestBody Request<HistoriqueActionDto> request) throws Exception{
	  log.info("HistoriqueActionDto method /$/custom");
	  Response<HistoriqueActionDto> response = new Response<HistoriqueActionDto>();
	  String languageID = (String) requestBasic.getAttribute("CURRENT_LANGUAGE_IDENTIFIER");
	  Locale locale = new Locale(languageID, "");
	  try {
	   response = Validate.validateList(request, response, functionalError, locale);
	   if (!response.isHasError()) {
	    response = historiqueActionBusiness.custom(request, locale);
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
	  slf4jLogger.info("end method /HistoriqueActionDto/custom");
	  return response;
	 }
}
