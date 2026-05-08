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
import tech.synelia.gestion_demande.dao.repository.customize._HistoriqueActionRepository;

/**
 * Repository : HistoriqueAction.
 */
@Repository
public interface HistoriqueActionRepository extends JpaRepository<HistoriqueAction, Integer>, _HistoriqueActionRepository {
	/**
	 * Finds HistoriqueAction by using id as a search criteria.
	 * 
	 * @param id
	 * @return An Object HistoriqueAction whose id is equals to the given id. If
	 *         no HistoriqueAction is found, this method returns null.
	 */
	@Query("select e from HistoriqueAction e where e.id = :id and e.isDeleted = :isDeleted")
	HistoriqueAction findOne(@Param("id")Integer id, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds HistoriqueAction by using action as a search criteria.
	 * 
	 * @param action
	 * @return An Object HistoriqueAction whose action is equals to the given action. If
	 *         no HistoriqueAction is found, this method returns null.
	 */
	@Query("select e from HistoriqueAction e where e.action = :action and e.isDeleted = :isDeleted")
	List<HistoriqueAction> findByAction(@Param("action")String action, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds HistoriqueAction by using dateAction as a search criteria.
	 * 
	 * @param dateAction
	 * @return An Object HistoriqueAction whose dateAction is equals to the given dateAction. If
	 *         no HistoriqueAction is found, this method returns null.
	 */
	@Query("select e from HistoriqueAction e where e.dateAction = :dateAction and e.isDeleted = :isDeleted")
	List<HistoriqueAction> findByDateAction(@Param("dateAction")Date dateAction, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds HistoriqueAction by using commentaire as a search criteria.
	 * 
	 * @param commentaire
	 * @return An Object HistoriqueAction whose commentaire is equals to the given commentaire. If
	 *         no HistoriqueAction is found, this method returns null.
	 */
	@Query("select e from HistoriqueAction e where e.commentaire = :commentaire and e.isDeleted = :isDeleted")
	List<HistoriqueAction> findByCommentaire(@Param("commentaire")String commentaire, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds HistoriqueAction by using createdBy as a search criteria.
	 * 
	 * @param createdBy
	 * @return An Object HistoriqueAction whose createdBy is equals to the given createdBy. If
	 *         no HistoriqueAction is found, this method returns null.
	 */
	@Query("select e from HistoriqueAction e where e.createdBy = :createdBy and e.isDeleted = :isDeleted")
	List<HistoriqueAction> findByCreatedBy(@Param("createdBy")Integer createdBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds HistoriqueAction by using updatedBy as a search criteria.
	 * 
	 * @param updatedBy
	 * @return An Object HistoriqueAction whose updatedBy is equals to the given updatedBy. If
	 *         no HistoriqueAction is found, this method returns null.
	 */
	@Query("select e from HistoriqueAction e where e.updatedBy = :updatedBy and e.isDeleted = :isDeleted")
	List<HistoriqueAction> findByUpdatedBy(@Param("updatedBy")Integer updatedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds HistoriqueAction by using deletedBy as a search criteria.
	 * 
	 * @param deletedBy
	 * @return An Object HistoriqueAction whose deletedBy is equals to the given deletedBy. If
	 *         no HistoriqueAction is found, this method returns null.
	 */
	@Query("select e from HistoriqueAction e where e.deletedBy = :deletedBy and e.isDeleted = :isDeleted")
	List<HistoriqueAction> findByDeletedBy(@Param("deletedBy")Integer deletedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds HistoriqueAction by using updatedAt as a search criteria.
	 * 
	 * @param updatedAt
	 * @return An Object HistoriqueAction whose updatedAt is equals to the given updatedAt. If
	 *         no HistoriqueAction is found, this method returns null.
	 */
	@Query("select e from HistoriqueAction e where e.updatedAt = :updatedAt and e.isDeleted = :isDeleted")
	List<HistoriqueAction> findByUpdatedAt(@Param("updatedAt")Date updatedAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds HistoriqueAction by using createdAt as a search criteria.
	 * 
	 * @param createdAt
	 * @return An Object HistoriqueAction whose createdAt is equals to the given createdAt. If
	 *         no HistoriqueAction is found, this method returns null.
	 */
	@Query("select e from HistoriqueAction e where e.createdAt = :createdAt and e.isDeleted = :isDeleted")
	List<HistoriqueAction> findByCreatedAt(@Param("createdAt")Date createdAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds HistoriqueAction by using isDeleted as a search criteria.
	 * 
	 * @param isDeleted
	 * @return An Object HistoriqueAction whose isDeleted is equals to the given isDeleted. If
	 *         no HistoriqueAction is found, this method returns null.
	 */
	@Query("select e from HistoriqueAction e where e.isDeleted = :isDeleted")
	List<HistoriqueAction> findByIsDeleted(@Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds HistoriqueAction by using userId as a search criteria.
	 * 
	 * @param userId
	 * @return An Object HistoriqueAction whose userId is equals to the given userId. If
	 *         no HistoriqueAction is found, this method returns null.
	 */
	@Query("select e from HistoriqueAction e where e.user.id = :userId and e.isDeleted = :isDeleted")
	List<HistoriqueAction> findByUserId(@Param("userId")Integer userId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds HistoriqueAction by using demandeId as a search criteria.
	 * 
	 * @param demandeId
	 * @return An Object HistoriqueAction whose demandeId is equals to the given demandeId. If
	 *         no HistoriqueAction is found, this method returns null.
	 */
	@Query("select e from HistoriqueAction e where e.demande.id = :demandeId and e.isDeleted = :isDeleted")
	List<HistoriqueAction> findByDemandeId(@Param("demandeId")Integer demandeId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds List of HistoriqueAction by using historiqueActionDto as a search criteria.
	 * 
	 * @param request, em
	 * @return A List of HistoriqueAction
	 * @throws DataAccessException,ParseException
	 */
	default List<HistoriqueAction> getByCriteria(Request<HistoriqueActionDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception {
		String req = "select e from HistoriqueAction e where e IS NOT NULL";
		HashMap<String, java.lang.Object> param = new HashMap<String, java.lang.Object>();
		req += getWhereExpression(request, param, locale);
		req += " order by e.id desc";
		TypedQuery<HistoriqueAction> query = em.createQuery(req, HistoriqueAction.class);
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
	 * Finds count of HistoriqueAction by using historiqueActionDto as a search criteria.
	 * 
	 * @param request, em
	 * @return Number of HistoriqueAction
	 * 
	 */
	default Long count(Request<HistoriqueActionDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception  {
		String req = "select count(e.id) from HistoriqueAction e where e IS NOT NULL";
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
	default String getWhereExpression(Request<HistoriqueActionDto> request, HashMap<String, java.lang.Object> param, Locale locale) throws Exception {
		// main query
		HistoriqueActionDto dto = request.getData() != null ? request.getData() : new HistoriqueActionDto();
		dto.setIsDeleted(false);
		String mainReq = generateCriteria(dto, param, 0, locale);
		// others query
		String othersReq = "";
		if (request.getDatas() != null && !request.getDatas().isEmpty()) {
			Integer index = 1;
			for (HistoriqueActionDto elt : request.getDatas()) {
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
	default String generateCriteria(HistoriqueActionDto dto, HashMap<String, java.lang.Object> param, Integer index,  Locale locale) throws Exception{
		List<String> listOfQuery = new ArrayList<String>();
		if (dto != null) {
			if (dto.getId()!= null && dto.getId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("id", dto.getId(), "e.id", "Integer", dto.getIdParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getAction())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("action", dto.getAction(), "e.action", "String", dto.getActionParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getDateAction())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("dateAction", dto.getDateAction(), "e.dateAction", "Date", dto.getDateActionParam(), param, index, locale));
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
			if (dto.getUserId()!= null && dto.getUserId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("userId", dto.getUserId(), "e.user.id", "Integer", dto.getUserIdParam(), param, index, locale));
			}
			if (dto.getDemandeId()!= null && dto.getDemandeId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("demandeId", dto.getDemandeId(), "e.demande.id", "Integer", dto.getDemandeIdParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getUserNom())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("userNom", dto.getUserNom(), "e.user.nom", "String", dto.getUserNomParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getUserPrenom())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("userPrenom", dto.getUserPrenom(), "e.user.prenom", "String", dto.getUserPrenomParam(), param, index, locale));
			}
			List<String> listOfCustomQuery = _generateCriteria(dto, param, index, locale);
			if (Utilities.isNotEmpty(listOfCustomQuery)) {
				listOfQuery.addAll(listOfCustomQuery);
			}
		}
		return CriteriaUtils.getCriteriaByListOfQuery(listOfQuery);
	}
}
