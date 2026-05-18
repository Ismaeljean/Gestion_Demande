package tech.synelia.gestion_demande.dao.repository;

import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Locale;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import tech.synelia.gestion_demande.utils.*;
import tech.synelia.gestion_demande.utils.dto.*;
import tech.synelia.gestion_demande.utils.contract.*;
import tech.synelia.gestion_demande.utils.contract.Request;
import tech.synelia.gestion_demande.utils.contract.Response;
import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.customize._EtapeValidationRepository;

/**
 * Repository : EtapeValidation.
 */
@Repository
public interface EtapeValidationRepository extends JpaRepository<EtapeValidation, Integer>, _EtapeValidationRepository {
	/**
	 * Finds EtapeValidation by using id as a search criteria.
	 * 
	 * @param id
	 * @return An Object EtapeValidation whose id is equals to the given id. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.id = :id and e.isDeleted = :isDeleted")
	EtapeValidation findOne(@Param("id")Integer id, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds EtapeValidation by using niveau as a search criteria.
	 * 
	 * @param niveau
	 * @return An Object EtapeValidation whose niveau is equals to the given niveau. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.niveau = :niveau and e.isDeleted = :isDeleted")
	List<EtapeValidation> findByNiveau(@Param("niveau")Integer niveau, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeValidation by using statut as a search criteria.
	 * 
	 * @param statut
	 * @return An Object EtapeValidation whose statut is equals to the given statut. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.statut = :statut and e.isDeleted = :isDeleted")
	List<EtapeValidation> findByStatut(@Param("statut")String statut, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeValidation by using dateDebut as a search criteria.
	 * 
	 * @param dateDebut
	 * @return An Object EtapeValidation whose dateDebut is equals to the given dateDebut. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.dateDebut = :dateDebut and e.isDeleted = :isDeleted")
	List<EtapeValidation> findByDateDebut(@Param("dateDebut")Date dateDebut, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeValidation by using dateFin as a search criteria.
	 * 
	 * @param dateFin
	 * @return An Object EtapeValidation whose dateFin is equals to the given dateFin. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.dateFin = :dateFin and e.isDeleted = :isDeleted")
	List<EtapeValidation> findByDateFin(@Param("dateFin")Date dateFin, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeValidation by using commentaire as a search criteria.
	 * 
	 * @param commentaire
	 * @return An Object EtapeValidation whose commentaire is equals to the given commentaire. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.commentaire = :commentaire and e.isDeleted = :isDeleted")
	List<EtapeValidation> findByCommentaire(@Param("commentaire")String commentaire, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeValidation by using createdBy as a search criteria.
	 * 
	 * @param createdBy
	 * @return An Object EtapeValidation whose createdBy is equals to the given createdBy. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.createdBy = :createdBy and e.isDeleted = :isDeleted")
	List<EtapeValidation> findByCreatedBy(@Param("createdBy")Integer createdBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeValidation by using updatedBy as a search criteria.
	 * 
	 * @param updatedBy
	 * @return An Object EtapeValidation whose updatedBy is equals to the given updatedBy. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.updatedBy = :updatedBy and e.isDeleted = :isDeleted")
	List<EtapeValidation> findByUpdatedBy(@Param("updatedBy")Integer updatedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeValidation by using deletedBy as a search criteria.
	 * 
	 * @param deletedBy
	 * @return An Object EtapeValidation whose deletedBy is equals to the given deletedBy. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.deletedBy = :deletedBy and e.isDeleted = :isDeleted")
	List<EtapeValidation> findByDeletedBy(@Param("deletedBy")Integer deletedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeValidation by using updatedAt as a search criteria.
	 * 
	 * @param updatedAt
	 * @return An Object EtapeValidation whose updatedAt is equals to the given updatedAt. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.updatedAt = :updatedAt and e.isDeleted = :isDeleted")
	List<EtapeValidation> findByUpdatedAt(@Param("updatedAt")Date updatedAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeValidation by using createdAt as a search criteria.
	 * 
	 * @param createdAt
	 * @return An Object EtapeValidation whose createdAt is equals to the given createdAt. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.createdAt = :createdAt and e.isDeleted = :isDeleted")
	List<EtapeValidation> findByCreatedAt(@Param("createdAt")Date createdAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeValidation by using isDeleted as a search criteria.
	 * 
	 * @param isDeleted
	 * @return An Object EtapeValidation whose isDeleted is equals to the given isDeleted. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.isDeleted = :isDeleted")
	List<EtapeValidation> findByIsDeleted(@Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds EtapeValidation by using demandeId as a search criteria.
	 * 
	 * @param demandeId
	 * @return An Object EtapeValidation whose demandeId is equals to the given demandeId. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.demande.id = :demandeId and e.isDeleted = :isDeleted")
	List<EtapeValidation> findByDemandeId(@Param("demandeId")Integer demandeId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds EtapeValidation by using userId as a search criteria.
	 * 
	 * @param userId
	 * @return An Object EtapeValidation whose userId is equals to the given userId. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.user.id = :userId and e.isDeleted = :isDeleted")
	List<EtapeValidation> findByUserId(@Param("userId")Integer userId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds EtapeValidation by using etapeWorkflowId as a search criteria.
	 * 
	 * @param etapeWorkflowId
	 * @return An Object EtapeValidation whose etapeWorkflowId is equals to the given etapeWorkflowId. If
	 *         no EtapeValidation is found, this method returns null.
	 */
	@Query("select e from EtapeValidation e where e.etapeWorkflow.id = :etapeWorkflowId and e.isDeleted = :isDeleted")
	List<EtapeValidation> findByEtapeWorkflowId(@Param("etapeWorkflowId")Integer etapeWorkflowId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds EtapeValidation by workflow roleValidateur and statut.
	 * Used for role-based filtering in validation list.
	 * 
	 * @param roleValidateur
	 * @param statut
	 * @param isDeleted
	 * @return List of matching EtapeValidation
	 */
	@Query("select e from EtapeValidation e where e.etapeWorkflow.roleValidateur = :roleValidateur and e.statut = :statut and e.isDeleted = :isDeleted")
	List<EtapeValidation> findByEtapeWorkflowRoleValidateurAndStatut(@Param("roleValidateur")String roleValidateur, @Param("statut")String statut, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds List of EtapeValidation by using etapeValidationDto as a search criteria.
	 * 
	 * @param request, em
	 * @return A List of EtapeValidation
	 * @throws DataAccessException,ParseException
	 */
	default List<EtapeValidation> getByCriteria(Request<EtapeValidationDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception {
		String req = "select e from EtapeValidation e where e IS NOT NULL";
		HashMap<String, java.lang.Object> param = new HashMap<String, java.lang.Object>();
		req += getWhereExpression(request, param, locale);
		req += " order by e.id desc";
		TypedQuery<EtapeValidation> query = em.createQuery(req, EtapeValidation.class);
		for (Map.Entry<String, java.lang.Object> entry : param.entrySet()) {
			query.setParameter(entry.getKey(), entry.getValue());
		}
		if (request.getIndex() != null && request.getSize() != null) {
			query.setFirstResult(request.getIndex() * request.getSize());
			query.setMaxResults(request.getSize());
		}
		return query.getResultList();
	}

	/**
	 * Finds count of EtapeValidation by using etapeValidationDto as a search criteria.
	 * 
	 * @param request, em
	 * @return Number of EtapeValidation
	 * 
	 */
	default Long count(Request<EtapeValidationDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception  {
		String req = "select count(e.id) from EtapeValidation e where e IS NOT NULL";
		HashMap<String, java.lang.Object> param = new HashMap<String, java.lang.Object>();
		req += getWhereExpression(request, param, locale);
		req += " order by  e.id desc";
		jakarta.persistence.Query query = em.createQuery(req);
		for (Map.Entry<String, java.lang.Object> entry : param.entrySet()) {
			query.setParameter(entry.getKey(), entry.getValue());
		}
		Long count = (Long) query.getResultList().get(0);
		return count;
	}

	/**
	 * get where expression
	 * @param request
	 * @param param
	 * @param locale
	 * @return
	 * @throws Exception
	 */
	default String getWhereExpression(Request<EtapeValidationDto> request, HashMap<String, java.lang.Object> param, Locale locale) throws Exception {
		// main query
		EtapeValidationDto dto = request.getData() != null ? request.getData() : new EtapeValidationDto();
		dto.setIsDeleted(false);
		String mainReq = generateCriteria(dto, param, 0, locale);
		// others query
		String othersReq = "";
		if (request.getDatas() != null && !request.getDatas().isEmpty()) {
			Integer index = 1;
			for (EtapeValidationDto elt : request.getDatas()) {
				elt.setIsDeleted(false);
				String eltReq = generateCriteria(elt, param, index, locale);
				if (request.getIsAnd() != null && request.getIsAnd()) {
					othersReq += "and (" + eltReq + ") ";
				} else {
					othersReq += "or (" + eltReq + ") ";
				}
				index++;
			}
		}
		String req = "";
		if (!mainReq.isEmpty()) {
			req += " and (" + mainReq + ") ";
		}
		req += othersReq;
		return req;
	}

	/**
	 * generate sql query for dto
	 * @param dto
	 * @param param
	 * @param index
	 * @param locale
	 * @return
	 * @throws Exception
	 */
	default String generateCriteria(EtapeValidationDto dto, HashMap<String, java.lang.Object> param, Integer index,  Locale locale) throws Exception{
		List<String> listOfQuery = new ArrayList<String>();
		if (dto != null) {
			if (dto.getId()!= null && dto.getId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("id", dto.getId(), "e.id", "Integer", dto.getIdParam(), param, index, locale));
			}
			if (dto.getNiveau()!= null && dto.getNiveau() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("niveau", dto.getNiveau(), "e.niveau", "Integer", dto.getNiveauParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getStatut())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("statut", dto.getStatut(), "e.statut", "String", dto.getStatutParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getDateDebut())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("dateDebut", dto.getDateDebut(), "e.dateDebut", "Date", dto.getDateDebutParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getDateFin())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("dateFin", dto.getDateFin(), "e.dateFin", "Date", dto.getDateFinParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getCommentaire())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("commentaire", dto.getCommentaire(), "e.commentaire", "String", dto.getCommentaireParam(), param, index, locale));
			}
			if (dto.getCreatedBy()!= null && dto.getCreatedBy() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("createdBy", dto.getCreatedBy(), "e.createdBy", "Integer", dto.getCreatedByParam(), param, index, locale));
			}
			if (dto.getUpdatedBy()!= null && dto.getUpdatedBy() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("updatedBy", dto.getUpdatedBy(), "e.updatedBy", "Integer", dto.getUpdatedByParam(), param, index, locale));
			}
			if (dto.getDeletedBy()!= null && dto.getDeletedBy() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("deletedBy", dto.getDeletedBy(), "e.deletedBy", "Integer", dto.getDeletedByParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getUpdatedAt())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("updatedAt", dto.getUpdatedAt(), "e.updatedAt", "Date", dto.getUpdatedAtParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getCreatedAt())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("createdAt", dto.getCreatedAt(), "e.createdAt", "Date", dto.getCreatedAtParam(), param, index, locale));
			}
			if (dto.getIsDeleted()!= null) {
				listOfQuery.add(CriteriaUtils.generateCriteria("isDeleted", dto.getIsDeleted(), "e.isDeleted", "Boolean", dto.getIsDeletedParam(), param, index, locale));
			}
			if (dto.getDemandeId()!= null && dto.getDemandeId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("demandeId", dto.getDemandeId(), "e.demande.id", "Integer", dto.getDemandeIdParam(), param, index, locale));
			}
			if (dto.getUserId()!= null && dto.getUserId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("userId", dto.getUserId(), "e.user.id", "Integer", dto.getUserIdParam(), param, index, locale));
			}
			if (dto.getEtapeWorkflowId()!= null && dto.getEtapeWorkflowId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("etapeWorkflowId", dto.getEtapeWorkflowId(), "e.etapeWorkflow.id", "Integer", dto.getEtapeWorkflowIdParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getUserNom())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("userNom", dto.getUserNom(), "e.user.nom", "String", dto.getUserNomParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getUserPrenom())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("userPrenom", dto.getUserPrenom(), "e.user.prenom", "String", dto.getUserPrenomParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getEtapeWorkflowNom())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("etapeWorkflowNom", dto.getEtapeWorkflowNom(), "e.etapeWorkflow.nom", "String", dto.getEtapeWorkflowNomParam(), param, index, locale));
			}
			List<String> listOfCustomQuery = _generateCriteria(dto, param, index, locale);
			if (Utilities.isNotEmpty(listOfCustomQuery)) {
				listOfQuery.addAll(listOfCustomQuery);
			}
		}
		return CriteriaUtils.getCriteriaByListOfQuery(listOfQuery);
	}
}
