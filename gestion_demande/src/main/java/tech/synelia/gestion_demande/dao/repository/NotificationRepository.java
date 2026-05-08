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
import tech.synelia.gestion_demande.dao.repository.customize._NotificationRepository;

/**
 * Repository : Notification.
 */
@Repository
public interface NotificationRepository extends JpaRepository<Notification, Integer>, _NotificationRepository {
	/**
	 * Finds Notification by using id as a search criteria.
	 * 
	 * @param id
	 * @return An Object Notification whose id is equals to the given id. If
	 *         no Notification is found, this method returns null.
	 */
	@Query("select e from Notification e where e.id = :id and e.isDeleted = :isDeleted")
	Notification findOne(@Param("id")Integer id, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds Notification by using canal as a search criteria.
	 * 
	 * @param canal
	 * @return An Object Notification whose canal is equals to the given canal. If
	 *         no Notification is found, this method returns null.
	 */
	@Query("select e from Notification e where e.canal = :canal and e.isDeleted = :isDeleted")
	List<Notification> findByCanal(@Param("canal")String canal, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Notification by using type as a search criteria.
	 * 
	 * @param type
	 * @return An Object Notification whose type is equals to the given type. If
	 *         no Notification is found, this method returns null.
	 */
	@Query("select e from Notification e where e.type = :type and e.isDeleted = :isDeleted")
	List<Notification> findByType(@Param("type")String type, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Notification by using message as a search criteria.
	 * 
	 * @param message
	 * @return An Object Notification whose message is equals to the given message. If
	 *         no Notification is found, this method returns null.
	 */
	@Query("select e from Notification e where e.message = :message and e.isDeleted = :isDeleted")
	List<Notification> findByMessage(@Param("message")String message, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Notification by using statutEnvoi as a search criteria.
	 * 
	 * @param statutEnvoi
	 * @return An Object Notification whose statutEnvoi is equals to the given statutEnvoi. If
	 *         no Notification is found, this method returns null.
	 */
	@Query("select e from Notification e where e.statutEnvoi = :statutEnvoi and e.isDeleted = :isDeleted")
	List<Notification> findByStatutEnvoi(@Param("statutEnvoi")String statutEnvoi, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Notification by using dateEnvoi as a search criteria.
	 * 
	 * @param dateEnvoi
	 * @return An Object Notification whose dateEnvoi is equals to the given dateEnvoi. If
	 *         no Notification is found, this method returns null.
	 */
	@Query("select e from Notification e where e.dateEnvoi = :dateEnvoi and e.isDeleted = :isDeleted")
	List<Notification> findByDateEnvoi(@Param("dateEnvoi")Date dateEnvoi, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Notification by using createdBy as a search criteria.
	 * 
	 * @param createdBy
	 * @return An Object Notification whose createdBy is equals to the given createdBy. If
	 *         no Notification is found, this method returns null.
	 */
	@Query("select e from Notification e where e.createdBy = :createdBy and e.isDeleted = :isDeleted")
	List<Notification> findByCreatedBy(@Param("createdBy")Integer createdBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Notification by using updatedBy as a search criteria.
	 * 
	 * @param updatedBy
	 * @return An Object Notification whose updatedBy is equals to the given updatedBy. If
	 *         no Notification is found, this method returns null.
	 */
	@Query("select e from Notification e where e.updatedBy = :updatedBy and e.isDeleted = :isDeleted")
	List<Notification> findByUpdatedBy(@Param("updatedBy")Integer updatedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Notification by using deletedBy as a search criteria.
	 * 
	 * @param deletedBy
	 * @return An Object Notification whose deletedBy is equals to the given deletedBy. If
	 *         no Notification is found, this method returns null.
	 */
	@Query("select e from Notification e where e.deletedBy = :deletedBy and e.isDeleted = :isDeleted")
	List<Notification> findByDeletedBy(@Param("deletedBy")Integer deletedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Notification by using updatedAt as a search criteria.
	 * 
	 * @param updatedAt
	 * @return An Object Notification whose updatedAt is equals to the given updatedAt. If
	 *         no Notification is found, this method returns null.
	 */
	@Query("select e from Notification e where e.updatedAt = :updatedAt and e.isDeleted = :isDeleted")
	List<Notification> findByUpdatedAt(@Param("updatedAt")Date updatedAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Notification by using createdAt as a search criteria.
	 * 
	 * @param createdAt
	 * @return An Object Notification whose createdAt is equals to the given createdAt. If
	 *         no Notification is found, this method returns null.
	 */
	@Query("select e from Notification e where e.createdAt = :createdAt and e.isDeleted = :isDeleted")
	List<Notification> findByCreatedAt(@Param("createdAt")Date createdAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Notification by using isDeleted as a search criteria.
	 * 
	 * @param isDeleted
	 * @return An Object Notification whose isDeleted is equals to the given isDeleted. If
	 *         no Notification is found, this method returns null.
	 */
	@Query("select e from Notification e where e.isDeleted = :isDeleted")
	List<Notification> findByIsDeleted(@Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds Notification by using userId as a search criteria.
	 * 
	 * @param userId
	 * @return An Object Notification whose userId is equals to the given userId. If
	 *         no Notification is found, this method returns null.
	 */
	@Query("select e from Notification e where e.user.id = :userId and e.isDeleted = :isDeleted")
	List<Notification> findByUserId(@Param("userId")Integer userId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds Notification by using demandeId as a search criteria.
	 * 
	 * @param demandeId
	 * @return An Object Notification whose demandeId is equals to the given demandeId. If
	 *         no Notification is found, this method returns null.
	 */
	@Query("select e from Notification e where e.demande.id = :demandeId and e.isDeleted = :isDeleted")
	List<Notification> findByDemandeId(@Param("demandeId")Integer demandeId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds List of Notification by using notificationDto as a search criteria.
	 * 
	 * @param request, em
	 * @return A List of Notification
	 * @throws DataAccessException,ParseException
	 */
	default List<Notification> getByCriteria(Request<NotificationDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception {
		String req = "select e from Notification e where e IS NOT NULL";
		HashMap<String, java.lang.Object> param = new HashMap<String, java.lang.Object>();
		req += getWhereExpression(request, param, locale);
		req += " order by e.id desc";
		TypedQuery<Notification> query = em.createQuery(req, Notification.class);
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
	 * Finds count of Notification by using notificationDto as a search criteria.
	 * 
	 * @param request, em
	 * @return Number of Notification
	 * 
	 */
	default Long count(Request<NotificationDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception  {
		String req = "select count(e.id) from Notification e where e IS NOT NULL";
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
	default String getWhereExpression(Request<NotificationDto> request, HashMap<String, java.lang.Object> param, Locale locale) throws Exception {
		// main query
		NotificationDto dto = request.getData() != null ? request.getData() : new NotificationDto();
		dto.setIsDeleted(false);
		String mainReq = generateCriteria(dto, param, 0, locale);
		// others query
		String othersReq = "";
		if (request.getDatas() != null && !request.getDatas().isEmpty()) {
			Integer index = 1;
			for (NotificationDto elt : request.getDatas()) {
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
	default String generateCriteria(NotificationDto dto, HashMap<String, java.lang.Object> param, Integer index,  Locale locale) throws Exception{
		List<String> listOfQuery = new ArrayList<String>();
		if (dto != null) {
			if (dto.getId()!= null && dto.getId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("id", dto.getId(), "e.id", "Integer", dto.getIdParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getCanal())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("canal", dto.getCanal(), "e.canal", "String", dto.getCanalParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getType())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("type", dto.getType(), "e.type", "String", dto.getTypeParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getMessage())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("message", dto.getMessage(), "e.message", "String", dto.getMessageParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getStatutEnvoi())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("statutEnvoi", dto.getStatutEnvoi(), "e.statutEnvoi", "String", dto.getStatutEnvoiParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getDateEnvoi())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("dateEnvoi", dto.getDateEnvoi(), "e.dateEnvoi", "Date", dto.getDateEnvoiParam(), param, index, locale));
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
