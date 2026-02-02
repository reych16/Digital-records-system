package diocesis.servicio;

import java.time.LocalDate;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import diocesis.dao.Dao;
import diocesis.modelo.FichaRegistroTO;
import diocesis.modelo.RecomendacionEntrevistaTO;
public class ServicioRecomendacionDao implements Dao<RecomendacionEntrevistaTO>{

	@Override
	public void save(RecomendacionEntrevistaTO t) {
		 EntityManagerFactory emf = null;
		    EntityManager em = null;

		    try {
		        emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
		        em = emf.createEntityManager();

		        em.getTransaction().begin();

		        // Asegurar ficha en estado MANAGED
		        FichaRegistroTO ficha = t.getFichaRegistro();
		        ficha = em.find(FichaRegistroTO.class, ficha.getId());
		        t.setFichaRegistro(ficha);

		        // Agregar a la lista
		        ficha.getRecomendaciones().add(t);

		        em.persist(t);

		        em.getTransaction().commit();
		        System.out.println("✔ Recomendación guardada.");
		    } catch (Exception e) {
		        e.printStackTrace();
		        if (em != null && em.getTransaction().isActive()) em.getTransaction().rollback();
		    } finally {
		        if (em != null) em.close();
		        if (emf != null) emf.close();
		    }
		
		
	}

	@Override
	public List<RecomendacionEntrevistaTO> getAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void update(RecomendacionEntrevistaTO t) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void delete(RecomendacionEntrevistaTO t) {
		// TODO Auto-generated method stub
		
	}

	
	 public static void main(String[] args) {

	        /*ServicioFichaRegistroDao fichaDAO = new ServicioFichaRegistroDao();
	        ServicioRecomendacionDao recomendacionDAO = new ServicioRecomendacionDao();

	        // ===========================================
	        // 1. Cargar Ficha por número
	        // ===========================================
	        FichaRegistroTO ficha = fichaDAO.findByNumero(112);

	        if (ficha == null) {
	            System.out.println("❌ Error: la ficha 112 no existe.");
	            return;
	        }

	        System.out.println("Ficha encontrada: #" + ficha.getFichaNumero());

	        // ===========================================
	        // 2. Primera recomendación
	        // ===========================================
	        RecomendacionEntrevistaTO r1 = new RecomendacionEntrevistaTO();
	        r1.setRecomendada(true);                 // Sí
	        r1.setFecha(LocalDate.of(2025, 11, 28)); // Fecha ejemplo
	        r1.setFichaRegistro(ficha);
	        recomendacionDAO.save(r1);

	        // ===========================================
	        // 3. Segunda recomendación
	        // ===========================================
	        RecomendacionEntrevistaTO r2 = new RecomendacionEntrevistaTO();
	        r2.setRecomendada(false);                // No
	        r2.setFecha(LocalDate.of(2025, 12, 5));
	        r2.setFichaRegistro(ficha);
	        recomendacionDAO.save(r2);

	        // ===========================================
	        // 4. Tercera recomendación
	        // ===========================================
	        RecomendacionEntrevistaTO r3 = new RecomendacionEntrevistaTO();
	        r3.setRecomendada(true);                 // Sí
	        r3.setFecha(LocalDate.now());
	        r3.setFichaRegistro(ficha);
	        recomendacionDAO.save(r3);

	        // ===========================================
	        // 5. Listo
	        // ===========================================
	        System.out.println("\n✔ Se guardaron las recomendaciones asociadas a la ficha #" + ficha.getFichaNumero());*/
	    }
	

}
