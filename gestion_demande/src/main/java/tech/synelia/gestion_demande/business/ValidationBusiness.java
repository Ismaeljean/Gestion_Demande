
package tech.synelia.gestion_demande.business;

import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.*;
import tech.synelia.gestion_demande.utils.*;
import tech.synelia.gestion_demande.utils.dto.*;
import tech.synelia.gestion_demande.utils.dto.transformer.*;
import tech.synelia.gestion_demande.utils.contract.*;
import tech.synelia.gestion_demande.utils.exception.*;

@Log
@Component
public class ValidationBusiness {

    @Autowired
    private EtapeValidationRepository etapeValidationRepository;
    @Autowired
    private DemandeRepository demandeRepository;
    @Autowired
    private NotificationRepository notificationRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private EtapeWorkflowRepository etapeWorkflowRepository;
    @Autowired
    private HistoriqueActionRepository historiqueActionRepository;
    @Autowired
    private JournalAuditRepository journalAuditRepository;
    @Autowired
    private FunctionalError functionalError;
    @Autowired
    private TechnicalError technicalError;
    @Autowired
    private ExceptionUtils exceptionUtils;

    public Response<EtapeValidationDto> getPending(Request<ValidationDto> request, Locale locale) throws ParseException {
        log.info("----begin getPending validations-----");
        Response<EtapeValidationDto> response = new Response<>();

        ValidationDto data = request.getData();
        if (data == null || data.getUserId() == null) {
            throw new InvalidEntityException(functionalError.FIELD_EMPTY("userId", locale));
        }

        List<EtapeValidation> items;
        if ("ADMIN".equals(data.getRole())) {
            items = etapeValidationRepository.findByStatut("EN_ATTENTE", false);
        } else {
            items = etapeValidationRepository.findByEtapeWorkflowRoleValidateurAndStatut(data.getRole(), "EN_ATTENTE", false);
        }

        if (items != null && !items.isEmpty()) {
            // Keep only the lowest niveau per demande (sequential workflow: level 1 must be approved before level 2)
            Map<Integer, EtapeValidation> lowestByDemande = new HashMap<>();
            for (EtapeValidation ev : items) {
                if (ev.getDemande() != null) {
                    Integer demandeId = ev.getDemande().getId();
                    EtapeValidation existing = lowestByDemande.get(demandeId);
                    if (existing == null || ev.getNiveau() < existing.getNiveau()) {
                        lowestByDemande.put(demandeId, ev);
                    }
                }
            }
            List<EtapeValidation> filtered = new ArrayList<>(lowestByDemande.values());
            List<EtapeValidationDto> itemsDto = EtapeValidationTransformer.INSTANCE.toDtos(filtered);
            response.setItems(itemsDto);
        }

        Status status = new Status();
        status.setCode(StatusCode.SUCCESS);
        status.setMessage(StatusMessage.SUCCESS);
        response.setHttpCode(HttpStatus.OK.value());
        response.setStatus(status);
        response.setHasError(false);

        log.info("----end getPending validations-----");
        return response;
    }

    public Response<EtapeValidationDto> approve(Request<ValidationDto> request, Locale locale) throws ParseException {
        log.info("----begin approve validation-----");
        Response<EtapeValidationDto> response = new Response<>();

        ValidationDto data = request.getData();
        if (data == null || data.getEtapeValidationId() == null) {
            throw new InvalidEntityException(functionalError.FIELD_EMPTY("etapeValidationId", locale));
        }

        EtapeValidation etape = etapeValidationRepository.findOne(data.getEtapeValidationId(), false);
        if (etape == null) {
            throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("etapeValidation", locale));
        }
        if (!"EN_ATTENTE".equals(etape.getStatut())) {
            throw new InvalidEntityException(functionalError.DATA_NOT_EXIST("cette étape a déjà été traitée", locale));
        }

