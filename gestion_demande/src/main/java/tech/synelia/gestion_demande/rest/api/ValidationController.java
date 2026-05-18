package tech.synelia.gestion_demande.rest.api;

import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Locale;

import tech.synelia.gestion_demande.utils.*;
import tech.synelia.gestion_demande.utils.dto.*;
import tech.synelia.gestion_demande.utils.contract.*;
import tech.synelia.gestion_demande.business.*;

@Log
@RestController
@RequestMapping(value = "/validation")
public class ValidationController {

    @Autowired
    private HttpServletRequest requestBasic;
    @Autowired
    private ExceptionUtils exceptionUtils;

    private Logger slf4jLogger = LoggerFactory.getLogger(getClass());

    @Autowired
    private ValidationBusiness validationBusiness;

    @RequestMapping(value = "/getPending", method = RequestMethod.POST, consumes = {
            "application/json" }, produces = { "application/json" })
    public Response<EtapeValidationDto> getPending(@RequestBody Request<ValidationDto> request) throws Exception {
        log.info("start method /validation/getPending");
        Response<EtapeValidationDto> response = new Response<>();
        String languageID = (String) requestBasic.getAttribute("CURRENT_LANGUAGE_IDENTIFIER");
        Locale locale = new Locale(languageID, "");
        try {
            response = validationBusiness.getPending(request, locale);
            if (!response.isHasError()) {
                slf4jLogger.info("end method getPending");
            } else {
                slf4jLogger.info("Erreur| code: {} -  message: {}", response.getStatus().getCode(),
                        response.getStatus().getMessage());
            }
        } catch (Exception e) {
            exceptionUtils.EXCEPTION(response, locale, e);
        }
        slf4jLogger.info("end method /validation/getPending");
        return response;
    }

    @RequestMapping(value = "/approve", method = RequestMethod.POST, consumes = {
            "application/json" }, produces = { "application/json" })
    public Response<EtapeValidationDto> approve(@RequestBody Request<ValidationDto> request) throws Exception {
        log.info("start method /validation/approve");
        Response<EtapeValidationDto> response = new Response<>();
        String languageID = (String) requestBasic.getAttribute("CURRENT_LANGUAGE_IDENTIFIER");
        Locale locale = new Locale(languageID, "");
        try {
            response = validationBusiness.approve(request, locale);
            if (!response.isHasError()) {
                slf4jLogger.info("end method approve");
            } else {
                slf4jLogger.info("Erreur| code: {} -  message: {}", response.getStatus().getCode(),
                        response.getStatus().getMessage());
            }
        } catch (Exception e) {
            exceptionUtils.EXCEPTION(response, locale, e);
        }
        slf4jLogger.info("end method /validation/approve");
        return response;
    }

    @RequestMapping(value = "/reject", method = RequestMethod.POST, consumes = {
            "application/json" }, produces = { "application/json" })
    public Response<EtapeValidationDto> reject(@RequestBody Request<ValidationDto> request) throws Exception {
        log.info("start method /validation/reject");
        Response<EtapeValidationDto> response = new Response<>();
        String languageID = (String) requestBasic.getAttribute("CURRENT_LANGUAGE_IDENTIFIER");
        Locale locale = new Locale(languageID, "");
        try {
            response = validationBusiness.reject(request, locale);
            if (!response.isHasError()) {
                slf4jLogger.info("end method reject");
            } else {
                slf4jLogger.info("Erreur| code: {} -  message: {}", response.getStatus().getCode(),
                        response.getStatus().getMessage());
            }
        } catch (Exception e) {
            exceptionUtils.EXCEPTION(response, locale, e);
        }
        slf4jLogger.info("end method /validation/reject");
        return response;
    }

    @RequestMapping(value = "/getHistory", method = RequestMethod.POST, consumes = {
            "application/json" }, produces = { "application/json" })
    public Response<EtapeValidationDto> getHistory(@RequestBody Request<ValidationDto> request) throws Exception {
        log.info("start method /validation/getHistory");
        Response<EtapeValidationDto> response = new Response<>();
        String languageID = (String) requestBasic.getAttribute("CURRENT_LANGUAGE_IDENTIFIER");
        Locale locale = new Locale(languageID, "");
        try {
            response = validationBusiness.getHistory(request, locale);
            if (!response.isHasError()) {
                slf4jLogger.info("end method getHistory");
            } else {
                slf4jLogger.info("Erreur| code: {} -  message: {}", response.getStatus().getCode(),
                        response.getStatus().getMessage());
            }
        } catch (Exception e) {
            exceptionUtils.EXCEPTION(response, locale, e);
        }
        slf4jLogger.info("end method /validation/getHistory");
        return response;
    }
}
