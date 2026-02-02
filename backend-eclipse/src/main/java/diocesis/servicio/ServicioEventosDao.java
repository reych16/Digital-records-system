package diocesis.servicio;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import diocesis.dao.Dao;
import diocesis.modelo.EventosTO;
import diocesis.modelo.ParroquiaTO;

public class ServicioEventosDao implements Dao<EventosTO>{
	
	private static EntityManager em = null;
	private static EntityManagerFactory entityManagerFactory = null;
	
	@Override
	public List<EventosTO> getAll() {
		EntityManagerFactory emf = null;
	    EntityManager em = null;
	    List<EventosTO> eventos = new ArrayList<>();

	    try {
	        emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	        em = emf.createEntityManager();

	        String jpql = "SELECT e FROM EventosTO e "
	                     + "LEFT JOIN FETCH e.parroquia p";

	        eventos = em.createQuery(jpql, EventosTO.class).getResultList();

	        // Debug / Log
	        System.out.println("Total eventos encontrados: " + eventos.size());
	        for (EventosTO e : eventos) {
	            System.out.println("Evento: " + e.getNombreEvento() +
	                               " | Parroquia: " +
	                               (e.getParroquia() != null ? e.getParroquia().getNombreParroquia() : "Sin parroquia"));
	        }

	    } catch (Exception ex) {
	        ex.printStackTrace();
	    } finally {
	        if (em != null) em.close();
	        if (emf != null) emf.close();
	    }

	    return eventos;
	}
	
	public List<EventosTO> obtenerEventosPorParroquia(String nombreParroquia) {
	    EntityManagerFactory emf = null;
	    EntityManager em = null;
	    List<EventosTO> eventos = new ArrayList<>();

	    try {
	        emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	        em = emf.createEntityManager();

	        String jpql = "SELECT e FROM EventosTO e "
	                     + "JOIN FETCH e.parroquia p "
	                     + "WHERE LOWER(p.nombreParroquia) LIKE LOWER(:nombre)";

	        eventos = em.createQuery(jpql, EventosTO.class)
	                    .setParameter("nombre", "%" + nombreParroquia + "%")
	                    .getResultList();

	        // Debug
	        System.out.println("Total eventos encontrados: " + eventos.size());
	        for (EventosTO e : eventos) {
	            System.out.println("Evento: " + e.getNombreEvento()
	                               + " | Parroquia: " + e.getParroquia().getNombreParroquia());
	        }

	    } catch (Exception ex) {
	        ex.printStackTrace();
	    } finally {
	        if (em != null) em.close();
	        if (emf != null) emf.close();
	    }

	    return eventos;
	}


