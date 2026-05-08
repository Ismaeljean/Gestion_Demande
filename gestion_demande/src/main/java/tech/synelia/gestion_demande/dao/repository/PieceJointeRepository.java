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
import tech.synelia.gestion_demande.dao.repository.customize._PieceJointeRepository;

/**
 * Repository : PieceJointe.
 */
@Repository
public interface PieceJointeRepository extends JpaRepository<PieceJointe, Integer>, _PieceJointeRepository {
	/**
	 * Finds PieceJointe by using id as a search criteria.
	 * 
	 * @param id
	 * @return An Object PieceJointe whose id is equals to the given id. If
	 *         no PieceJointe is found, this method returns null.
	 */
	@Query("select e from PieceJointe e where e.id = :id and e.isDeleted = :isDeleted")
	PieceJointe findOne(@Param("id")Integer id, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds PieceJointe by using nomFichier as a search criteria.
	 * 
	 * @param nomFichier
	 * @return An Object PieceJointe whose nomFichier is equals to the given nomFichier. If
	 *         no PieceJointe is found, this method returns null.
	 */
	@Query("select e from PieceJointe e where e.nomFichier = :nomFichier and e.isDeleted = :isDeleted")
	List<PieceJointe> findByNomFichier(@Param("nomFichier")String nomFichier, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds PieceJointe by using cheminFichier as a search criteria.
	 * 
	 * @param cheminFichier
	 * @return An Object PieceJointe whose cheminFichier is equals to the given cheminFichier. If
	 *         no PieceJointe is found, this method returns null.
	 */
	@Query("select e from PieceJointe e where e.cheminFichier = :cheminFichier and e.isDeleted = :isDeleted")
	List<PieceJointe> findByCheminFichier(@Param("cheminFichier")String cheminFichier, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds PieceJointe by using dateUpload as a search criteria.
	 * 
	 * @param dateUpload
	 * @return An Object PieceJointe whose dateUpload is equals to the given dateUpload. If
	 *         no PieceJointe is found, this method returns null.
	 */
	@Query("select e from PieceJointe e where e.dateUpload = :dateUpload and e.isDeleted = :isDeleted")
	List<PieceJointe> findByDateUpload(@Param("dateUpload")Date dateUpload, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds PieceJointe by using createdBy as a search criteria.
	 * 
	 * @param createdBy
	 * @return An Object PieceJointe whose createdBy is equals to the given createdBy. If
	 *         no PieceJointe is found, this method returns null.
	 */
	@Query("select e from PieceJointe e where e.createdBy = :createdBy and e.isDeleted = :isDeleted")
	List<PieceJointe> findByCreatedBy(@Param("createdBy")Integer createdBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds PieceJointe by using updatedBy as a search criteria.
	 * 
	 * @param updatedBy
	 * @return An Object PieceJointe whose updatedBy is equals to the given updatedBy. If
	 *         no PieceJointe is found, this method returns null.
	 */
	@Query("select e from PieceJointe e where e.updatedBy = :updatedBy and e.isDeleted = :isDeleted")
	List<PieceJointe> findByUpdatedBy(@Param("updatedBy")Integer updatedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds PieceJointe by using deletedBy as a search criteria.
	 * 
	 * @param deletedBy
	 * @return An Object PieceJointe whose deletedBy is equals to the given deletedBy. If
	 *         no PieceJointe is found, this method returns null.
	 */
	@Query("select e from PieceJointe e where e.deletedBy = :deletedBy and e.isDeleted = :isDeleted")
	List<PieceJointe> findByDeletedBy(@Param("deletedBy")Integer deletedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds PieceJointe by using updatedAt as a search criteria.
	 * 
	 * @param updatedAt
	 * @return An Object PieceJointe whose updatedAt is equals to the given updatedAt. If
	 *         no PieceJointe is found, this method returns null.
	 */
	@Query("select e from PieceJointe e where e.updatedAt = :updatedAt and e.isDeleted = :isDeleted")
	List<PieceJointe> findByUpdatedAt(@Param("updatedAt")Date updatedAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds PieceJointe by using createdAt as a search criteria.
	 * 
	 * @param createdAt
	 * @return An Object PieceJointe whose createdAt is equals to the given createdAt. If
	 *         no PieceJointe is found, this method returns null.
	 */
	@Query("select e from PieceJointe e where e.createdAt = :createdAt and e.isDeleted = :isDeleted")
	List<PieceJointe> findByCreatedAt(@Param("createdAt")Date createdAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds PieceJointe by using isDeleted as a search criteria.
	 * 
	 * @param isDeleted
	 * @return An Object PieceJointe whose isDeleted is equals to the given isDeleted. If
	 *         no PieceJointe is found, this method returns null.
	 */
	@Query("select e from PieceJointe e where e.isDeleted = :isDeleted")
	List<PieceJointe> findByIsDeleted(@Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds PieceJointe by using demandeId as a search criteria.
	 * 
	 * @param demandeId
	 * @return An Object PieceJointe whose demandeId is equals to the given demandeId. If
	 *         no PieceJointe is found, this method returns null.
	 */
	@Query("select e from PieceJointe e where e.demande.id = :demandeId and e.isDeleted = :isDeleted")
	List<PieceJointe> findByDemandeId(@Param("demandeId")Integer demandeId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds List of PieceJointe by using pieceJointeDto as a search criteria.
	 * 
	 * @param request, em
	 * @return A List of PieceJointe
	 * @throws DataAccessException,ParseException
	 */
	default List<PieceJointe> getByCriteria(Request<PieceJointeDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception {
		String req = "select e from PieceJointe e where e IS NOT NULL";
		HashMap<String, java.lang.Object> param = new HashMap<String, java.lang.Object>();
		req += getWhereExpression(request, param, locale);
		req += " order by e.id desc";
		TypedQuery<PieceJointe> query = em.createQuery(req, PieceJointe.class);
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
	 * Finds count of PieceJointe by using pieceJointeDto as a search criteria.
	 * 
	 * @param request, em
	 * @return Number of PieceJointe
	 * 
	 */
	default Long count(Request<PieceJointeDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception  {
		String req = "select count(e.id) from PieceJointe e where e IS NOT NULL";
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
	default String getWhereExpression(Request<PieceJointeDto> request, HashMap<String, java.lang.Object> param, Locale locale) throws Exception {
		// main query
		PieceJointeDto dto = request.getData() != null ? request.getData() : new PieceJointeDto();
		dto.setIsDeleted(false);
		String mainReq = generateCriteria(dto, param, 0, locale);
		// others query
		String othersReq = "";
		if (request.getDatas() != null && !request.getDatas().isEmpty()) {
			Integer index = 1;
			for (PieceJointeDto elt : request.getDatas()) {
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
	default String generateCriteria(PieceJointeDto dto, HashMap<String, java.lang.Object> param, Integer index,  Locale locale) throws Exception{
		List<String> listOfQuery = new ArrayList<String>();
		if (dto != null) {
			if (dto.getId()!= null && dto.getId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("id", dto.getId(), "e.id", "Integer", dto.getIdParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getNomFichier())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("nomFichier", dto.getNomFichier(), "e.nomFichier", "String", dto.getNomFichierParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getCheminFichier())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("cheminFichier", dto.getCheminFichier(), "e.cheminFichier", "String", dto.getCheminFichierParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getDateUpload())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("dateUpload", dto.getDateUpload(), "e.dateUpload", "Date", dto.getDateUploadParam(), param, index, locale));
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
			List<String> listOfCustomQuery = _generateCriteria(dto, param, index, locale);
			if (Utilities.isNotEmpty(listOfCustomQuery)) {
				listOfQuery.addAll(listOfCustomQuery);
			}
		}
		return CriteriaUtils.getCriteriaByListOfQuery(listOfQuery);
	}
}
