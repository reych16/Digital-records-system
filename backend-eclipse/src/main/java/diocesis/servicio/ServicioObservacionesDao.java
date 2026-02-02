package diocesis.servicio;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import diocesis.dao.Dao;
import diocesis.modelo.FichaRegistroTO;
import diocesis.modelo.ObservacionesEntrevistaTO;

public class ServicioObservacionesDao implements Dao<FichaRegistroTO> {

	@Override
	public List<FichaRegistroTO> getAll() {
		// TODO Auto-generated method stub
		return null;
	}

	 public void save(ObservacionesEntrevistaTO obs) {
	        EntityManagerFactory emf = null;
	        EntityManager em = null;

	        try {
	            emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	            em = emf.createEntityManager();

	            em.getTransaction().begin();

	            // Asegurar que la ficha está en estado MANAGED
	            FichaRegistroTO ficha = obs.getFichaRegistro();
	            ficha = em.find(FichaRegistroTO.class, ficha.getId());
	            obs.setFichaRegistro(ficha);

	            // Agregar observación a la lista de la ficha
	            ficha.getObservacionesEntrevista().add(obs);

	            em.persist(obs);

	            em.getTransaction().commit();
	            System.out.println("Observación guardada correctamente.");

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
	public void update(FichaRegistroTO t) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void delete(FichaRegistroTO t) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void save(FichaRegistroTO t) {
		// TODO Auto-generated method stub
		
	}
	
	
	public static void main(String[] args) {

        ServicioFichaRegistroDao fichaDAO = new ServicioFichaRegistroDao();
        ServicioObservacionesDao obsDAO = new ServicioObservacionesDao();

        // ===============================
        // 0. CARGAR FICHA EXISTENTE
        // ===============================
        FichaRegistroTO ficha = fichaDAO.findByNumero(112);

        if (ficha == null) {
            System.out.println("❌ Error: La ficha NO existe.");
            return;
        }

        // ===============================
        // 1. CREAR OBSERVACIÓN
        // ===============================
        ObservacionesEntrevistaTO obs = new ObservacionesEntrevistaTO();
        obs.setObservaciones("El solicitante presenta mejoría, seguimiento programado.");
        obs.setFichaRegistro(ficha);

        // ===============================
        // 2. GUARDAR OBSERVACIÓN
        // ===============================
        obsDAO.save(obs);

        // ===============================
        // 3. CONFIRMACIÓN
        // ===============================
        System.out.println("\n✔ Observación registrada para la ficha #" + ficha.getFichaNumero());
    }


}
