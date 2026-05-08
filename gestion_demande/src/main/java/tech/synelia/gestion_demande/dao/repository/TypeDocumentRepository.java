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
import tech.synelia.gestion_demande.dao.repository.customize._TypeDocumentRepository;

/**
 * Repository : TypeDocument.
 */
@Repository
public interface TypeDocumentRepository extends JpaRepository<TypeDocument, Integer>, _TypeDocumentRepository {
	/**
	 * Finds TypeDocument by using id as a search criteria.
	 * 
	 * @param id
	 * @return An Object TypeDocument whose id is equals to the given id. If
	 *         no TypeDocument is found, this method returns null.
	 */
	@Query("select e from TypeDocument e where e.id = :id and e.isDeleted = :isDeleted")
	TypeDocument findOne(@Param("id")Integer id, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds TypeDocument by using libelle as a search criteria.
	 * 
	 * @param libelle
	 * @return An Object TypeDocument whose libelle is equals to the given libelle. If
	 *         no TypeDocument is found, this method returns null.
	 */
	@Query("select e from TypeDocument e where e.libelle = :libelle and e.isDeleted = :isDeleted")
	TypeDocument findByLibelle(@Param("libelle")String libelle, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds TypeDocument by using description as a search criteria.
	 * 
	 * @param description
	 * @return An Object TypeDocument whose description is equals to the given description. If
	 *         no TypeDocument is found, this method returns null.
	 */
	@Query("select e from TypeDocument e where e.description = :description and e.isDeleted = :isDeleted")
	List<TypeDocument> findByDescription(@Param("description")String description, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds TypeDocument by using categorie as a search criteria.
	 * 
	 * @param categorie
	 * @return An Object TypeDocument whose categorie is equals to the given categorie. If
	 *         no TypeDocument is found, this method returns null.
	 */
	@Query("select e from TypeDocument e where e.categorie = :categorie and e.isDeleted = :isDeleted")
	List<TypeDocument> findByCategorie(@Param("categorie")String categorie, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds TypeDocument by using service as a search criteria.
	 * 
	 * @param service
	 * @return An Object TypeDocument whose service is equals to the given service. If
	 *         no TypeDocument is found, this method returns null.
	 */
	@Query("select e from TypeDocument e where e.service = :service and e.isDeleted = :isDeleted")
	List<TypeDocument> findByService(@Param("service")String service, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds TypeDocument by using modelePdf as a search criteria.
	 * 
	 * @param modelePdf
	 * @return An Object TypeDocument whose modelePdf is equals to the given modelePdf. If
	 *         no TypeDocument is found, this method returns null.
	 */
	@Query("select e from TypeDocument e where e.modelePdf = :modelePdf and e.isDeleted = :isDeleted")
	List<TypeDocument> findByModelePdf(@Param("modelePdf")String modelePdf, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds TypeDocument by using createdBy as a search criteria.
	 * 
	 * @param createdBy
	 * @return An Object TypeDocument whose createdBy is equals to the given createdBy. If
	 *         no TypeDocument is found, this method returns null.
	 */
	@Query("select e from TypeDocument e where e.createdBy = :createdBy and e.isDeleted = :isDeleted")
	List<TypeDocument> findByCreatedBy(@Param("createdBy")Integer createdBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds TypeDocument by using updatedBy as a search criteria.
	 * 
	 * @param updatedBy
	 * @return An Object TypeDocument whose updatedBy is equals to the given updatedBy. If
	 *         no TypeDocument is found, this method returns null.
	 */
	@Query("select e from TypeDocument e where e.updatedBy = :updatedBy and e.isDeleted = :isDeleted")
	List<TypeDocument> findByUpdatedBy(@Param("updatedBy")Integer updatedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds TypeDocument by using deletedBy as a search criteria.
	 * 
	 * @param deletedBy
	 * @return An Object TypeDocument whose deletedBy is equals to the given deletedBy. If
	 *         no TypeDocument is found, this method returns null.
	 */
	@Query("select e from TypeDocument e where e.deletedBy = :deletedBy and e.isDeleted = :isDeleted")
	List<TypeDocument> findByDeletedBy(@Param("deletedBy")Integer deletedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds TypeDocument by using updatedAt as a search criteria.
	 * 
	 * @param updatedAt
	 * @return An Object TypeDocument whose updatedAt is equals to the given updatedAt. If
	 *         no TypeDocument is found, this method returns null.
	 */
	@Query("select e from TypeDocument e where e.updatedAt = :updatedAt and e.isDeleted = :isDeleted")
	List<TypeDocument> findByUpdatedAt(@Param("updatedAt")Date updatedAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds TypeDocument by using createdAt as a search criteria.
	 * 
	 * @param createdAt
	 * @return An Object TypeDocument whose createdAt is equals to the given createdAt. If
	 *         no TypeDocument is found, this method returns null.
	 */
	@Query("select e from TypeDocument e where e.createdAt = :createdAt and e.isDeleted = :isDeleted")
	List<TypeDocument> findByCreatedAt(@Param("createdAt")Date createdAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds TypeDocument by using isDeleted as a search criteria.
	 * 
	 * @param isDeleted
	 * @return An Object TypeDocument whose isDeleted is equals to the given isDeleted. If
	 *         no TypeDocument is found, this method returns null.
	 */
	@Query("select e from TypeDocument e where e.isDeleted = :isDeleted")
	List<TypeDocument> findByIsDeleted(@Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds List of TypeDocument by using typeDocumentDto as a search criteria.
	 * 
	 * @param request, em
	 * @return A List of TypeDocument
	 * @throws DataAccessException,ParseException
	 */
	default List<TypeDocument> getByCriteria(Request<TypeDocumentDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception {
		String req = "select e from TypeDocument e where e IS NOT NULL";
		HashMap<String, java.lang.Object> param = new HashMap<String, java.lang.Object>();
		req += getWhereExpression(request, param, locale);
		req += " order by e.id desc";
		TypedQuery<TypeDocument> query = em.createQuery(req, TypeDocument.class);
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
	 * Finds count of TypeDocument by using typeDocumentDto as a search criteria.
	 * 
	 * @param request, em
	 * @return Number of TypeDocument
	 * 
	 */
	default Long count(Request<TypeDocumentDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception  {
		String req = "select count(e.id) from TypeDocument e where e IS NOT NULL";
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
	default String getWhereExpression(Request<TypeDocumentDto> request, HashMap<String, java.lang.Object> param, Locale locale) throws Exception {
		// main query
		TypeDocumentDto dto = request.getData() != null ? request.getData() : new TypeDocumentDto();
		dto.setIsDeleted(false);
		String mainReq = generateCriteria(dto, param, 0, locale);
		// others query
		String othersReq = "";
		if (request.getDatas() != null && !request.getDatas().isEmpty()) {
			Integer index = 1;
			for (TypeDocumentDto elt : request.getDatas()) {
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
	default String generateCriteria(TypeDocumentDto dto, HashMap<String, java.lang.Object> param, Integer index,  Locale locale) throws Exception{
		List<String> listOfQuery = new ArrayList<String>();
		if (dto != null) {
			if (dto.getId()!= null && dto.getId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("id", dto.getId(), "e.id", "Integer", dto.getIdParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getLibelle())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("libelle", dto.getLibelle(), "e.libelle", "String", dto.getLibelleParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getDescription())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("description", dto.getDescription(), "e.description", "String", dto.getDescriptionParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getCategorie())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("categorie", dto.getCategorie(), "e.categorie", "String", dto.getCategorieParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getService())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("service", dto.getService(), "e.service", "String", dto.getServiceParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getModelePdf())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("modelePdf", dto.getModelePdf(), "e.modelePdf", "String", dto.getModelePdfParam(), param, index, locale));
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
			List<String> listOfCustomQuery = _generateCriteria(dto, param, index, locale);
			if (Utilities.isNotEmpty(listOfCustomQuery)) {
				listOfQuery.addAll(listOfCustomQuery);
			}
		}
		return CriteriaUtils.getCriteriaByListOfQuery(listOfQuery);
	}
}
