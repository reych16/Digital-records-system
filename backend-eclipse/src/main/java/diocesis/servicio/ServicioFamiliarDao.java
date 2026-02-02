package diocesis.servicio;

import diocesis.dao.Dao;
import diocesis.modelo.FamiliarTO;

import javax.persistence.*;
import java.util.List;

public class ServicioFamiliarDao implements Dao<FamiliarTO> {

    private static final String PERSISTENCE_UNIT = "ProyectoComponentes";

    @Override
    public List<FamiliarTO> getAll() {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        List<FamiliarTO> lista = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            lista = em.createQuery("SELECT f FROM FamiliarTO f", FamiliarTO.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
        return lista;
    }

    @Override
    public void save(FamiliarTO familiar) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            em.getTransaction().begin();
            em.persist(familiar);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }

    @Override
    public void update(FamiliarTO familiar) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            em.getTransaction().begin();
            em.merge(familiar);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }

    @Override
    public void delete(FamiliarTO familiar) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            em.getTransaction().begin();
            FamiliarTO familiarRef = em.find(FamiliarTO.class, familiar.getId());
            if (familiarRef != null) {
                em.remove(familiarRef);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }
    
    
    
    public List<FamiliarTO> buscarFamiliaresPorIdSolicitante(Long idSolicitante) {
        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();

            return em.createQuery(
                    "SELECT f FROM FamiliarTO f WHERE f.solicitante.id = :idSol ORDER BY f.id",
                    FamiliarTO.class
            )
            .setParameter("idSol", idSolicitante)
            .getResultList();

        } catch (Exception e) {
            e.printStackTrace();
            return java.util.Collections.emptyList();
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }

    
}