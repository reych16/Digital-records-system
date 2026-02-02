package diocesis.servicio;

import diocesis.dao.Dao;
import diocesis.modelo.ViviendaTO;

import javax.persistence.*;
import java.util.List;

public class ServicioViviendaDao implements Dao<ViviendaTO> {

    private static final String PERSISTENCE_UNIT = "ProyectoComponentes";

    @Override
    public List<ViviendaTO> getAll() {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        List<ViviendaTO> lista = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            lista = em.createQuery("SELECT v FROM ViviendaTO v", ViviendaTO.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
        return lista;
    }

    @Override
    public void save(ViviendaTO vivienda) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            em.getTransaction().begin();
            em.persist(vivienda);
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
    public void update(ViviendaTO vivienda) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            em.getTransaction().begin();
            em.merge(vivienda);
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
    public void delete(ViviendaTO vivienda) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            em.getTransaction().begin();
            ViviendaTO viviendaRef = em.find(ViviendaTO.class, vivienda.getId());
            if (viviendaRef != null) {
                em.remove(viviendaRef);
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
    
    
    
    
    
    
    public ViviendaTO buscarViviendaPorIdFichaRegistro(Long idFichaRegistro) {
        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();

            return em.createQuery(
                    "SELECT v FROM ViviendaTO v WHERE v.fichaRegistro.id = :idFicha",
                    ViviendaTO.class
            )
            .setParameter("idFicha", idFichaRegistro)
            .getSingleResult();

        } catch (NoResultException e) {
            return null; // no hay vivienda para esa ficha
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }

}