        // Vérifier que l'utilisateur a le rôle requis
        if (data.getUserId() != null) {
            User user = userRepository.findOne(data.getUserId(), false);
            if (user == null) {
                throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("user", locale));
            }
            String requiredRole = etape.getEtapeWorkflow() != null ? etape.getEtapeWorkflow().getRoleValidateur() : null;
            if (requiredRole != null && !"ADMIN".equals(user.getRole()) && !requiredRole.equals(user.getRole())) {
                throw new InvalidEntityException(functionalError.ACCESS_DENIED("role " + requiredRole + " requis", locale));
            }
        }

        etape.setStatut("APPROUVE");
        etape.setDateFin(new Date());
        if (data.getCommentaire() != null) {
            etape.setCommentaire(data.getCommentaire());
        }
        etape.setUpdatedBy(data.getUserId());
        etape.setUpdatedAt(Utilities.getCurrentDate());
        etapeValidationRepository.save(etape);

        Demande demande = etape.getDemande();
        if (demande != null) {
            demande.setStatut("EN_VALIDATION");
            List<EtapeValidation> allEtapes = etapeValidationRepository.findByDemandeId(demande.getId(), false);
            Optional<EtapeValidation> nextEtape = allEtapes.stream()
                    .filter(e -> "EN_ATTENTE".equals(e.getStatut()))
                    .filter(e -> e.getNiveau() > etape.getNiveau())
                    .min(Comparator.comparingInt(EtapeValidation::getNiveau));

            if (nextEtape.isPresent()) {
                EtapeValidation next = nextEtape.get();
                String nextRole = next.getEtapeWorkflow() != null ? next.getEtapeWorkflow().getRoleValidateur() : null;
                if (nextRole != null) {
                    List<User> validators = userRepository.findByRole(nextRole, false);
                    if (validators != null) {
                        for (User v : validators) {
                            createNotification(v, demande, "NOUVELLE_ETAPE",
                                    "Une nouvelle étape de validation est disponible pour la demande " + demande.getNumeroReference());
                        }
                    }
                } else if (next.getUser() != null) {
                    createNotification(next.getUser(), demande, "NOUVELLE_ETAPE",
                            "Une nouvelle étape de validation est disponible pour la demande " + demande.getNumeroReference());
                }
            } else {
                demande.setStatut("VALIDE");
                demande.setDateApprouve(new Date());
            }
            demande.setUpdatedBy(data.getUserId());
            demande.setUpdatedAt(Utilities.getCurrentDate());
            demandeRepository.save(demande);

            createHistorique(demande, data.getUserId(), "APPROUVE",
                    "Étape '" + etape.getEtapeWorkflow().getNom() + "' approuvée" +
                            (data.getCommentaire() != null ? " : " + data.getCommentaire() : ""));
            createJournalAudit(demande, data.getUserId(), "APPROVE_STEP",
                    "Étape de validation approuvée, statut: " + demande.getStatut());
        }

        EtapeValidationDto dto = EtapeValidationTransformer.INSTANCE.toDto(etape);
        Status status = new Status();
        status.setCode(StatusCode.SUCCESS);
        status.setMessage(StatusMessage.SUCCESS);
        response.setHttpCode(HttpStatus.OK.value());
        response.setStatus(status);
        response.setItems(Arrays.asList(dto));
        response.setHasError(false);

        log.info("----end approve validation-----");
        return response;
    }

    public Response<EtapeValidationDto> reject(Request<ValidationDto> request, Locale locale) throws ParseException {
        log.info("----begin reject validation-----");
        Response<EtapeValidationDto> response = new Response<>();

        ValidationDto data = request.getData();
        if (data == null || data.getEtapeValidationId() == null) {
            throw new InvalidEntityException(functionalError.FIELD_EMPTY("etapeValidationId", locale));
        }
        if (data.getCommentaire() == null || data.getCommentaire().trim().isEmpty()) {
            throw new InvalidEntityException(functionalError.FIELD_EMPTY("commentaire (obligatoire pour un rejet)", locale));
        }

        EtapeValidation etape = etapeValidationRepository.findOne(data.getEtapeValidationId(), false);
        if (etape == null) {
            throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("etapeValidation", locale));
        }
        if (!"EN_ATTENTE".equals(etape.getStatut())) {
            throw new InvalidEntityException(functionalError.DATA_NOT_EXIST("cette étape a déjà été traitée", locale));
        }

        // Vérifier que l'utilisateur a le rôle requis
        if (data.getUserId() != null) {
            User user = userRepository.findOne(data.getUserId(), false);
            if (user == null) {
                throw new EntityNotFoundException(functionalError.DATA_NOT_EXIST("user", locale));
            }
            String requiredRole = etape.getEtapeWorkflow() != null ? etape.getEtapeWorkflow().getRoleValidateur() : null;
            if (requiredRole != null && !"ADMIN".equals(user.getRole()) && !requiredRole.equals(user.getRole())) {
                throw new InvalidEntityException(functionalError.ACCESS_DENIED("role " + requiredRole + " requis", locale));
            }
        }

        etape.setStatut("REJETE");
        etape.setDateFin(new Date());
        etape.setCommentaire(data.getCommentaire());
        etape.setUpdatedBy(data.getUserId());
        etape.setUpdatedAt(Utilities.getCurrentDate());
        etapeValidationRepository.save(etape);

        Demande demande = etape.getDemande();
        if (demande != null) {
            demande.setStatut("REJETEE");
            demande.setDateRejet(new Date());
            demande.setUpdatedBy(data.getUserId());
            demande.setUpdatedAt(Utilities.getCurrentDate());
            demandeRepository.save(demande);

            if (demande.getUser() != null) {
                createNotification(demande.getUser(), demande, "DEMANDE_REJETEE",
                        "Votre demande " + demande.getNumeroReference() + " a été rejetée : " + data.getCommentaire());
            }

            createHistorique(demande, data.getUserId(), "REJETE",
                    "Demande rejetée à l'étape '" + etape.getEtapeWorkflow().getNom() + "' : " + data.getCommentaire());
            createJournalAudit(demande, data.getUserId(), "REJECT",
                    "Demande rejetée, statut: REJETEE");
        }

        EtapeValidationDto dto = EtapeValidationTransformer.INSTANCE.toDto(etape);
        Status status = new Status();
        status.setCode(StatusCode.SUCCESS);
        status.setMessage(StatusMessage.SUCCESS);
        response.setHttpCode(HttpStatus.OK.value());
        response.setStatus(status);
        response.setItems(Arrays.asList(dto));
        response.setHasError(false);

        log.info("----end reject validation-----");
        return response;
    }

    public Response<EtapeValidationDto> getHistory(Request<ValidationDto> request, Locale locale) throws ParseException {
        log.info("----begin getHistory validations-----");
        Response<EtapeValidationDto> response = new Response<>();

        ValidationDto data = request.getData();
        if (data == null || data.getDemandeId() == null) {
            throw new InvalidEntityException(functionalError.FIELD_EMPTY("demandeId", locale));
        }

        List<EtapeValidation> items = etapeValidationRepository.findByDemandeId(data.getDemandeId(), false);
        items.sort(Comparator.comparingInt(EtapeValidation::getNiveau));

        if (items != null && !items.isEmpty()) {
            List<EtapeValidationDto> itemsDto = EtapeValidationTransformer.INSTANCE.toDtos(items);
            response.setItems(itemsDto);
        }

        Status status = new Status();
        status.setCode(StatusCode.SUCCESS);
        status.setMessage(StatusMessage.SUCCESS);
        response.setHttpCode(HttpStatus.OK.value());
        response.setStatus(status);
        response.setHasError(false);

        log.info("----end getHistory validations-----");
        return response;
    }

    private void createNotification(User user, Demande demande, String type, String message) {
        Notification notif = new Notification();
        notif.setCanal("IN_APP");
        notif.setType(type);
        notif.setMessage(message);
        notif.setStatutEnvoi("NON_LU");
        notif.setDateEnvoi(new Date());
        notif.setUser(user);
        notif.setDemande(demande);
        notif.setCreatedBy(user.getId());
        notif.setCreatedAt(Utilities.getCurrentDate());
        notif.setIsDeleted(false);
        notificationRepository.save(notif);
    }

    private void createHistorique(Demande demande, Integer userId, String action, String commentaire) {
        HistoriqueAction ha = new HistoriqueAction();
        ha.setAction(action);
        ha.setDateAction(new Date());
        ha.setCommentaire(commentaire);
        ha.setDemande(demande);
        if (demande.getUser() != null) {
            ha.setUser(demande.getUser());
        }
        ha.setCreatedBy(userId);
        ha.setCreatedAt(Utilities.getCurrentDate());
        ha.setIsDeleted(false);
        historiqueActionRepository.save(ha);
    }

    private void createJournalAudit(Demande demande, Integer userId, String action, String nouvelleValeur) {
        JournalAudit ja = new JournalAudit();
        ja.setEntite("Demande");
        ja.setEntiteId(demande.getId());
        ja.setAction(action);
        ja.setDateAction(new Date());
        ja.setNouvelleValeur(nouvelleValeur);
        ja.setDemande(demande);
        if (demande.getUser() != null) {
            ja.setUser(demande.getUser());
        }
        ja.setCreatedBy(userId);
        ja.setCreatedAt(Utilities.getCurrentDate());
        ja.setIsDeleted(false);
        journalAuditRepository.save(ja);
    }
}
