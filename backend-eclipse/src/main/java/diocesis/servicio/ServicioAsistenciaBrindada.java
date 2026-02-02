package diocesis.servicio;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import diocesis.dao.Dao;
import diocesis.modelo.AsistenciaBrindadaTO;
import diocesis.modelo.TipoAsistenciaTO;

public class ServicioAsistenciaBrindada implements Dao<AsistenciaBrindadaTO>{
	private static EntityManager em = null;
	private static EntityManagerFactory entityManagerFactory = null;

	
	@Override
	public List<AsistenciaBrindadaTO> getAll() {
        EntityManager em = null;

        try {
            startEntityManagerFactory("ProyectoComponentes");
            em = entityManagerFactory.createEntityManager();

            List<AsistenciaBrindadaTO> lista = em.createQuery(
                    "SELECT a FROM AsistenciaBrindadaTO a " +
                    "LEFT JOIN FETCH a.tipoAsistencia " +
                    "LEFT JOIN FETCH a.fichaRegistro " +
                    "ORDER BY a.id",
                    AsistenciaBrindadaTO.class
            ).getResultList();

            return (lista != null) ? lista : new ArrayList<>();

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        } finally {
            if (em != null) em.close();
        }
    }

	
	
	public List<AsistenciaBrindadaTO> findByFichaId(Long fichaId) {
        EntityManager em = null;

        try {
            startEntityManagerFactory("ProyectoComponentes");
            em = entityManagerFactory.createEntityManager();

            List<AsistenciaBrindadaTO> lista = em.createQuery(
                    "SELECT a FROM AsistenciaBrindadaTO a " +
                    "LEFT JOIN FETCH a.tipoAsistencia " +
                    "WHERE a.fichaRegistro.id = :fichaId " +
                    "ORDER BY a.tipoAsistencia.id",
                    AsistenciaBrindadaTO.class
            )
            .setParameter("fichaId", fichaId)
            .getResultList();

            return (lista != null) ? lista : new ArrayList<>();

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        } finally {
            if (em != null) em.close();
        }
    }
	

	@Override
	public void save(AsistenciaBrindadaTO t) {
	    EntityManagerFactory emf = null;
	    EntityManager em = null;

	    try {
	        emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	        em = emf.createEntityManager();

	        em.getTransaction().begin();

	        // Buscar el Tipo de Asistencia por ID
	        TipoAsistenciaTO tipo = em.find(
	                TipoAsistenciaTO.class,
	                t.getTipoAsistencia().getId()
	        );

	        if (tipo == null) {
	            throw new RuntimeException("❌ El Tipo de Asistencia con ID " 
	                    + t.getTipoAsistencia().getId() 
	                    + " no existe.");
	        }

	        // Asignar el objeto real
	        t.setTipoAsistencia(tipo);

	        // Insertar asistencia
	        em.persist(t);

	        em.getTransaction().commit();
	        System.out.println("✔ Asistencia brindada guardada correctamente.");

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
	public void update(AsistenciaBrindadaTO t) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void delete(AsistenciaBrindadaTO t) {
		// TODO Auto-generated method stub
		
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

        Scanner sc = new Scanner(System.in);
        ServicioAsistenciaBrindada servicio = new ServicioAsistenciaBrindada();
        ServicioTipoAsistencia servicioTipo = new ServicioTipoAsistencia();

        System.out.println("=== REGISTRAR ASISTENCIA BRINDADA ===");

     
      

        // Selección de tipo de asistencia
        System.out.print("\nSeleccione el ID del tipo de asistencia: ");
        int idTipo = Integer.parseInt(sc.nextLine());

        TipoAsistenciaTO tipo = new TipoAsistenciaTO();
        tipo.setId(idTipo);

        // Crear el objeto
        AsistenciaBrindadaTO asistencia = new AsistenciaBrindadaTO();
        asistencia.setTipoAsistencia(tipo);

        System.out.print("Modalidad: ");
        asistencia.setModalidad(sc.nextLine());

        System.out.print("Frecuencia: ");
        asistencia.setFrecuencia(sc.nextLine());

        System.out.print("Duración: ");
        asistencia.setDuracion(sc.nextLine());

        System.out.print("Valor: ");
        asistencia.setValor(sc.nextLine());

        System.out.print("Comentario: ");
        asistencia.setComentario(sc.nextLine());

        // Guardar en BD
        servicio.save(asistencia);

        System.out.println("\n✔ Registro completado.");
        sc.close();
    }
	
	
	
	
	public List<AsistenciaBrindadaTO> buscarPorIdFichaConTipo(Long idFichaRegistro) {
	    EntityManagerFactory emf = null;
	    EntityManager em = null;

	    try {
	        emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	        em = emf.createEntityManager();

	        return em.createQuery(
	            "SELECT a FROM AsistenciaBrindadaTO a " +
	            "JOIN FETCH a.tipoAsistencia t " +         // <-- trae el nombre
	            "WHERE a.fichaRegistro.id = :idFicha " +   // <-- filtra por ficha
	            "ORDER BY a.id",
	            AsistenciaBrindadaTO.class
	        )
	        .setParameter("idFicha", idFichaRegistro)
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
