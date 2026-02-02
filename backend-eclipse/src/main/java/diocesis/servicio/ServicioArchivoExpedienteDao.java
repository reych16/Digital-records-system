package diocesis.servicio;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import diocesis.dao.Dao;
import diocesis.modelo.ArchivoExpedienteTO;
import diocesis.modelo.FichaRegistroTO;

public class ServicioArchivoExpedienteDao implements Dao<ArchivoExpedienteTO> {

    private static final String PERSISTENCE_UNIT = "ProyectoComponentes";

    private EntityManagerFactory getEmf() {
        return Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
    }

    private EntityManager getEntityManager(EntityManagerFactory emf) {
        return emf.createEntityManager();
    }

    @Override
    public List<ArchivoExpedienteTO> getAll() {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = getEmf();
            em = getEntityManager(emf);
            TypedQuery<ArchivoExpedienteTO> q =
                em.createQuery("SELECT a FROM ArchivoExpedienteTO a", ArchivoExpedienteTO.class);
            return q.getResultList();
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }

    @Override
    public void save(ArchivoExpedienteTO archivo) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = getEmf();
            em = getEntityManager(emf);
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
    public void update(ArchivoExpedienteTO archivo) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = getEmf();
            em = getEntityManager(emf);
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
    public void delete(ArchivoExpedienteTO archivo) {
        if (archivo == null || archivo.getId() == null) return;
        eliminarPorId(archivo.getId());
    }

    public List<ArchivoExpedienteTO> listarPorFicha(int numeroFicha) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = getEmf();
            em = getEntityManager(emf);

            TypedQuery<ArchivoExpedienteTO> q = em.createQuery(
                "SELECT a FROM ArchivoExpedienteTO a " +
                "WHERE a.fichaRegistro.fichaNumero = :fichaNumero",
                ArchivoExpedienteTO.class);
            q.setParameter("fichaNumero", numeroFicha);

            return q.getResultList();
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }

    public void eliminarPorId(Long idArchivo) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = getEmf();
            em = getEntityManager(emf);
            em.getTransaction().begin();
            ArchivoExpedienteTO arch = em.find(ArchivoExpedienteTO.class, idArchivo);
            if (arch != null) {
                em.remove(arch);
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

    public ArchivoExpedienteTO crearArchivoParaFicha(
            int numeroFicha,
            String nombreArchivo,
            String tipoContenido,
            String rutaFisica) {

        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = getEmf();
            em = getEntityManager(emf);
            em.getTransaction().begin();

            FichaRegistroTO ficha = em.createQuery(
                "SELECT f FROM FichaRegistroTO f WHERE f.fichaNumero = :n",
                FichaRegistroTO.class)
                .setParameter("n", numeroFicha)
                .getSingleResult();

            ArchivoExpedienteTO archivo = new ArchivoExpedienteTO();
            archivo.setNombreArchivo(nombreArchivo);
            archivo.setTipoContenido(tipoContenido);
            archivo.setRutaFisica(rutaFisica);
            archivo.setFichaRegistro(ficha);

            em.persist(archivo);
            em.getTransaction().commit();
            return archivo;

        } catch (Exception e) {
            e.printStackTrace();
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            return null;
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }
}