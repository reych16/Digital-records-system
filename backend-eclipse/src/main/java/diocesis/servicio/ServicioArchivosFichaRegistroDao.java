package diocesis.servicio;


import javax.persistence.*;

import diocesis.dao.Dao;
import diocesis.modelo.ArchivosFichaRegistroTO;

import java.util.List;

public class ServicioArchivosFichaRegistroDao implements Dao<ArchivosFichaRegistroTO> {

    private static final String PERSISTENCE_UNIT = "ProyectoComponentes";

    @Override
    public List<ArchivosFichaRegistroTO> getAll() {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        List<ArchivosFichaRegistroTO> lista = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            lista = em.createQuery("SELECT a FROM ArchivosFichaRegistroTO a", ArchivosFichaRegistroTO.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
        return lista;
    }

    @Override
    public void save(ArchivosFichaRegistroTO archivo) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            em.getTransaction().begin();
            em.persist(archivo);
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
    public void update(ArchivosFichaRegistroTO archivo) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            em.getTransaction().begin();
            em.merge(archivo);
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
    public void delete(ArchivosFichaRegistroTO archivo) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            em.getTransaction().begin();
            ArchivosFichaRegistroTO archivoRef = em.find(ArchivosFichaRegistroTO.class, archivo.getId());
            if (archivoRef != null) {
                em.remove(archivoRef);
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
    
    public List<ArchivosFichaRegistroTO> findByFichaId(Long fichaId) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        List<ArchivosFichaRegistroTO> lista = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            lista = em.createQuery(
                "SELECT a FROM ArchivosFichaRegistroTO a WHERE a.fichaRegistro.id = :fichaId",
                ArchivosFichaRegistroTO.class)
                .setParameter("fichaId", fichaId)
                .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
        return lista;
    }
}