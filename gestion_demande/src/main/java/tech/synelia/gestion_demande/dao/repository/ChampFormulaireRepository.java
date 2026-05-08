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
import tech.synelia.gestion_demande.dao.repository.customize._ChampFormulaireRepository;

/**
 * Repository : ChampFormulaire.
 */
@Repository
public interface ChampFormulaireRepository extends JpaRepository<ChampFormulaire, Integer>, _ChampFormulaireRepository {
	/**
	 * Finds ChampFormulaire by using id as a search criteria.
	 * 
	 * @param id
	 * @return An Object ChampFormulaire whose id is equals to the given id. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.id = :id and e.isDeleted = :isDeleted")
	ChampFormulaire findOne(@Param("id")Integer id, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds ChampFormulaire by using nom as a search criteria.
	 * 
	 * @param nom
	 * @return An Object ChampFormulaire whose nom is equals to the given nom. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.nom = :nom and e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByNom(@Param("nom")String nom, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ChampFormulaire by using typeChamp as a search criteria.
	 * 
	 * @param typeChamp
	 * @return An Object ChampFormulaire whose typeChamp is equals to the given typeChamp. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.typeChamp = :typeChamp and e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByTypeChamp(@Param("typeChamp")String typeChamp, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ChampFormulaire by using obligatoire as a search criteria.
	 * 
	 * @param obligatoire
	 * @return An Object ChampFormulaire whose obligatoire is equals to the given obligatoire. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.obligatoire = :obligatoire and e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByObligatoire(@Param("obligatoire")Boolean obligatoire, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ChampFormulaire by using formatValidation as a search criteria.
	 * 
	 * @param formatValidation
	 * @return An Object ChampFormulaire whose formatValidation is equals to the given formatValidation. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.formatValidation = :formatValidation and e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByFormatValidation(@Param("formatValidation")String formatValidation, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ChampFormulaire by using contraintes as a search criteria.
	 * 
	 * @param contraintes
	 * @return An Object ChampFormulaire whose contraintes is equals to the given contraintes. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.contraintes = :contraintes and e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByContraintes(@Param("contraintes")String contraintes, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ChampFormulaire by using ordreAffichage as a search criteria.
	 * 
	 * @param ordreAffichage
	 * @return An Object ChampFormulaire whose ordreAffichage is equals to the given ordreAffichage. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.ordreAffichage = :ordreAffichage and e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByOrdreAffichage(@Param("ordreAffichage")Integer ordreAffichage, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ChampFormulaire by using valeurDefaut as a search criteria.
	 * 
	 * @param valeurDefaut
	 * @return An Object ChampFormulaire whose valeurDefaut is equals to the given valeurDefaut. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.valeurDefaut = :valeurDefaut and e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByValeurDefaut(@Param("valeurDefaut")String valeurDefaut, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ChampFormulaire by using createdBy as a search criteria.
	 * 
	 * @param createdBy
	 * @return An Object ChampFormulaire whose createdBy is equals to the given createdBy. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.createdBy = :createdBy and e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByCreatedBy(@Param("createdBy")Integer createdBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ChampFormulaire by using updatedBy as a search criteria.
	 * 
	 * @param updatedBy
	 * @return An Object ChampFormulaire whose updatedBy is equals to the given updatedBy. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.updatedBy = :updatedBy and e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByUpdatedBy(@Param("updatedBy")Integer updatedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ChampFormulaire by using deletedBy as a search criteria.
	 * 
	 * @param deletedBy
	 * @return An Object ChampFormulaire whose deletedBy is equals to the given deletedBy. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.deletedBy = :deletedBy and e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByDeletedBy(@Param("deletedBy")Integer deletedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ChampFormulaire by using updatedAt as a search criteria.
	 * 
	 * @param updatedAt
	 * @return An Object ChampFormulaire whose updatedAt is equals to the given updatedAt. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.updatedAt = :updatedAt and e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByUpdatedAt(@Param("updatedAt")Date updatedAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ChampFormulaire by using createdAt as a search criteria.
	 * 
	 * @param createdAt
	 * @return An Object ChampFormulaire whose createdAt is equals to the given createdAt. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.createdAt = :createdAt and e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByCreatedAt(@Param("createdAt")Date createdAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds ChampFormulaire by using isDeleted as a search criteria.
	 * 
	 * @param isDeleted
	 * @return An Object ChampFormulaire whose isDeleted is equals to the given isDeleted. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByIsDeleted(@Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds ChampFormulaire by using typeDocumentId as a search criteria.
	 *
	 * @param typeDocumentId
	 * @return An Object ChampFormulaire whose typeDocumentId is equals to the given typeDocumentId. If
	 *         no ChampFormulaire is found, this method returns null.
	 */
	@Query("select e from ChampFormulaire e where e.typeDocument.id = :typeDocumentId and e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByTypeDocumentId(@Param("typeDocumentId")Integer typeDocumentId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds ChampFormulaire by using typeDocumentId and obligatoire as search criteria.
	 *
	 * @param typeDocumentId
	 * @param obligatoire
	 * @param isDeleted
	 * @return List of ChampFormulaire matching the criteria
	 */
	@Query("select e from ChampFormulaire e where e.typeDocument.id = :typeDocumentId and e.obligatoire = :obligatoire and e.isDeleted = :isDeleted")
	List<ChampFormulaire> findByTypeDocumentIdAndObligatoire(@Param("typeDocumentId")Integer typeDocumentId, @Param("obligatoire")Boolean obligatoire, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds List of ChampFormulaire by using champFormulaireDto as a search criteria.
	 * 
	 * @param request, em
	 * @return A List of ChampFormulaire
	 * @throws DataAccessException,ParseException
	 */
	default List<ChampFormulaire> getByCriteria(Request<ChampFormulaireDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception {
		String req = "select e from ChampFormulaire e where e IS NOT NULL";
		HashMap<String, java.lang.Object> param = new HashMap<String, java.lang.Object>();
		req += getWhereExpression(request, param, locale);
		req += " order by e.id desc";
		TypedQuery<ChampFormulaire> query = em.createQuery(req, ChampFormulaire.class);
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
	 * Finds count of ChampFormulaire by using champFormulaireDto as a search criteria.
	 * 
	 * @param request, em
	 * @return Number of ChampFormulaire
	 * 
	 */
	default Long count(Request<ChampFormulaireDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception  {
		String req = "select count(e.id) from ChampFormulaire e where e IS NOT NULL";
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
	default String getWhereExpression(Request<ChampFormulaireDto> request, HashMap<String, java.lang.Object> param, Locale locale) throws Exception {
		// main query
		ChampFormulaireDto dto = request.getData() != null ? request.getData() : new ChampFormulaireDto();
		dto.setIsDeleted(false);
		String mainReq = generateCriteria(dto, param, 0, locale);
		// others query
		String othersReq = "";
		if (request.getDatas() != null && !request.getDatas().isEmpty()) {
			Integer index = 1;
			for (ChampFormulaireDto elt : request.getDatas()) {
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
	default String generateCriteria(ChampFormulaireDto dto, HashMap<String, java.lang.Object> param, Integer index,  Locale locale) throws Exception{
		List<String> listOfQuery = new ArrayList<String>();
		if (dto != null) {
			if (dto.getId()!= null && dto.getId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("id", dto.getId(), "e.id", "Integer", dto.getIdParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getNom())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("nom", dto.getNom(), "e.nom", "String", dto.getNomParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getTypeChamp())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("typeChamp", dto.getTypeChamp(), "e.typeChamp", "String", dto.getTypeChampParam(), param, index, locale));
			}
			if (dto.getObligatoire()!= null) {
				listOfQuery.add(CriteriaUtils.generateCriteria("obligatoire", dto.getObligatoire(), "e.obligatoire", "Boolean", dto.getObligatoireParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getFormatValidation())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("formatValidation", dto.getFormatValidation(), "e.formatValidation", "String", dto.getFormatValidationParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getContraintes())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("contraintes", dto.getContraintes(), "e.contraintes", "String", dto.getContraintesParam(), param, index, locale));
			}
			if (dto.getOrdreAffichage()!= null && dto.getOrdreAffichage() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("ordreAffichage", dto.getOrdreAffichage(), "e.ordreAffichage", "Integer", dto.getOrdreAffichageParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getValeurDefaut())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("valeurDefaut", dto.getValeurDefaut(), "e.valeurDefaut", "String", dto.getValeurDefautParam(), param, index, locale));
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
