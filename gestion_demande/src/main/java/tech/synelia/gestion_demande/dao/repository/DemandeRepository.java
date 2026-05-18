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
import tech.synelia.gestion_demande.dao.repository.customize._DemandeRepository;

/**
 * Repository : Demande.
 */
@Repository
public interface DemandeRepository extends JpaRepository<Demande, Integer>, _DemandeRepository {
	/**
	 * Finds Demande by using id as a search criteria.
	 * 
	 * @param id
	 * @return An Object Demande whose id is equals to the given id. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.id = :id and e.isDeleted = :isDeleted")
	Demande findOne(@Param("id")Integer id, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds Demande by numeroReference starting with a prefix.
	 * 
	 * @param prefix
	 * @return List of Demande
	 */
	@Query("select e from Demande e where e.numeroReference like concat(:prefix, '%') and e.isDeleted = false")
	List<Demande> findByNumeroReferenceStartingWith(@Param("prefix") String prefix);

	/**
	 * Finds Demande by using statut as a search criteria.
	 * 
	 * @param statut
	 * @return An Object Demande whose statut is equals to the given statut. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.statut = :statut and e.isDeleted = :isDeleted")
	List<Demande> findByStatut(@Param("statut")String statut, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Demande by using numeroReference as a search criteria.
	 * 
	 * @param numeroReference
	 * @return An Object Demande whose numeroReference is equals to the given numeroReference. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.numeroReference = :numeroReference and e.isDeleted = :isDeleted")
	List<Demande> findByNumeroReference(@Param("numeroReference")String numeroReference, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Demande by using commentaireDemandeur as a search criteria.
	 * 
	 * @param commentaireDemandeur
	 * @return An Object Demande whose commentaireDemandeur is equals to the given commentaireDemandeur. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.commentaireDemandeur = :commentaireDemandeur and e.isDeleted = :isDeleted")
	List<Demande> findByCommentaireDemandeur(@Param("commentaireDemandeur")String commentaireDemandeur, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Demande by using dateBrouillon as a search criteria.
	 * 
	 * @param dateBrouillon
	 * @return An Object Demande whose dateBrouillon is equals to the given dateBrouillon. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.dateBrouillon = :dateBrouillon and e.isDeleted = :isDeleted")
	List<Demande> findByDateBrouillon(@Param("dateBrouillon")Date dateBrouillon, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Demande by using dateEnCours as a search criteria.
	 * 
	 * @param dateEnCours
	 * @return An Object Demande whose dateEnCours is equals to the given dateEnCours. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.dateEnCours = :dateEnCours and e.isDeleted = :isDeleted")
	List<Demande> findByDateEnCours(@Param("dateEnCours")Date dateEnCours, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Demande by using dateSoumission as a search criteria.
	 * 
	 * @param dateSoumission
	 * @return An Object Demande whose dateSoumission is equals to the given dateSoumission. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.dateSoumission = :dateSoumission and e.isDeleted = :isDeleted")
	List<Demande> findByDateSoumission(@Param("dateSoumission")Date dateSoumission, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Demande by using dateApprouve as a search criteria.
	 * 
	 * @param dateApprouve
	 * @return An Object Demande whose dateApprouve is equals to the given dateApprouve. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.dateApprouve = :dateApprouve and e.isDeleted = :isDeleted")
	List<Demande> findByDateApprouve(@Param("dateApprouve")Date dateApprouve, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Demande by using dateRejet as a search criteria.
	 * 
	 * @param dateRejet
	 * @return An Object Demande whose dateRejet is equals to the given dateRejet. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.dateRejet = :dateRejet and e.isDeleted = :isDeleted")
	List<Demande> findByDateRejet(@Param("dateRejet")Date dateRejet, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Demande by using createdBy as a search criteria.
	 * 
	 * @param createdBy
	 * @return An Object Demande whose createdBy is equals to the given createdBy. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.createdBy = :createdBy and e.isDeleted = :isDeleted")
	List<Demande> findByCreatedBy(@Param("createdBy")Integer createdBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Demande by using updatedBy as a search criteria.
	 * 
	 * @param updatedBy
	 * @return An Object Demande whose updatedBy is equals to the given updatedBy. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.updatedBy = :updatedBy and e.isDeleted = :isDeleted")
	List<Demande> findByUpdatedBy(@Param("updatedBy")Integer updatedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Demande by using deletedBy as a search criteria.
	 * 
	 * @param deletedBy
	 * @return An Object Demande whose deletedBy is equals to the given deletedBy. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.deletedBy = :deletedBy and e.isDeleted = :isDeleted")
	List<Demande> findByDeletedBy(@Param("deletedBy")Integer deletedBy, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Demande by using updatedAt as a search criteria.
	 * 
	 * @param updatedAt
	 * @return An Object Demande whose updatedAt is equals to the given updatedAt. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.updatedAt = :updatedAt and e.isDeleted = :isDeleted")
	List<Demande> findByUpdatedAt(@Param("updatedAt")Date updatedAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Demande by using createdAt as a search criteria.
	 * 
	 * @param createdAt
	 * @return An Object Demande whose createdAt is equals to the given createdAt. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.createdAt = :createdAt and e.isDeleted = :isDeleted")
	List<Demande> findByCreatedAt(@Param("createdAt")Date createdAt, @Param("isDeleted")Boolean isDeleted);
	/**
	 * Finds Demande by using isDeleted as a search criteria.
	 * 
	 * @param isDeleted
	 * @return An Object Demande whose isDeleted is equals to the given isDeleted. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.isDeleted = :isDeleted")
	List<Demande> findByIsDeleted(@Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds Demande by using typeDocumentId as a search criteria.
	 * 
	 * @param typeDocumentId
	 * @return An Object Demande whose typeDocumentId is equals to the given typeDocumentId. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.typeDocument.id = :typeDocumentId and e.isDeleted = :isDeleted")
	List<Demande> findByTypeDocumentId(@Param("typeDocumentId")Integer typeDocumentId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds Demande by using userId as a search criteria.
	 * 
	 * @param userId
	 * @return An Object Demande whose userId is equals to the given userId. If
	 *         no Demande is found, this method returns null.
	 */
	@Query("select e from Demande e where e.user.id = :userId and e.isDeleted = :isDeleted")
	List<Demande> findByUserId(@Param("userId")Integer userId, @Param("isDeleted")Boolean isDeleted);

