package diocesis.servicio;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import diocesis.dao.Dao;
import diocesis.modelo.TipoAsistenciaEnum;
import diocesis.modelo.TipoAsistenciaTO;

public class ServicioTipoAsistencia implements Dao<TipoAsistenciaTO>{
	
	private static EntityManager em = null;
	private static EntityManagerFactory entityManagerFactory = null;
	
	
	public static void autoGenerateTipoAsistencia() {
	    try {
	        startEntityManagerFactory("ProyectoComponentes");

	        em = entityManagerFactory.createEntityManager();
	        em.getTransaction().begin();

	        for (TipoAsistenciaEnum tipo : TipoAsistenciaEnum.values()) {

	            // Buscar si ya existe por nombre
	            List<TipoAsistenciaTO> existentes = em
	                    .createQuery("SELECT t FROM TipoAsistenciaTO t WHERE t.tipoAsistencia = :nombre",
	                            TipoAsistenciaTO.class)
	                    .setParameter("nombre", tipo.getDescripcion())
	                    .getResultList();

	            if (existentes.isEmpty()) {
	                // No existe → insertar
	                TipoAsistenciaTO nuevo = new TipoAsistenciaTO();
	                nuevo.setTipoAsistencia(tipo.getDescripcion());
	                em.persist(nuevo);
	                System.out.println("Insertado: " + tipo.getDescripcion());
	            } else {
	                System.out.println("Ya existía: " + tipo.getDescripcion());
	            }
	        }

	        em.getTransaction().commit();
	        stopEntityManagerFactory();

	        System.out.println("✔ Tipos de asistencia inicializados correctamente.");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	public static void startEntityManagerFactory(String persistenceUnit) throws Exception {
		if (entityManagerFactory == null) {
			try {
				entityManagerFactory = Persistence.createEntityManagerFactory(persistenceUnit);

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	public static void stopEntityManagerFactory() throws Exception {

		if (entityManagerFactory != null) {
			if (entityManagerFactory.isOpen()) {
				try {
					entityManagerFactory.close();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			entityManagerFactory = null;
		}
	}
	
	public static void main(String[] args) {

	    System.out.println("=== AUTO GENERAR TIPOS DE ASISTENCIA ===");

	    autoGenerateTipoAsistencia();

	    System.out.println("Proceso finalizado.");
	}


	@Override
	public List<TipoAsistenciaTO> getAll() {
        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
            em = emf.createEntityManager();

            List<TipoAsistenciaTO> lista = em
                    .createQuery("SELECT t FROM TipoAsistenciaTO t ORDER BY t.id", TipoAsistenciaTO.class)
                    .getResultList();

            return (lista != null) ? lista : new ArrayList<>();

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }


	@Override
	public void save(TipoAsistenciaTO t) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void update(TipoAsistenciaTO t) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void delete(TipoAsistenciaTO t) {
		// TODO Auto-generated method stub
		
	}

}