	@Override
	public void save(EventosTO t) {
		EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
            em = emf.createEntityManager();

            em.getTransaction().begin();

            // Guardar evento
            em.persist(t);

            em.getTransaction().commit();
            System.out.println("Evento guardado correctamente.");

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
	public void update(EventosTO t) {
	    EntityManagerFactory emf = null;
	    EntityManager em = null;

	    try {
	        emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	        em = emf.createEntityManager();

	        em.getTransaction().begin();

	        // 1) Traer el evento real de la BD
	        EventosTO eventoBD = em.find(EventosTO.class, t.getId());
	        if (eventoBD == null) {
	            throw new RuntimeException("No existe el evento con id: " + t.getId());
	        }

	        // 2) Actualizar campos
	        eventoBD.setNombreEvento(t.getNombreEvento());
	        eventoBD.setLugarEvento(t.getLugarEvento());
	        eventoBD.setDescripcionEvento(t.getDescripcionEvento());
	        eventoBD.setFechaEvento(t.getFechaEvento());

	        // 3) Parroquia: traer la parroquia real por ID (evita problemas de entidad detached)
	        if (t.getParroquia() != null && t.getParroquia().getId() != null) {
	            ParroquiaTO parroquiaBD = em.find(ParroquiaTO.class, t.getParroquia().getId());
	            if (parroquiaBD == null) {
	                throw new RuntimeException("No existe la parroquia con id: " + t.getParroquia().getId());
	            }
	            eventoBD.setParroquia(parroquiaBD);
	        } else {
	            eventoBD.setParroquia(null);
	        }

	        // 4) Guardar cambios (find + cambios ya persiste, pero merge lo deja explícito)
	        em.merge(eventoBD);

	        em.getTransaction().commit();
	        System.out.println("Evento actualizado correctamente. ID=" + eventoBD.getId());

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
	public void delete(EventosTO t) {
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
	
	/* public static void main(String[] args) {

	        // ID de parroquia ya existente en la BD
	        Integer idParroquia = 1;  // <-- PONÉ AQUÍ EL ID REAL

	        // Obtener EntityManager para buscar la parroquia existente
	        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	        EntityManager em = emf.createEntityManager();

	        // Buscar parroquia
	        ParroquiaTO parroquia = em.find(ParroquiaTO.class, idParroquia);

	        if (parroquia == null) {
	            System.out.println("❌ La parroquia con ID " + idParroquia + " no existe.");
	            em.close();
	            emf.close();
	            return;
	        }

	        System.out.println("✔ Parroquia encontrada: " + parroquia.getNombreParroquia());

	        // Crear servicio de eventos
	        ServicioEventosDao servicio = new ServicioEventosDao();

	        // Crear evento
	        EventosTO evento = new EventosTO();
	        evento.setNombreEvento("Misa de enfermos");
	        evento.setLugarEvento("Auditorio Parroquial");
	        evento.setDescripcionEvento("Encuentro juvenil de oración.");
	        evento.setFechaEvento(new java.util.Date());

	        // Asociar parroquia existente al evento
	        evento.setParroquia(parroquia);

	        // Guardar evento
	        servicio.save(evento);

	        System.out.println("✔ Evento guardado y asociado a la parroquia ID " + idParroquia);

	        // Cerrar
	        em.close();
	        emf.close();
	    }*/
	
	/*public static void main(String[] args) {

	    ServicioEventosDao servicio = new ServicioEventosDao();

	    System.out.println("===== LISTANDO TODOS LOS EVENTOS =====");

	    List<EventosTO> eventos = servicio.getAll();

	    if (eventos == null || eventos.isEmpty()) {
	        System.out.println("❌ No hay eventos registrados.");
	        return;
	    }

	    for (EventosTO e : eventos) {
	        System.out.println("--------------------------------------");
	        System.out.println("ID Evento: " + e.getId());
	        System.out.println("Nombre: " + e.getNombreEvento());
	        System.out.println("Lugar: " + e.getLugarEvento());
	        System.out.println("Fecha: " + e.getFechaEvento());
	        System.out.println("Descripción: " + e.getDescripcionEvento());

	        if (e.getParroquia() != null) {
	            System.out.println("Parroquia: " + e.getParroquia().getNombreParroquia());
	            System.out.println("Parroquia ID: " + e.getParroquia().getId());
	        } else {
	            System.out.println("Parroquia: (Sin parroquia asociada)");
	        }
	    }

	    System.out.println("===== FIN DE LISTADO =====");
	}*/
	
	public static void main(String[] args) {

	    ServicioEventosDao servicio = new ServicioEventosDao();

	    // Nombre parcial o completo a buscar
	    String nombreParroquia = "san"; // <-- Cambialo para probar

	    System.out.println("===== BUSCANDO EVENTOS POR PARROQUIA: " + nombreParroquia + " =====");

	    List<EventosTO> eventos = servicio.obtenerEventosPorParroquia(nombreParroquia);

	    if (eventos == null || eventos.isEmpty()) {
	        System.out.println("❌ No se encontraron eventos para la parroquia indicada.");
	        return;
	    }

	    for (EventosTO e : eventos) {
	        System.out.println("--------------------------------------");
	        System.out.println("ID Evento: " + e.getId());
	        System.out.println("Nombre: " + e.getNombreEvento());
	        System.out.println("Lugar: " + e.getLugarEvento());
	        System.out.println("Fecha: " + e.getFechaEvento());
	        System.out.println("Descripción: " + e.getDescripcionEvento());

	        if (e.getParroquia() != null) {
	            System.out.println("Parroquia: " + e.getParroquia().getNombreParroquia());
	            System.out.println("Parroquia ID: " + e.getParroquia().getId());
	        }
	    }

	    System.out.println("===== FIN DE RESULTADOS =====");
	}


	

}
