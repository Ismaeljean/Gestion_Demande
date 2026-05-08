package tech.synelia.gestion_demande.dao.repository;

import java.util.Date;
import java.util.List;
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
import tech.synelia.gestion_demande.dao.repository.customize._EtapeWorkflowRepository;

/**
 * Repository : EtapeWorkflow.
 */
@Repository
public interface EtapeWorkflowRepository extends JpaRepository<EtapeWorkflow, Integer>, _EtapeWorkflowRepository {
	/**
	 * Finds EtapeWorkflow by using id as a search criteria.
	 * 
	 * @param id
	 * @return An Object EtapeWorkflow whose id is equals to the given id. If
	 *         no EtapeWorkflow is found, this method returns null.
	 */
	@Query("select e from EtapeWorkflow e where e.id = :id and e.isDeleted = :isDeleted")
	EtapeWorkflow findOne(@Param("id")Integer id, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds EtapeWorkflow by using niveau as a search criteria.
	 * 
	 * @param niveau
	 * @return An Object EtapeWorkflow whose niveau is equals to the given niveau. If
	 *         no EtapeWorkflow is found, this method returns null.
	 */
	@Query("select e from EtapeWorkflow e where e.niveau = :niveau and e.isDeleted = :isDeleted")
	List<EtapeWorkflow> findByNiveau(@Param("niveau")Integer niveau, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeWorkflow by using nom as a search criteria.
	 * 
	 * @param nom
	 * @return An Object EtapeWorkflow whose nom is equals to the given nom. If
	 *         no EtapeWorkflow is found, this method returns null.
	 */
	@Query("select e from EtapeWorkflow e where e.nom = :nom and e.isDeleted = :isDeleted")
	List<EtapeWorkflow> findByNom(@Param("nom")String nom, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeWorkflow by using delaiMaxJours as a search criteria.
	 * 
	 * @param delaiMaxJours
	 * @return An Object EtapeWorkflow whose delaiMaxJours is equals to the given delaiMaxJours. If
	 *         no EtapeWorkflow is found, this method returns null.
	 */
	@Query("select e from EtapeWorkflow e where e.delaiMaxJours = :delaiMaxJours and e.isDeleted = :isDeleted")
	List<EtapeWorkflow> findByDelaiMaxJours(@Param("delaiMaxJours")Integer delaiMaxJours, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeWorkflow by using critere as a search criteria.
	 * 
	 * @param critere
	 * @return An Object EtapeWorkflow whose critere is equals to the given critere. If
	 *         no EtapeWorkflow is found, this method returns null.
	 */
	@Query("select e from EtapeWorkflow e where e.critere = :critere and e.isDeleted = :isDeleted")
	List<EtapeWorkflow> findByCritere(@Param("critere")String critere, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeWorkflow by using roleValidateur as a search criteria.
	 * 
	 * @param roleValidateur
	 * @return An Object EtapeWorkflow whose roleValidateur is equals to the given roleValidateur. If
	 *         no EtapeWorkflow is found, this method returns null.
	 */
	@Query("select e from EtapeWorkflow e where e.roleValidateur = :roleValidateur and e.isDeleted = :isDeleted")
	List<EtapeWorkflow> findByRoleValidateur(@Param("roleValidateur")String roleValidateur, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeWorkflow by using createdBy as a search criteria.
	 * 
	 * @param createdBy
	 * @return An Object EtapeWorkflow whose createdBy is equals to the given createdBy. If
	 *         no EtapeWorkflow is found, this method returns null.
	 */
	@Query("select e from EtapeWorkflow e where e.createdBy = :createdBy and e.isDeleted = :isDeleted")
	List<EtapeWorkflow> findByCreatedBy(@Param("createdBy")Integer createdBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeWorkflow by using updatedBy as a search criteria.
	 * 
	 * @param updatedBy
	 * @return An Object EtapeWorkflow whose updatedBy is equals to the given updatedBy. If
	 *         no EtapeWorkflow is found, this method returns null.
	 */
	@Query("select e from EtapeWorkflow e where e.updatedBy = :updatedBy and e.isDeleted = :isDeleted")
	List<EtapeWorkflow> findByUpdatedBy(@Param("updatedBy")Integer updatedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeWorkflow by using deletedBy as a search criteria.
	 * 
	 * @param deletedBy
	 * @return An Object EtapeWorkflow whose deletedBy is equals to the given deletedBy. If
	 *         no EtapeWorkflow is found, this method returns null.
	 */
	@Query("select e from EtapeWorkflow e where e.deletedBy = :deletedBy and e.isDeleted = :isDeleted")
	List<EtapeWorkflow> findByDeletedBy(@Param("deletedBy")Integer deletedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeWorkflow by using updatedAt as a search criteria.
	 * 
	 * @param updatedAt
	 * @return An Object EtapeWorkflow whose updatedAt is equals to the given updatedAt. If
	 *         no EtapeWorkflow is found, this method returns null.
	 */
	@Query("select e from EtapeWorkflow e where e.updatedAt = :updatedAt and e.isDeleted = :isDeleted")
	List<EtapeWorkflow> findByUpdatedAt(@Param("updatedAt")Date updatedAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeWorkflow by using createdAt as a search criteria.
	 * 
	 * @param createdAt
	 * @return An Object EtapeWorkflow whose createdAt is equals to the given createdAt. If
	 *         no EtapeWorkflow is found, this method returns null.
	 */
	@Query("select e from EtapeWorkflow e where e.createdAt = :createdAt and e.isDeleted = :isDeleted")
	List<EtapeWorkflow> findByCreatedAt(@Param("createdAt")Date createdAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds EtapeWorkflow by using isDeleted as a search criteria.
	 * 
	 * @param isDeleted
	 * @return An Object EtapeWorkflow whose isDeleted is equals to the given isDeleted. If
	 *         no EtapeWorkflow is found, this method returns null.
	 */
	@Query("select e from EtapeWorkflow e where e.isDeleted = :isDeleted")
	List<EtapeWorkflow> findByIsDeleted(@Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds EtapeWorkflow by using typeDocumentId as a search criteria.
	 * 
	 * @param typeDocumentId
	 * @return An Object EtapeWorkflow whose typeDocumentId is equals to the given typeDocumentId. If
	 *         no EtapeWorkflow is found, this method returns null.
	 */
	@Query("select e from EtapeWorkflow e where e.typeDocument.id = :typeDocumentId and e.isDeleted = :isDeleted")
	List<EtapeWorkflow> findByTypeDocumentId(@Param("typeDocumentId")Integer typeDocumentId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds List of EtapeWorkflow by using etapeWorkflowDto as a search criteria.
	 * 
	 * @param request, em
	 * @return A List of EtapeWorkflow
	 * @throws DataAccessException,ParseException
	 */
	default List<EtapeWorkflow> getByCriteria(Request<EtapeWorkflowDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception {
		String req = "select e from EtapeWorkflow e where e IS NOT NULL";
		HashMap<String, java.lang.Object> param = new HashMap<String, java.lang.Object>();
		req += getWhereExpression(request, param, locale);
		req += " order by e.id desc";
		TypedQuery<EtapeWorkflow> query = em.createQuery(req, EtapeWorkflow.class);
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
	 * Finds count of EtapeWorkflow by using etapeWorkflowDto as a search criteria.
	 * 
	 * @param request, em
	 * @return Number of EtapeWorkflow
	 * 
	 */
	default Long count(Request<EtapeWorkflowDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception  {
		String req = "select count(e.id) from EtapeWorkflow e where e IS NOT NULL";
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
	default String getWhereExpression(Request<EtapeWorkflowDto> request, HashMap<String, java.lang.Object> param, Locale locale) throws Exception {
		// main query
		EtapeWorkflowDto dto = request.getData() != null ? request.getData() : new EtapeWorkflowDto();
		dto.setIsDeleted(false);
		String mainReq = generateCriteria(dto, param, 0, locale);
		// others query
		String othersReq = "";
		if (request.getDatas() != null && !request.getDatas().isEmpty()) {
			Integer index = 1;
			for (EtapeWorkflowDto elt : request.getDatas()) {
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
	default String generateCriteria(EtapeWorkflowDto dto, HashMap<String, java.lang.Object> param, Integer index,  Locale locale) throws Exception{
		List<String> listOfQuery = new ArrayList<String>();
		if (dto != null) {
			if (dto.getId()!= null && dto.getId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("id", dto.getId(), "e.id", "Integer", dto.getIdParam(), param, index, locale));
			}
			if (dto.getNiveau()!= null && dto.getNiveau() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("niveau", dto.getNiveau(), "e.niveau", "Integer", dto.getNiveauParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getNom())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("nom", dto.getNom(), "e.nom", "String", dto.getNomParam(), param, index, locale));
			}
			if (dto.getDelaiMaxJours()!= null && dto.getDelaiMaxJours() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("delaiMaxJours", dto.getDelaiMaxJours(), "e.delaiMaxJours", "Integer", dto.getDelaiMaxJoursParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getCritere())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("critere", dto.getCritere(), "e.critere", "String", dto.getCritereParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getRoleValidateur())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("roleValidateur", dto.getRoleValidateur(), "e.roleValidateur", "String", dto.getRoleValidateurParam(), param, index, locale));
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
			if (dto.getTypeDocumentId()!= null && dto.getTypeDocumentId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("typeDocumentId", dto.getTypeDocumentId(), "e.typeDocument.id", "Integer", dto.getTypeDocumentIdParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getTypeDocumentLibelle())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("typeDocumentLibelle", dto.getTypeDocumentLibelle(), "e.typeDocument.libelle", "String", dto.getTypeDocumentLibelleParam(), param, index, locale));
			}
			List<String> listOfCustomQuery = _generateCriteria(dto, param, index, locale);
			if (Utilities.isNotEmpty(listOfCustomQuery)) {
				listOfQuery.addAll(listOfCustomQuery);
			}
		}
		return CriteriaUtils.getCriteriaByListOfQuery(listOfQuery);
	}
}
