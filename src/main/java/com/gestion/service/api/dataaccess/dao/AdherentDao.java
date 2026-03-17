package com.gestion.service.api.dataaccess.dao;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import com.gestion.service.api.dataaccess.entities.Adherent;

import java.util.List;

@Repository
public class AdherentDao {

    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Find an Adherent by its ID using a native SQL query.
     */
    public Adherent findById(Long id) {
        String sql = "SELECT * FROM adherent WHERE id = :id";
        Query query = entityManager.createNativeQuery(sql, Adherent.class);
        query.setParameter("id", id);

        @SuppressWarnings("unchecked")
        List<Adherent> results = query.getResultList();
        return results.isEmpty() ? null : results.get(0);
    }
}
