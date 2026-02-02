package diocesis.servicio;

import javax.persistence.Persistence;

import diocesis.dao.Dao;
import diocesis.modelo.RolUsuarioTO;
import diocesis.modelo.TipoRol;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

public class ServicioRolDao implements Dao<RolUsuarioTO> {

	private static EntityManager em = null;
	private static EntityManagerFactory entityManagerFactory = null;

	public static void main(String[] args) {

		autoGenerateRol();
	}

	public static void autoGenerateRol() {
		try {
			startEntityManagerFactory("ProyectoComponentes");

			em = entityManagerFactory.createEntityManager();
			em.getTransaction().begin();

			for (TipoRol tipo : TipoRol.values()) {
				RolUsuarioTO userrol = new RolUsuarioTO();
				userrol.setRol(tipo);
				em.persist(userrol);
			}

			em.getTransaction().commit();
			stopEntityManagerFactory();

			System.out.println("Roles inicializados automáticamente.");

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

	@Override
	public List<RolUsuarioTO> getAll() {
	    EntityManagerFactory emf = null;
	    EntityManager em = null;

	    try {
	        emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	        em = emf.createEntityManager();

	        return em.createQuery(
	                "SELECT r FROM RolUsuarioTO r ORDER BY r.id",
	                RolUsuarioTO.class
	        ).getResultList();

	    } catch (Exception e) {
	        e.printStackTrace();
	        return new java.util.ArrayList<>();
	    } finally {
	        if (em != null) em.close();
	        if (emf != null) emf.close();
	    }
	}

	@Override
	public void save(RolUsuarioTO t) {
		// TODO Auto-generated method stub

	}

	@Override
	public void update(RolUsuarioTO t) {
		// TODO Auto-generated method stub

	}

	@Override
	public void delete(RolUsuarioTO t) {
		// TODO Auto-generated method stub

	}
}
