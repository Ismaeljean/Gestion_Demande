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
import tech.synelia.gestion_demande.dao.repository.customize._JournalAuditRepository;

/**
 * Repository : JournalAudit.
 */
@Repository
public interface JournalAuditRepository extends JpaRepository<JournalAudit, Integer>, _JournalAuditRepository {
	/**
	 * Finds JournalAudit by using id as a search criteria.
	 * 
	 * @param id
	 * @return An Object JournalAudit whose id is equals to the given id. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.id = :id and e.isDeleted = :isDeleted")
	JournalAudit findOne(@Param("id")Integer id, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds JournalAudit by using entite as a search criteria.
	 * 
	 * @param entite
	 * @return An Object JournalAudit whose entite is equals to the given entite. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.entite = :entite and e.isDeleted = :isDeleted")
	List<JournalAudit> findByEntite(@Param("entite")String entite, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds JournalAudit by using entiteId as a search criteria.
	 * 
	 * @param entiteId
	 * @return An Object JournalAudit whose entiteId is equals to the given entiteId. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.entiteId = :entiteId and e.isDeleted = :isDeleted")
	List<JournalAudit> findByEntiteId(@Param("entiteId")Integer entiteId, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds JournalAudit by using action as a search criteria.
	 * 
	 * @param action
	 * @return An Object JournalAudit whose action is equals to the given action. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.action = :action and e.isDeleted = :isDeleted")
	List<JournalAudit> findByAction(@Param("action")String action, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds JournalAudit by using dateAction as a search criteria.
	 * 
	 * @param dateAction
	 * @return An Object JournalAudit whose dateAction is equals to the given dateAction. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.dateAction = :dateAction and e.isDeleted = :isDeleted")
	List<JournalAudit> findByDateAction(@Param("dateAction")Date dateAction, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds JournalAudit by using ancienneValeur as a search criteria.
	 * 
	 * @param ancienneValeur
	 * @return An Object JournalAudit whose ancienneValeur is equals to the given ancienneValeur. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.ancienneValeur = :ancienneValeur and e.isDeleted = :isDeleted")
	List<JournalAudit> findByAncienneValeur(@Param("ancienneValeur")String ancienneValeur, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds JournalAudit by using nouvelleValeur as a search criteria.
	 * 
	 * @param nouvelleValeur
	 * @return An Object JournalAudit whose nouvelleValeur is equals to the given nouvelleValeur. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.nouvelleValeur = :nouvelleValeur and e.isDeleted = :isDeleted")
	List<JournalAudit> findByNouvelleValeur(@Param("nouvelleValeur")String nouvelleValeur, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds JournalAudit by using commentaire as a search criteria.
	 * 
	 * @param commentaire
	 * @return An Object JournalAudit whose commentaire is equals to the given commentaire. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.commentaire = :commentaire and e.isDeleted = :isDeleted")
	List<JournalAudit> findByCommentaire(@Param("commentaire")String commentaire, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds JournalAudit by using adresseIp as a search criteria.
	 * 
	 * @param adresseIp
	 * @return An Object JournalAudit whose adresseIp is equals to the given adresseIp. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.adresseIp = :adresseIp and e.isDeleted = :isDeleted")
	List<JournalAudit> findByAdresseIp(@Param("adresseIp")String adresseIp, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds JournalAudit by using userAgent as a search criteria.
	 * 
	 * @param userAgent
	 * @return An Object JournalAudit whose userAgent is equals to the given userAgent. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.userAgent = :userAgent and e.isDeleted = :isDeleted")
	List<JournalAudit> findByUserAgent(@Param("userAgent")String userAgent, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds JournalAudit by using createdBy as a search criteria.
	 * 
	 * @param createdBy
	 * @return An Object JournalAudit whose createdBy is equals to the given createdBy. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.createdBy = :createdBy and e.isDeleted = :isDeleted")
	List<JournalAudit> findByCreatedBy(@Param("createdBy")Integer createdBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds JournalAudit by using updatedBy as a search criteria.
	 * 
	 * @param updatedBy
	 * @return An Object JournalAudit whose updatedBy is equals to the given updatedBy. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.updatedBy = :updatedBy and e.isDeleted = :isDeleted")
	List<JournalAudit> findByUpdatedBy(@Param("updatedBy")Integer updatedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds JournalAudit by using deletedBy as a search criteria.
	 * 
	 * @param deletedBy
	 * @return An Object JournalAudit whose deletedBy is equals to the given deletedBy. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.deletedBy = :deletedBy and e.isDeleted = :isDeleted")
	List<JournalAudit> findByDeletedBy(@Param("deletedBy")Integer deletedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds JournalAudit by using updatedAt as a search criteria.
	 * 
	 * @param updatedAt
	 * @return An Object JournalAudit whose updatedAt is equals to the given updatedAt. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.updatedAt = :updatedAt and e.isDeleted = :isDeleted")
	List<JournalAudit> findByUpdatedAt(@Param("updatedAt")Date updatedAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds JournalAudit by using createdAt as a search criteria.
	 * 
	 * @param createdAt
	 * @return An Object JournalAudit whose createdAt is equals to the given createdAt. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.createdAt = :createdAt and e.isDeleted = :isDeleted")
	List<JournalAudit> findByCreatedAt(@Param("createdAt")Date createdAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds JournalAudit by using isDeleted as a search criteria.
	 * 
	 * @param isDeleted
	 * @return An Object JournalAudit whose isDeleted is equals to the given isDeleted. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.isDeleted = :isDeleted")
	List<JournalAudit> findByIsDeleted(@Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds JournalAudit by using userId as a search criteria.
	 * 
	 * @param userId
	 * @return An Object JournalAudit whose userId is equals to the given userId. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.user.id = :userId and e.isDeleted = :isDeleted")
	List<JournalAudit> findByUserId(@Param("userId")Integer userId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds JournalAudit by using demandeId as a search criteria.
	 * 
	 * @param demandeId
	 * @return An Object JournalAudit whose demandeId is equals to the given demandeId. If
	 *         no JournalAudit is found, this method returns null.
	 */
	@Query("select e from JournalAudit e where e.demande.id = :demandeId and e.isDeleted = :isDeleted")
	List<JournalAudit> findByDemandeId(@Param("demandeId")Integer demandeId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds List of JournalAudit by using journalAuditDto as a search criteria.
	 * 
	 * @param request, em
	 * @return A List of JournalAudit
	 * @throws DataAccessException,ParseException
	 */
	default List<JournalAudit> getByCriteria(Request<JournalAuditDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception {
		String req = "select e from JournalAudit e where e IS NOT NULL";
		HashMap<String, java.lang.Object> param = new HashMap<String, java.lang.Object>();
		req += getWhereExpression(request, param, locale);
		req += " order by e.id desc";
		TypedQuery<JournalAudit> query = em.createQuery(req, JournalAudit.class);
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
	 * Finds count of JournalAudit by using journalAuditDto as a search criteria.
	 * 
	 * @param request, em
	 * @return Number of JournalAudit
	 * 
	 */
	default Long count(Request<JournalAuditDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception  {
		String req = "select count(e.id) from JournalAudit e where e IS NOT NULL";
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
	default String getWhereExpression(Request<JournalAuditDto> request, HashMap<String, java.lang.Object> param, Locale locale) throws Exception {
		// main query
		JournalAuditDto dto = request.getData() != null ? request.getData() : new JournalAuditDto();
		dto.setIsDeleted(false);
		String mainReq = generateCriteria(dto, param, 0, locale);
		// others query
		String othersReq = "";
		if (request.getDatas() != null && !request.getDatas().isEmpty()) {
			Integer index = 1;
			for (JournalAuditDto elt : request.getDatas()) {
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
	default String generateCriteria(JournalAuditDto dto, HashMap<String, java.lang.Object> param, Integer index,  Locale locale) throws Exception{
		List<String> listOfQuery = new ArrayList<String>();
		if (dto != null) {
			if (dto.getId()!= null && dto.getId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("id", dto.getId(), "e.id", "Integer", dto.getIdParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getEntite())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("entite", dto.getEntite(), "e.entite", "String", dto.getEntiteParam(), param, index, locale));
			}
			if (dto.getEntiteId()!= null && dto.getEntiteId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("entiteId", dto.getEntiteId(), "e.entiteId", "Integer", dto.getEntiteIdParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getAction())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("action", dto.getAction(), "e.action", "String", dto.getActionParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getDateAction())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("dateAction", dto.getDateAction(), "e.dateAction", "Date", dto.getDateActionParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getAncienneValeur())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("ancienneValeur", dto.getAncienneValeur(), "e.ancienneValeur", "String", dto.getAncienneValeurParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getNouvelleValeur())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("nouvelleValeur", dto.getNouvelleValeur(), "e.nouvelleValeur", "String", dto.getNouvelleValeurParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getCommentaire())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("commentaire", dto.getCommentaire(), "e.commentaire", "String", dto.getCommentaireParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getAdresseIp())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("adresseIp", dto.getAdresseIp(), "e.adresseIp", "String", dto.getAdresseIpParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getUserAgent())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("userAgent", dto.getUserAgent(), "e.userAgent", "String", dto.getUserAgentParam(), param, index, locale));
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
