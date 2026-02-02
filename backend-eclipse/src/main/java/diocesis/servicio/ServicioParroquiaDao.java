package diocesis.servicio;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import diocesis.dao.Dao;
import diocesis.modelo.ParroquiaFilial;
import diocesis.modelo.ParroquiaTO;



public class ServicioParroquiaDao implements Dao<ParroquiaTO>{
	private static EntityManager em = null;
	private static EntityManagerFactory entityManagerFactory = null;
	


public static void autoGenerateParroquiaFilial() {
    try {
        startEntityManagerFactory("ProyectoComponentes");

        em = entityManagerFactory.createEntityManager();
        em.getTransaction().begin();

        for (ParroquiaFilial parroquiaEnum : ParroquiaFilial.values()) {
            ParroquiaTO parroquia = new ParroquiaTO();
            parroquia.setNombreParroquia(parroquiaEnum.getNombre());
            parroquia.setFilial(parroquiaEnum.getFilial());

            em.persist(parroquia);
        }

        em.getTransaction().commit();
        stopEntityManagerFactory();

        System.out.println("Parroquias inicializadas automáticamente.");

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
	public List<ParroquiaTO> getAll() {
	    EntityManagerFactory emf = null;
	    EntityManager em = null;
	    List<ParroquiaTO> lista = null;
	    try {
	        emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	        em = emf.createEntityManager();
	        lista = em.createQuery("SELECT p FROM ParroquiaTO p", ParroquiaTO.class).getResultList();
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        if (em != null) em.close();
	        if (emf != null) emf.close();
	    }
	    return lista;
	}


	@Override
	public void save(ParroquiaTO t) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void update(ParroquiaTO t) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void delete(ParroquiaTO t) {
		// TODO Auto-generated method stub
		
	}
	
	public static void main(String[] args) {
	    autoGenerateParroquiaFilial();
	}

}