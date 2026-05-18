

/*
 * Java controller for entity table type_document 
 * Created on 2025-08-18 ( Time 17:20:46 )
 * Generator tool : Telosys Tools Generator ( version 3.3.0 )
 * Copyright 2017 Savoir Faire Linux. All Rights Reserved.
 */

package tech.synelia.gestion_demande.rest.api;

import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.transaction.CannotCreateTransactionException;
import org.springframework.transaction.TransactionSystemException;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

import tech.synelia.gestion_demande.utils.*;
import tech.synelia.gestion_demande.utils.dto.*;
import tech.synelia.gestion_demande.utils.contract.*;
import tech.synelia.gestion_demande.utils.contract.Request;
import tech.synelia.gestion_demande.utils.contract.Response;
import tech.synelia.gestion_demande.utils.enums.FunctionalityEnum;
import tech.synelia.gestion_demande.business.*;
import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.rest.fact.ControllerFactory;
import tech.synelia.gestion_demande.dao.repository.TypeDocumentRepository;

/**
Controller for table "type_document"
 * 
 * @author SFL Back-End developper
 *
 */
@Log
@RestController
@RequestMapping(value="/typeDocument")
public class TypeDocumentController {

     @Autowired
	 private HttpServletRequest requestBasic;
	 @Autowired
	 private FunctionalError functionalError;
	 @Autowired
	 private ExceptionUtils exceptionUtils;

	 private Logger slf4jLogger = LoggerFactory.getLogger(getClass());

	@Autowired
    private ControllerFactory<TypeDocumentDto> controllerFactory;
	@Autowired
	private TypeDocumentBusiness typeDocumentBusiness;

	@Autowired
	private ParamsUtils paramsUtils;

	@Autowired
	private TypeDocumentRepository typeDocumentRepository;

	@RequestMapping(value="/create",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public ResponseEntity<Response<TypeDocumentDto>> create(@RequestBody Request<TypeDocumentDto> request) throws Exception {
    	log.info("start method /typeDocument/create");
        Response<TypeDocumentDto> response = controllerFactory.create(typeDocumentBusiness, request, FunctionalityEnum.CREATE_TYPE_DOCUMENT);
		URI uri = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.buildAndExpand(response.getItems().get(0))
				.toUri();
		log.info("end method /typeDocument/create");
        return ResponseEntity.created(uri).body(response);
    }

	@RequestMapping(value="/update",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<TypeDocumentDto> update(@RequestBody Request<TypeDocumentDto> request) throws Exception{
    	log.info("start method /typeDocument/update");
        Response<TypeDocumentDto> response = controllerFactory.update(typeDocumentBusiness, request, FunctionalityEnum.UPDATE_TYPE_DOCUMENT);
		log.info("end method /typeDocument/update");
        return response;
    }

	@RequestMapping(value="/delete",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<TypeDocumentDto> delete(@RequestBody Request<TypeDocumentDto> request) throws Exception{
    	log.info("start method /typeDocument/delete");
        Response<TypeDocumentDto> response = controllerFactory.delete(typeDocumentBusiness, request, FunctionalityEnum.DELETE_TYPE_DOCUMENT);
		log.info("end method /typeDocument/delete");
        return response;
    }

	@RequestMapping(value="/getByCriteria",method=RequestMethod.POST,consumes = {"application/json"},produces={"application/json"})
    public Response<TypeDocumentDto> getByCriteria(@RequestBody Request<TypeDocumentDto> request) throws Exception{
    	log.info("start method /typeDocument/getByCriteria");
        Response<TypeDocumentDto> response = controllerFactory.getByCriteria(typeDocumentBusiness, request, FunctionalityEnum.VIEW_TYPE_DOCUMENT);
		log.info("end method /typeDocument/getByCriteria");
        return response;
    }

	@PostMapping("/upload-template/{id}")
	public ResponseEntity<Map<String, Object>> uploadTemplate(
			@PathVariable Integer id,
			@RequestParam("file") MultipartFile file) {
		log.info("start method /typeDocument/upload-template/" + id);
		Map<String, Object> response = new HashMap<>();
		try {
			TypeDocument typeDocument = typeDocumentRepository.findOne(id, false);
			if (typeDocument == null) {
				response.put("hasError", true);
				response.put("message", "Type de document non trouvé");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
			}

			String templateDir = paramsUtils.getTemplateDirectory();
			Path templatePath = Paths.get(templateDir);
			if (!templatePath.isAbsolute()) {
				templatePath = Paths.get(System.getProperty("user.dir"), templateDir);
			}
			Files.createDirectories(templatePath);

			String originalFilename = file.getOriginalFilename();
			String safeName = UUID.randomUUID().toString() + "_" + (originalFilename != null ? originalFilename : "template.docx");
			Path targetPath = templatePath.resolve(safeName);
			Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

			typeDocument.setModelePdf(targetPath.toAbsolutePath().toString());
			typeDocumentRepository.save(typeDocument);

			response.put("hasError", false);
			response.put("message", "Template uploadé avec succès");
			response.put("filePath", targetPath.toAbsolutePath().toString());
			log.info("end method /typeDocument/upload-template/" + id + " - saved to " + targetPath.toAbsolutePath());
			return ResponseEntity.ok(response);
		} catch (IOException e) {
			slf4jLogger.error("Erreur upload template: " + e.getMessage());
			response.put("hasError", true);
			response.put("message", "Erreur lors de l'upload: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
		}
	}

	@RequestMapping(value = "/custom", method = RequestMethod.POST, consumes = {
	   "application/json" }, produces = { "application/json" })
	 public Response<TypeDocumentDto> custom(@RequestBody Request<TypeDocumentDto> request) throws Exception{
	  log.info("TypeDocumentDto method /$/custom");
	  Response<TypeDocumentDto> response = new Response<TypeDocumentDto>();
	  String languageID = (String) requestBasic.getAttribute("CURRENT_LANGUAGE_IDENTIFIER");
	  Locale locale = new Locale(languageID, "");
	  try {
	   response = Validate.validateList(request, response, functionalError, locale);
	   if (!response.isHasError()) {
	    response = typeDocumentBusiness.custom(request, locale);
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
	  slf4jLogger.info("end method /TypeDocumentDto/custom");
	  return response;
	 }
}
