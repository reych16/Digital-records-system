package diocesis.servicio;

import diocesis.dao.Dao;
import diocesis.modelo.SolicitanteTO;

import javax.persistence.*;
import java.util.List;

public class ServicioSolicitanteDao implements Dao<SolicitanteTO> {

    private static final String PERSISTENCE_UNIT = "ProyectoComponentes";

    @Override
    public List<SolicitanteTO> getAll() {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        List<SolicitanteTO> lista = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            lista = em.createQuery("SELECT s FROM SolicitanteTO s", SolicitanteTO.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
        return lista;
    }

    @Override
    public void save(SolicitanteTO solicitante) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            em.getTransaction().begin();
            em.persist(solicitante);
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
    public void update(SolicitanteTO solicitante) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            em.getTransaction().begin();
            em.merge(solicitante);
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
    public void delete(SolicitanteTO solicitante) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();
            em.getTransaction().begin();
            SolicitanteTO solicitanteRef = em.find(SolicitanteTO.class, solicitante.getId());
            if (solicitanteRef != null) {
                em.remove(solicitanteRef);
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
    
    
    public SolicitanteTO buscarPorIdFichaRegistro(Long idFichaRegistro) {
        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em = emf.createEntityManager();

            TypedQuery<SolicitanteTO> q = em.createQuery(
                "SELECT s FROM SolicitanteTO s WHERE s.fichaRegistro.id = :idFicha",
                SolicitanteTO.class
            );
            q.setParameter("idFicha", idFichaRegistro);

            return q.getSingleResult(); // si no existe, lanza NoResultException
        } catch (NoResultException e) {
            return null; // no encontró solicitante con esa ficha
        } catch (NonUniqueResultException e) {
            // Si te llegara a pasar (idealmente no, por ser OneToOne)
            // podrías decidir devolver el primero o lanzar excepción.
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }

    
    
    
}