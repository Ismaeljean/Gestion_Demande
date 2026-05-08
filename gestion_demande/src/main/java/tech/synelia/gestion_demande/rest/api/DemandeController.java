package tech.synelia.gestion_demande.rest.api;

import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;
import java.util.Locale;

import tech.synelia.gestion_demande.utils.*;
import tech.synelia.gestion_demande.utils.dto.*;
import tech.synelia.gestion_demande.utils.contract.*;
import tech.synelia.gestion_demande.utils.enums.FunctionalityEnum;
import tech.synelia.gestion_demande.business.*;
import tech.synelia.gestion_demande.rest.fact.ControllerFactory;

@Log
@RestController
@RequestMapping(value="/demande")
public class DemandeController {

     @Autowired
	 private HttpServletRequest requestBasic;
	 @Autowired
	 private FunctionalError functionalError;
	 @Autowired
	 private ExceptionUtils exceptionUtils;

	 private Logger slf4jLogger = LoggerFactory.getLogger(getClass());

	@Autowired
    private ControllerFactory<DemandeDto> controllerFactory;
	@Autowired
	private DemandeBusiness demandeBusiness;

	@RequestMapping(value="/create",method=RequestMethod.POST,consumes = {"multipart/form-data"},produces={"application/json"})
    public ResponseEntity<Response<DemandeDto>> create(
    		@RequestParam(value="request", required=false) String requestJson,
    		@RequestParam(value="files", required=false) MultipartFile[] files) throws Exception {
    	log.info("start method /demande/create");
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        Request<DemandeDto> request = mapper.readValue(requestJson, new TypeReference<Request<DemandeDto>>() {});
        Response<DemandeDto> response = demandeBusiness.saveBrouillon(request, new Locale("fr"));
        if (response.isHasError() || response.getItems() == null || response.getItems().isEmpty()) {
        	String code = (response.getStatus() != null ? response.getStatus().getCode().toString() : "N/A");
        	String msg = (response.getStatus() != null ? response.getStatus().getMessage() : "Unknown error");
        	slf4jLogger.info("Erreur| code: " + code + " -  message: " + msg);
        	return ResponseEntity.badRequest().body(response);
        }
		URI uri = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.buildAndExpand(response.getItems().get(0))
				.toUri();
		log.info("end method /demande/create");
        return ResponseEntity.created(uri).body(response);
    }

	@RequestMapping(value="/saveBrouillon",method=RequestMethod.POST,consumes = {"multipart/form-data"},produces={"application/json"})
    public ResponseEntity<Response<DemandeDto>> saveBrouillon(
    		@RequestParam(value="request", required=false) String requestJson,
    		@RequestParam(value="files", required=false) MultipartFile[] files) throws Exception {
    	log.info("start method /demande/saveBrouillon");
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        Request<DemandeDto> request = mapper.readValue(requestJson, new TypeReference<Request<DemandeDto>>() {});
        Response<DemandeDto> response = demandeBusiness.saveBrouillon(request, new Locale("fr"));
        if (response.isHasError() || response.getItems() == null || response.getItems().isEmpty()) {
        	String code = (response.getStatus() != null ? response.getStatus().getCode().toString() : "N/A");
        	String msg = (response.getStatus() != null ? response.getStatus().getMessage() : "Unknown error");
        	slf4jLogger.info("Erreur| code: " + code + " -  message: " + msg);
        	return ResponseEntity.badRequest().body(response);
        }
		URI uri = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.buildAndExpand(response.getItems().get(0))
				.toUri();
		log.info("end method /demande/saveBrouillon");
        return ResponseEntity.created(uri).body(response);
    }

