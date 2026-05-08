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
import tech.synelia.gestion_demande.dao.repository.customize._ValeurChampRepository;

/**
 * Repository : ValeurChamp.
 */
@Repository
public interface ValeurChampRepository extends JpaRepository<ValeurChamp, Integer>, _ValeurChampRepository {
	/**
	 * Finds ValeurChamp by using id as a search criteria.
	 * 
	 * @param id
	 * @return An Object ValeurChamp whose id is equals to the given id. If
	 *         no ValeurChamp is found, this method returns null.
	 */
	@Query("select e from ValeurChamp e where e.id = :id and e.isDeleted = :isDeleted")
	ValeurChamp findOne(@Param("id")Integer id, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds ValeurChamp by using valeur as a search criteria.
	 * 
	 * @param valeur
	 * @return An Object ValeurChamp whose valeur is equals to the given valeur. If
	 *         no ValeurChamp is found, this method returns null.
	 */
	@Query("select e from ValeurChamp e where e.valeur = :valeur and e.isDeleted = :isDeleted")
	List<ValeurChamp> findByValeur(@Param("valeur")String valeur, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ValeurChamp by using createdBy as a search criteria.
	 * 
	 * @param createdBy
	 * @return An Object ValeurChamp whose createdBy is equals to the given createdBy. If
	 *         no ValeurChamp is found, this method returns null.
	 */
	@Query("select e from ValeurChamp e where e.createdBy = :createdBy and e.isDeleted = :isDeleted")
	List<ValeurChamp> findByCreatedBy(@Param("createdBy")Integer createdBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ValeurChamp by using updatedBy as a search criteria.
	 * 
	 * @param updatedBy
	 * @return An Object ValeurChamp whose updatedBy is equals to the given updatedBy. If
	 *         no ValeurChamp is found, this method returns null.
	 */
	@Query("select e from ValeurChamp e where e.updatedBy = :updatedBy and e.isDeleted = :isDeleted")
	List<ValeurChamp> findByUpdatedBy(@Param("updatedBy")Integer updatedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ValeurChamp by using deletedBy as a search criteria.
	 * 
	 * @param deletedBy
	 * @return An Object ValeurChamp whose deletedBy is equals to the given deletedBy. If
	 *         no ValeurChamp is found, this method returns null.
	 */
	@Query("select e from ValeurChamp e where e.deletedBy = :deletedBy and e.isDeleted = :isDeleted")
	List<ValeurChamp> findByDeletedBy(@Param("deletedBy")Integer deletedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ValeurChamp by using updatedAt as a search criteria.
	 * 
	 * @param updatedAt
	 * @return An Object ValeurChamp whose updatedAt is equals to the given updatedAt. If
	 *         no ValeurChamp is found, this method returns null.
	 */
	@Query("select e from ValeurChamp e where e.updatedAt = :updatedAt and e.isDeleted = :isDeleted")
	List<ValeurChamp> findByUpdatedAt(@Param("updatedAt")Date updatedAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ValeurChamp by using createdAt as a search criteria.
	 * 
	 * @param createdAt
	 * @return An Object ValeurChamp whose createdAt is equals to the given createdAt. If
	 *         no ValeurChamp is found, this method returns null.
	 */
	@Query("select e from ValeurChamp e where e.createdAt = :createdAt and e.isDeleted = :isDeleted")
	List<ValeurChamp> findByCreatedAt(@Param("createdAt")Date createdAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ValeurChamp by using isDeleted as a search criteria.
	 * 
	 * @param isDeleted
	 * @return An Object ValeurChamp whose isDeleted is equals to the given isDeleted. If
	 *         no ValeurChamp is found, this method returns null.
	 */
	@Query("select e from ValeurChamp e where e.isDeleted = :isDeleted")
	List<ValeurChamp> findByIsDeleted(@Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds ValeurChamp by using champFormulaireId as a search criteria.
	 * 
	 * @param champFormulaireId
	 * @return An Object ValeurChamp whose champFormulaireId is equals to the given champFormulaireId. If
	 *         no ValeurChamp is found, this method returns null.
	 */
	@Query("select e from ValeurChamp e where e.champFormulaire.id = :champFormulaireId and e.isDeleted = :isDeleted")
	List<ValeurChamp> findByChampFormulaireId(@Param("champFormulaireId")Integer champFormulaireId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds ValeurChamp by using demandeId as a search criteria.
	 * 
	 * @param demandeId
	 * @return An Object ValeurChamp whose demandeId is equals to the given demandeId. If
	 *         no ValeurChamp is found, this method returns null.
	 */
	@Query("select e from ValeurChamp e where e.demande.id = :demandeId and e.isDeleted = :isDeleted")
	List<ValeurChamp> findByDemandeId(@Param("demandeId")Integer demandeId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds List of ValeurChamp by using valeurChampDto as a search criteria.
	 * 
	 * @param request, em
	 * @return A List of ValeurChamp
	 * @throws DataAccessException,ParseException
	 */
	default List<ValeurChamp> getByCriteria(Request<ValeurChampDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception {
		String req = "select e from ValeurChamp e where e IS NOT NULL";
		HashMap<String, java.lang.Object> param = new HashMap<String, java.lang.Object>();
		req += getWhereExpression(request, param, locale);
		req += " order by e.id desc";
		TypedQuery<ValeurChamp> query = em.createQuery(req, ValeurChamp.class);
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
	 * Finds count of ValeurChamp by using valeurChampDto as a search criteria.
	 * 
	 * @param request, em
	 * @return Number of ValeurChamp
	 * 
	 */
	default Long count(Request<ValeurChampDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception  {
		String req = "select count(e.id) from ValeurChamp e where e IS NOT NULL";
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
	default String getWhereExpression(Request<ValeurChampDto> request, HashMap<String, java.lang.Object> param, Locale locale) throws Exception {
		// main query
		ValeurChampDto dto = request.getData() != null ? request.getData() : new ValeurChampDto();
		dto.setIsDeleted(false);
		String mainReq = generateCriteria(dto, param, 0, locale);
		// others query
		String othersReq = "";
		if (request.getDatas() != null && !request.getDatas().isEmpty()) {
			Integer index = 1;
			for (ValeurChampDto elt : request.getDatas()) {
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
	default String generateCriteria(ValeurChampDto dto, HashMap<String, java.lang.Object> param, Integer index,  Locale locale) throws Exception{
		List<String> listOfQuery = new ArrayList<String>();
		if (dto != null) {
			if (dto.getId()!= null && dto.getId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("id", dto.getId(), "e.id", "Integer", dto.getIdParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getValeur())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("valeur", dto.getValeur(), "e.valeur", "String", dto.getValeurParam(), param, index, locale));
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
			if (dto.getChampFormulaireId()!= null && dto.getChampFormulaireId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("champFormulaireId", dto.getChampFormulaireId(), "e.champFormulaire.id", "Integer", dto.getChampFormulaireIdParam(), param, index, locale));
			}
			if (dto.getDemandeId()!= null && dto.getDemandeId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("demandeId", dto.getDemandeId(), "e.demande.id", "Integer", dto.getDemandeIdParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getChampFormulaireNom())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("champFormulaireNom", dto.getChampFormulaireNom(), "e.champFormulaire.nom", "String", dto.getChampFormulaireNomParam(), param, index, locale));
			}
			List<String> listOfCustomQuery = _generateCriteria(dto, param, index, locale);
			if (Utilities.isNotEmpty(listOfCustomQuery)) {
				listOfQuery.addAll(listOfCustomQuery);
			}
		}
		return CriteriaUtils.getCriteriaByListOfQuery(listOfQuery);
	}
}
