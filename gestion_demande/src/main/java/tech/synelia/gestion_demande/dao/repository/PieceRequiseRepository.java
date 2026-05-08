package tech.synelia.gestion_demande.dao.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Locale;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import tech.synelia.gestion_demande.utils.CriteriaUtils;
import tech.synelia.gestion_demande.utils.Utilities;
import tech.synelia.gestion_demande.utils.dto.*;
import tech.synelia.gestion_demande.utils.contract.*;
import tech.synelia.gestion_demande.utils.contract.Request;
import tech.synelia.gestion_demande.utils.contract.Response;
import tech.synelia.gestion_demande.dao.entity.*;
import tech.synelia.gestion_demande.dao.repository.customize._PieceRequiseRepository;

/**
 * Repository : PieceRequise.
 */
@Repository
public interface PieceRequiseRepository extends JpaRepository<PieceRequise, Integer>, _PieceRequiseRepository {
    @Query("select e from PieceRequise e where e.id = :id and e.isDeleted = :isDeleted")
    PieceRequise findOne(@Param("id")Integer id, @Param("isDeleted")Boolean isDeleted);

    @Query("select e from PieceRequise e where e.nom = :nom and e.isDeleted = :isDeleted")
    List<PieceRequise> findByNom(@Param("nom")String nom, @Param("isDeleted")Boolean isDeleted);

    @Query("select e from PieceRequise e where e.typeDocument.id = :typeDocumentId and e.isDeleted = :isDeleted")
    List<PieceRequise> findByTypeDocumentId(@Param("typeDocumentId")Integer typeDocumentId, @Param("isDeleted")Boolean isDeleted);
    
    default List<PieceRequise> getByCriteria(Request<PieceRequiseDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception {
        String req = "select e from PieceRequise e where e IS NOT NULL";
        HashMap<String, java.lang.Object> param = new HashMap<String, java.lang.Object>();
        req += getWhereExpression(request, param, locale);
        req += " order by e.id desc";
        TypedQuery<PieceRequise> query = em.createQuery(req, PieceRequise.class);
        for (Map.Entry<String, java.lang.Object> entry : param.entrySet()) {
            query.setParameter(entry.getKey(), entry.getValue());
        }
        if (request.getIndex() != null && request.getSize() != null) {
            query.setFirstResult(request.getIndex() * request.getSize());
            query.setMaxResults(request.getSize());
        }
        return query.getResultList();
    }
    
    default Long count(Request<PieceRequiseDto> request, EntityManager em, Locale locale) throws DataAccessException, Exception {
        String req = "select count(e.id) from PieceRequise e where e IS NOT NULL";
        HashMap<String, java.lang.Object> param = new HashMap<String, java.lang.Object>();
        req += getWhereExpression(request, param, locale);
        jakarta.persistence.Query query = em.createQuery(req);
        for (Map.Entry<String, java.lang.Object> entry : param.entrySet()) {
            query.setParameter(entry.getKey(), entry.getValue());
        }
        Long count = (Long) query.getResultList().get(0);
        return count;
    }
    
    default String getWhereExpression(Request<PieceRequiseDto> request, HashMap<String, java.lang.Object> param, Locale locale) throws Exception {
        PieceRequiseDto dto = request.getData() != null ? request.getData() : new PieceRequiseDto();
        dto.setIsDeleted(false);
        String mainReq = generateCriteria(dto, param, 0, locale);
        String othersReq = "";
        if (request.getDatas() != null && !request.getDatas().isEmpty()) {
            Integer index = 1;
            for (PieceRequiseDto elt : request.getDatas()) {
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
    
    default String generateCriteria(PieceRequiseDto dto, HashMap<String, java.lang.Object> param, Integer index, Locale locale) throws Exception {
        List<String> listOfQuery = new ArrayList<String>();
        if (dto != null) {
            if (dto.getId() != null && dto.getId() > 0) {
                listOfQuery.add(CriteriaUtils.generateCriteria("id", dto.getId(), "e.id", "Integer", dto.getIdParam(), param, index, locale));
            }
            if (Utilities.notBlank(dto.getNom())) {
                listOfQuery.add(CriteriaUtils.generateCriteria("nom", dto.getNom(), "e.nom", "String", dto.getNomParam(), param, index, locale));
            }
            if (dto.getTypeDocumentId() != null && dto.getTypeDocumentId() > 0) {
                listOfQuery.add(CriteriaUtils.generateCriteria("typeDocumentId", dto.getTypeDocumentId(), "e.typeDocument.id", "Integer", dto.getTypeDocumentIdParam(), param, index, locale));
            }
            if (dto.getObligatoire() != null) {
                listOfQuery.add(CriteriaUtils.generateCriteria("obligatoire", dto.getObligatoire(), "e.obligatoire", "Boolean", dto.getObligatoireParam(), param, index, locale));
            }
            if (Utilities.notBlank(dto.getFormatAutorise())) {
                listOfQuery.add(CriteriaUtils.generateCriteria("formatAutorise", dto.getFormatAutorise(), "e.formatAutorise", "String", dto.getFormatAutoriseParam(), param, index, locale));
            }
            if (dto.getTailleMaxMo() != null) {
                listOfQuery.add(CriteriaUtils.generateCriteria("tailleMaxMo", dto.getTailleMaxMo(), "e.tailleMaxMo", "Integer", dto.getTailleMaxMoParam(), param, index, locale));
            }
            listOfQuery.add(CriteriaUtils.generateCriteria("isDeleted", dto.getIsDeleted(), "e.isDeleted", "Boolean", dto.getIsDeletedParam(), param, index, locale));
        }
        List<String> listOfCustomQuery = _generateCriteria(dto, param, index, locale);
        if (listOfCustomQuery != null && !listOfCustomQuery.isEmpty()) {
            listOfQuery.addAll(listOfCustomQuery);
        }
        return String.join(" and ", listOfQuery);
    }
}