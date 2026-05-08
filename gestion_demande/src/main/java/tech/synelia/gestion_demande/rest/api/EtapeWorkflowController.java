

/*
 * Java controller for entity table etape_workflow 
 * Created on 2025-08-18 ( Time 17:20:43 )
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
Controller for table "etape_workflow"
 * 
 * @author SFL Back-End developper
 *
 */
@Log
@RestController
@RequestMapping(value="/etapeWorkflow")
public class EtapeWorkflowController {

     @Autowired
	 private HttpServletRequest requestBasic;
	 @Autowired
	 private FunctionalError functionalError;
	 @Autowired
	 private ExceptionUtils exceptionUtils;

	 private Logger slf4jLogger = LoggerFactory.getLogger(getClass());

	@Autowired
    private ControllerFactory<EtapeWorkflowDto> controllerFactory;
	@Autowired
	private EtapeWorkflowBusiness etapeWorkflowBusiness;

	@RequestMapping(value="/create",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public ResponseEntity<Response<EtapeWorkflowDto>> create(@RequestBody Request<EtapeWorkflowDto> request) throws Exception {
    	log.info("start method /etapeWorkflow/create");
        Response<EtapeWorkflowDto> response = controllerFactory.create(etapeWorkflowBusiness, request, FunctionalityEnum.CREATE_ETAPE_WORKFLOW);
		URI uri = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.buildAndExpand(response.getItems().get(0))
				.toUri();
		log.info("end method /etapeWorkflow/create");
        return ResponseEntity.created(uri).body(response);
    }

	@RequestMapping(value="/update",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<EtapeWorkflowDto> update(@RequestBody Request<EtapeWorkflowDto> request) throws Exception{
    	log.info("start method /etapeWorkflow/update");
        Response<EtapeWorkflowDto> response = controllerFactory.update(etapeWorkflowBusiness, request, FunctionalityEnum.UPDATE_ETAPE_WORKFLOW);
		log.info("end method /etapeWorkflow/update");
        return response;
    }

	@RequestMapping(value="/delete",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<EtapeWorkflowDto> delete(@RequestBody Request<EtapeWorkflowDto> request) throws Exception{
    	log.info("start method /etapeWorkflow/delete");
        Response<EtapeWorkflowDto> response = controllerFactory.delete(etapeWorkflowBusiness, request, FunctionalityEnum.DELETE_ETAPE_WORKFLOW);
		log.info("end method /etapeWorkflow/delete");
        return response;
    }

	@RequestMapping(value="/getByCriteria",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<EtapeWorkflowDto> getByCriteria(@RequestBody Request<EtapeWorkflowDto> request) throws Exception{
    	log.info("start method /etapeWorkflow/getByCriteria");
        Response<EtapeWorkflowDto> response = controllerFactory.getByCriteria(etapeWorkflowBusiness, request, FunctionalityEnum.VIEW_ETAPE_WORKFLOW);
		log.info("end method /etapeWorkflow/getByCriteria");
        return response;
    }

    @RequestMapping(value = "/custom", method = RequestMethod.POST, consumes = {
	   "application/json" }, produces = { "application/json" })
	 public Response<EtapeWorkflowDto> custom(@RequestBody Request<EtapeWorkflowDto> request) throws Exception{
	  log.info("EtapeWorkflowDto method /$/custom");
	  Response<EtapeWorkflowDto> response = new Response<EtapeWorkflowDto>();
	  String languageID = (String) requestBasic.getAttribute("CURRENT_LANGUAGE_IDENTIFIER");
	  Locale locale = new Locale(languageID, "");
	  try {
	   response = Validate.validateList(request, response, functionalError, locale);
	   if (!response.isHasError()) {
	    response = etapeWorkflowBusiness.custom(request, locale);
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
	  slf4jLogger.info("end method /EtapeWorkflowDto/custom");
	  return response;
	 }
}