	@RequestMapping(value="/submit",method=RequestMethod.POST,consumes = {"multipart/form-data"},produces={"application/json"})
    public ResponseEntity<Response<DemandeDto>> submitDemande(
    		@RequestParam(value="request", required=false) String requestJson,
    		@RequestParam(value="files", required=false) MultipartFile[] files) throws Exception {
    	log.info("start method /demande/submit");
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        Request<DemandeDto> request = mapper.readValue(requestJson, new TypeReference<Request<DemandeDto>>() {});
        Response<DemandeDto> response = demandeBusiness.submitDemande(request, new Locale("fr"));
        if (response.isHasError() || response.getItems() == null || response.getItems().isEmpty()) {
        	String code = (response.getStatus() != null ? response.getStatus().getCode().toString() : "N/A");
        	String msg = (response.getStatus() != null ? response.getStatus().getMessage() : "Unknown error");
        	slf4jLogger.info("Erreur| code: " + code + " -  message: " + msg);
        	return ResponseEntity.badRequest().body(response);
        }
		URI uri = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.buildAndExpand(response.getItems().get(0))
				.toUri();
		log.info("end method /demande/submit");
        return ResponseEntity.created(uri).body(response);
    }

	@RequestMapping(value="/updateBrouillon",method=RequestMethod.POST,produces={"application/json"})
    public ResponseEntity<Response<DemandeDto>> updateBrouillon(
    		@RequestParam(value="request", required=false) String requestJson,
    		@RequestParam(value="files", required=false) MultipartFile[] files) throws Exception {
    	log.info("start method /demande/updateBrouillon");
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        Request<DemandeDto> request = mapper.readValue(requestJson, new TypeReference<Request<DemandeDto>>() {});
        Response<DemandeDto> response = demandeBusiness.updateBrouillon(request, new Locale("fr"));
        if (response.isHasError() || response.getItems() == null || response.getItems().isEmpty()) {
        	String code = (response.getStatus() != null ? response.getStatus().getCode().toString() : "N/A");
        	String msg = (response.getStatus() != null ? response.getStatus().getMessage() : "Unknown error");
        	slf4jLogger.info("Erreur| code: " + code + " -  message: " + msg);
        	return ResponseEntity.badRequest().body(response);
        }
		log.info("end method /demande/updateBrouillon");
        return ResponseEntity.ok(response);
    }

	@RequestMapping(value="/update",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<DemandeDto> update(@RequestBody Request<DemandeDto> request) throws Exception{
    	log.info("start method /demande/update");
        Response<DemandeDto> response = controllerFactory.update(demandeBusiness, request, FunctionalityEnum.UPDATE_DEMANDE);
		log.info("end method /demande/update");
        return response;
    }

	@RequestMapping(value="/delete",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<DemandeDto> delete(@RequestBody Request<DemandeDto> request) throws Exception{
    	log.info("start method /demande/delete");
        Response<DemandeDto> response = controllerFactory.delete(demandeBusiness, request, FunctionalityEnum.DELETE_DEMANDE);
		log.info("end method /demande/delete");
        return response;
    }

	@RequestMapping(value="/getByCriteria",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<DemandeDto> getByCriteria(@RequestBody Request<DemandeDto> request) throws Exception{
    	log.info("start method /demande/getByCriteria");
        Response<DemandeDto> response = controllerFactory.getByCriteria(demandeBusiness, request, FunctionalityEnum.VIEW_DEMANDE);
		log.info("end method /demande/getByCriteria");
        return response;
    }

    @RequestMapping(value = "/custom", method = RequestMethod.POST, consumes = {
	   "application/json" }, produces = { "application/json" })
	 public Response<DemandeDto> custom(@RequestBody Request<DemandeDto> request) throws Exception{
	  log.info("DemandeDto method /$/custom");
	  Response<DemandeDto> response = new Response<DemandeDto>();
	  String languageID = (String) requestBasic.getAttribute("CURRENT_LANGUAGE_IDENTIFIER");
	  Locale locale = new Locale(languageID, "");
	  try {
	   response = Validate.validateList(request, response, functionalError, locale);
	   if (!response.isHasError()) {
	    response = demandeBusiness.custom(request, locale);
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
	  } catch (Exception e) {
	   exceptionUtils.EXCEPTION(response, locale, e);
	  }
	  slf4jLogger.info("end method /DemandeDto/custom");
	  return response;
	 }
}
