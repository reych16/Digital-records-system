package diocesis.servicio;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;

import diocesis.modelo.FichaRegistroTO;
import diocesis.modelo.GastoTO;
import diocesis.modelo.ObservacionesEntrevistaTO;
import diocesis.modelo.RecomendacionEntrevistaTO;

public class ServicioGastoDAO {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("ProyectoComponentes");

    protected EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // ======================================================
    //   CLASE INTERNA: RegistroEntrevistaDAO
    // ======================================================
    public class RegistroEntrevistaDAO {

        private EntityManager getEntityManager() {
            return emf.createEntityManager();
        }

        /**
         * Guarda observaciones, recomendaciones y gastos
         * en UNA SOLA TRANSACCIÓN para el expediente.
         */
        public void saveTodoEnUnaTransaccion(
                int numeroExpediente,
                List<ObservacionesEntrevistaTO> observaciones,
                List<RecomendacionEntrevistaTO> recomendaciones,
                List<GastoTO> gastos) {

            EntityManager em = getEntityManager();
            try {
                em.getTransaction().begin();

                // Obtener la ficha real desde BD
                FichaRegistroTO ficha = em.createQuery(
                                "SELECT f FROM FichaRegistroTO f WHERE f.fichaNumero = :numExp",
                                FichaRegistroTO.class)
                        .setParameter("numExp", numeroExpediente)
                        .getSingleResult();

                // Observaciones
                if (observaciones != null) {
                    for (ObservacionesEntrevistaTO obs : observaciones) {
                        obs.setFichaRegistro(ficha);
                        em.persist(obs);
                    }
                }

                // Recomendaciones
                if (recomendaciones != null) {
                    for (RecomendacionEntrevistaTO rec : recomendaciones) {
                        rec.setFichaRegistro(ficha);
                        em.persist(rec);
                    }
                }

                // Gastos
                if (gastos != null) {
                    for (GastoTO g : gastos) {
                        g.setFicha(ficha);
                        em.persist(g);
                    }
                }

                em.getTransaction().commit();

            } catch (Exception e) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw e;
            } finally {
                em.close();
            }
        }
        
        public void saveAllEnUnaTransaccion(
	            Integer numeroFicha,
	            List<ObservacionesEntrevistaTO> observaciones,
	            List<RecomendacionEntrevistaTO> recomendaciones,
	            List<GastoTO> gastos
	    ) {

	        EntityManagerFactory emf = null;
	        EntityManager em = null;

	        try {
	            emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	            em = emf.createEntityManager();

	            em.getTransaction().begin();

	            // ==================================================
	            // 1. Buscar ficha por su número (¡SIEMPRE funciona!)
	            // ==================================================
	            FichaRegistroTO ficha = em.createQuery(
	                    "SELECT f FROM FichaRegistroTO f WHERE f.fichaNumero = :num",
	                    FichaRegistroTO.class
	            ).setParameter("num", numeroFicha)
	             .getSingleResult();

	            if (ficha == null) {
	                throw new RuntimeException("La ficha con número " + numeroFicha + " no existe.");
	            }

	            // ==================================================
	            // 2. Guardar observaciones
	            // ==================================================
	            if (observaciones != null) {
	                for (ObservacionesEntrevistaTO o : observaciones) {
	                    o.setFichaRegistro(ficha);
	                    em.persist(o);
	                    ficha.getObservacionesEntrevista().add(o);
	                }
	            }

	            // ==================================================
	            // 3. Guardar recomendaciones
	            // ==================================================
	            if (recomendaciones != null) {
	                for (RecomendacionEntrevistaTO r : recomendaciones) {
	                    r.setFichaRegistro(ficha);
	                    em.persist(r);
	                    ficha.getRecomendaciones().add(r);
	                }
	            }

	            // ==================================================
	            // 4. Guardar gastos
	            // ==================================================
	            if (gastos != null) {
	                for (GastoTO g : gastos) {
	                    g.setFicha(ficha); // opcional si lo necesitas
	                    em.persist(g);
	                }
	            }

	            em.getTransaction().commit();
	            System.out.println("✔ Todo guardado correctamente");

	        } catch (Exception e) {
	            e.printStackTrace();
	            if (em != null && em.getTransaction().isActive()) {
	                em.getTransaction().rollback();
	                System.out.println("❌ ROLLBACK realizado.");
	            }
	        } finally {
	            if (em != null) em.close();
	            if (emf != null) emf.close();
	        }
	    }
	
        

        // ==============================
        //   MÉTODOS PARA CARGAR DATOS
        // ==============================
        public List<GastoTO> obtenerGastosPorExpediente(int numExp) {
            EntityManager em = getEntityManager();
            try {
                return em.createQuery(
                                "SELECT g FROM GastoTO g WHERE g.ficha.fichaNumero = :numExp",
                                GastoTO.class)
                        .setParameter("numExp", numExp)
                        .getResultList();
            } finally {
                em.close();
            }
        }

        public List<ObservacionesEntrevistaTO> obtenerObservacionesPorExpediente(int numExp) {
            EntityManager em = getEntityManager();
            try {
                return em.createQuery(
                                "SELECT o FROM ObservacionesEntrevistaTO o " +
                                        "WHERE o.fichaRegistro.fichaNumero = :numExp",
                                ObservacionesEntrevistaTO.class)
                        .setParameter("numExp", numExp)
                        .getResultList();
            } finally {
                em.close();
            }
        }

        public List<RecomendacionEntrevistaTO> obtenerRecomendacionesPorExpediente(int numExp) {
            EntityManager em = getEntityManager();
            try {
                return em.createQuery(
                                "SELECT r FROM RecomendacionEntrevistaTO r " +
                                        "WHERE r.fichaRegistro.fichaNumero = :numExp",
                                RecomendacionEntrevistaTO.class)
                        .setParameter("numExp", numExp)
                        .getResultList();
            } finally {
                em.close();
            }
        }

        // ==============================
        //   ELIMINAR PARA "MODIFICAR"
        // ==============================
		public void eliminarTodoPorExpediente(int numExp) {
			EntityManager em = getEntityManager();
			try {
				em.getTransaction().begin();

				// 1) Traer la ficha real (managed) por número de expediente
				FichaRegistroTO ficha = null;
				try {
					ficha = em.createQuery("SELECT f FROM FichaRegistroTO f WHERE f.fichaNumero = :numExp",
							FichaRegistroTO.class).setParameter("numExp", numExp).getSingleResult();
				} catch (NoResultException e) {
					// Si no existe ficha, no hay nada que borrar
					em.getTransaction().commit();
					return;
				}

				// 2) Borrar hijos por la ENTIDAD ficha (evita cross join en MySQL)
				em.createQuery("DELETE FROM GastoTO g WHERE g.ficha = :ficha").setParameter("ficha", ficha)
						.executeUpdate();

				em.createQuery("DELETE FROM ObservacionesEntrevistaTO o WHERE o.fichaRegistro = :ficha")
						.setParameter("ficha", ficha).executeUpdate();

				em.createQuery("DELETE FROM RecomendacionEntrevistaTO r WHERE r.fichaRegistro = :ficha")
						.setParameter("ficha", ficha).executeUpdate();

				em.getTransaction().commit();

			} catch (Exception e) {
				if (em.getTransaction().isActive())
					em.getTransaction().rollback();
				throw e;
			} finally {
				em.close();
			}
		}
	}
}