	/**
	 * Finds List of Demande by using demandeDto as a search criteria.
	 * 
	 * @param request, em
	 * @return A List of Demande
	 * @throws DataAccessException,ParseException
	 */
	default List<Demande> getByCriteria(Request<DemandeDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception {
		String req = "select e from Demande e where e IS NOT NULL";
		HashMap<String, java.lang.Object> param = new HashMap<String, java.lang.Object>();
		req += getWhereExpression(request, param, locale);
		req += " order by e.id desc";
		TypedQuery<Demande> query = em.createQuery(req, Demande.class);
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
	 * Finds count of Demande by using demandeDto as a search criteria.
	 * 
	 * @param request, em
	 * @return Number of Demande
	 * 
	 */
	default Long count(Request<DemandeDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception  {
		String req = "select count(e.id) from Demande e where e IS NOT NULL";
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
	default String getWhereExpression(Request<DemandeDto> request, HashMap<String, java.lang.Object> param, Locale locale) throws Exception {
		// main query
		DemandeDto dto = request.getData() != null ? request.getData() : new DemandeDto();
		dto.setIsDeleted(false);
		String mainReq = generateCriteria(dto, param, 0, locale);
		// others query
		String othersReq = "";
		if (request.getDatas() != null && !request.getDatas().isEmpty()) {
			Integer index = 1;
			for (DemandeDto elt : request.getDatas()) {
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
	default String generateCriteria(DemandeDto dto, HashMap<String, java.lang.Object> param, Integer index,  Locale locale) throws Exception{
		List<String> listOfQuery = new ArrayList<String>();
		if (dto != null) {
			if (dto.getId()!= null && dto.getId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("id", dto.getId(), "e.id", "Integer", dto.getIdParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getStatut())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("statut", dto.getStatut(), "e.statut", "String", dto.getStatutParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getNumeroReference())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("numeroReference", dto.getNumeroReference(), "e.numeroReference", "String", dto.getNumeroReferenceParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getCommentaireDemandeur())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("commentaireDemandeur", dto.getCommentaireDemandeur(), "e.commentaireDemandeur", "String", dto.getCommentaireDemandeurParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getDateBrouillon())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("dateBrouillon", dto.getDateBrouillon(), "e.dateBrouillon", "Date", dto.getDateBrouillonParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getDateEnCours())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("dateEnCours", dto.getDateEnCours(), "e.dateEnCours", "Date", dto.getDateEnCoursParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getDateSoumission())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("dateSoumission", dto.getDateSoumission(), "e.dateSoumission", "Date", dto.getDateSoumissionParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getDateApprouve())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("dateApprouve", dto.getDateApprouve(), "e.dateApprouve", "Date", dto.getDateApprouveParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getDateRejet())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("dateRejet", dto.getDateRejet(), "e.dateRejet", "Date", dto.getDateRejetParam(), param, index, locale));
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
			if (dto.getUserId()!= null && dto.getUserId() > 0) {
				listOfQuery.add(CriteriaUtils.generateCriteria("userId", dto.getUserId(), "e.user.id", "Integer", dto.getUserIdParam(), param, index, locale));
			}
			if (Utilities.notBlank(dto.getTypeDocumentLibelle())) {
				listOfQuery.add(CriteriaUtils.generateCriteria("typeDocumentLibelle", dto.getTypeDocumentLibelle(), "e.typeDocument.libelle", "String", dto.getTypeDocumentLibelleParam(), param, index, locale));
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
