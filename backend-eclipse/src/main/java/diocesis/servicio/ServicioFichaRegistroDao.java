package diocesis.servicio;

import diocesis.dao.Dao;
import diocesis.modelo.AsistenciaBrindadaTO;
import diocesis.modelo.FamiliarTO;
import diocesis.modelo.FichaRegistroTO;
import diocesis.modelo.ParroquiaTO;
import diocesis.modelo.SolicitanteTO;
import diocesis.modelo.ViviendaTO;

import javax.persistence.*;

import java.util.ArrayList;
import java.util.List;

public class ServicioFichaRegistroDao implements Dao<FichaRegistroTO> {

	private static final String PERSISTENCE_UNIT = "ProyectoComponentes";

	@Override
	public List<FichaRegistroTO> getAll() {
		EntityManagerFactory emf = null;
		EntityManager em = null;
		List<FichaRegistroTO> lista = null;
		try {
			emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
			em = emf.createEntityManager();
			lista = em.createQuery("SELECT f FROM FichaRegistroTO f", FichaRegistroTO.class).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (em != null)
				em.close();
			if (emf != null)
				emf.close();
		}
		return lista;
	}

	@Override
	public void save(FichaRegistroTO ficha) {
		EntityManagerFactory emf = null;
		EntityManager em = null;
		try {
			emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
			em = emf.createEntityManager();
			em.getTransaction().begin();
			em.persist(ficha);
			em.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			if (em != null && em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
		} finally {
			if (em != null)
				em.close();
			if (emf != null)
				emf.close();
		}
	}

	@Override
	public void update(FichaRegistroTO ficha) {
		EntityManagerFactory emf = null;
		EntityManager em = null;
		try {
			emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
			em = emf.createEntityManager();
			em.getTransaction().begin();
			em.merge(ficha);
			em.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			if (em != null && em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
		} finally {
			if (em != null)
				em.close();
			if (emf != null)
				emf.close();
		}
	}

	@Override
	public void delete(FichaRegistroTO ficha) {
		EntityManagerFactory emf = null;
		EntityManager em = null;
		try {
			emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
			em = emf.createEntityManager();
			em.getTransaction().begin();
			FichaRegistroTO fichaRef = em.find(FichaRegistroTO.class, ficha.getId());
			if (fichaRef != null) {
				em.remove(fichaRef);
			}
			em.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			if (em != null && em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
		} finally {
			if (em != null)
				em.close();
			if (emf != null)
				emf.close();
		}
	}

	public FichaRegistroTO findByNumero(int num) {
		EntityManagerFactory emf = null;
		EntityManager em = null;
		FichaRegistroTO ficha = null;

		try {
			emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
			em = emf.createEntityManager();

			try {
				ficha = em
						.createQuery("SELECT f FROM FichaRegistroTO f WHERE f.fichaNumero = :n", FichaRegistroTO.class)
						.setParameter("n", num).getSingleResult();
			} catch (javax.persistence.NoResultException nr) {
				// No hay resultado → devolver null (silencioso)
				ficha = null;
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (em != null)
				em.close();
			if (emf != null)
				emf.close();
		}

		return ficha;
	}

	public void saveFichaCompleta(
	        FichaRegistroTO ficha,
	        ViviendaTO vivienda,
	        SolicitanteTO solicitante,
	        List<FamiliarTO> familiares,
	        List<AsistenciaBrindadaTO> asistencias,
	        Integer parroquiaId
	) {
	    EntityManagerFactory emf = null;
	    EntityManager em = null;

	    try {
	        emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
	        em = emf.createEntityManager();
	        em.getTransaction().begin();

	        if (parroquiaId == null) {
	            throw new IllegalArgumentException("Debe seleccionar una parroquia.");
	        }

	        ParroquiaTO parroquia = em.find(ParroquiaTO.class, parroquiaId);
	        if (parroquia == null) {
	            throw new RuntimeException("La parroquia con ID " + parroquiaId + " no existe.");
	        }
	        ficha.setParroquia(parroquia);

	        if (vivienda != null) {
	            ficha.setVivienda(vivienda);
	            vivienda.setFichaRegistro(ficha);
	        }

	        if (solicitante != null) {
	            ficha.setSolicitante(solicitante);
	            solicitante.setFichaRegistro(ficha);

	            // SIEMPRE setear lista, aunque esté vacía
	            solicitante.setFamiliares(familiares != null ? familiares : new ArrayList<>());

	            if (familiares != null) {
	                for (FamiliarTO fam : familiares) {
	                    fam.setSolicitante(solicitante);
	                }
	            }
	        }

	        if (asistencias != null) {
	            for (AsistenciaBrindadaTO a : asistencias) {
	                a.setFichaRegistro(ficha);
	            }
	            ficha.setAsistenciasBrindadas(asistencias);
	        }

	        em.persist(ficha);
	        em.getTransaction().commit();

	    } catch (Exception e) {
	        if (em != null && em.getTransaction().isActive()) em.getTransaction().rollback();
	        throw e; // <-- CLAVE: que el controller se entere
	    } finally {
	        if (em != null) em.close();
	        if (emf != null) emf.close();
	    }
	}


	
	public void guardarFichaCompleta(
            FichaRegistroTO ficha,
            ViviendaTO vivienda,
            SolicitanteTO solicitante,
            List<FamiliarTO> familiares, // puede ser null
            List<AsistenciaBrindadaTO> asistencias, // puede ser null
            Integer parroquiaId // obligatorio
    ) {
        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
            em = emf.createEntityManager();
            em.getTransaction().begin();

            // Validar parroquia obligatoria
            if (parroquiaId == null) {
                throw new IllegalArgumentException("El ID de parroquia es obligatorio.");
            }

            ParroquiaTO parroquia = em.find(ParroquiaTO.class, parroquiaId);
            if (parroquia == null) {
                throw new RuntimeException("La parroquia con ID " + parroquiaId + " no existe.");
            }
            ficha.setParroquia(parroquia);

            // Asociar vivienda y solicitante
            if (vivienda != null) {
                ficha.setVivienda(vivienda);
                vivienda.setFichaRegistro(ficha);
            }

            if (solicitante != null) {
                ficha.setSolicitante(solicitante);
                solicitante.setFichaRegistro(ficha);

                // Solo asociar familiares si la lista no es null ni vacía
                if (familiares != null && !familiares.isEmpty()) {
                    for (FamiliarTO fam : familiares) {
                        fam.setSolicitante(solicitante);
                    }
                    solicitante.setFamiliares(familiares);
                }
            }

            // Asociar asistencias si hay
            if (asistencias != null && !asistencias.isEmpty()) {
                for (AsistenciaBrindadaTO asistencia : asistencias) {
                    asistencia.setFichaRegistro(ficha);
                }
                ficha.setAsistenciasBrindadas(asistencias);
            }

            // Persistir solo la ficha (por cascada guarda todo lo relacionado)
            em.persist(ficha);

            em.getTransaction().commit();
            System.out.println("Ficha completa guardada con parroquia obligatoria.");

        } catch (Exception e) {
            e.printStackTrace();
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
                System.out.println("Transacción revertida por error.");
            }
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }
	public List<FichaRegistroTO> obtenerRegistros() {
		EntityManagerFactory emf = null;
		EntityManager em = null;
		List<FichaRegistroTO> registros = new ArrayList<>();

		try {
			emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
			em = emf.createEntityManager();

			String jpql = "SELECT f FROM FichaRegistroTO f " + "LEFT JOIN FETCH f.solicitante s "
					+ "LEFT JOIN FETCH f.parroquia p";

			registros = em.createQuery(jpql, FichaRegistroTO.class).getResultList();

			// Debug / Log
			System.out.println("Total fichas encontradas: " + registros.size());
			for (FichaRegistroTO f : registros) {
				System.out.println("Ficha: " + f.getFichaNumero());
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (em != null)
				em.close();
			if (emf != null)
				emf.close();
		}
		return registros;
	}

	public void mostrarRegistrosPorCedula(long cedula) {
		EntityManagerFactory emf = null;
		EntityManager em = null;

		try {
			emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
			em = emf.createEntityManager();

			String jpql = "SELECT s.identificacion, f.id, p.nombreParroquia " + "FROM FichaRegistroTO f "
					+ "JOIN f.solicitante s " + "JOIN f.parroquia p " + "WHERE s.identificacion = :cedula";

			List<Object[]> resultados = em.createQuery(jpql).setParameter("cedula", cedula).getResultList();

			System.out.println("Cédula | ID Ficha | Parroquia");
			System.out.println("-----------------------------------");
			if (resultados.isEmpty()) {
				System.out.println("No se encontraron registros para la cédula: " + cedula);
			} else {
				for (Object[] fila : resultados) {
					System.out.println(fila[0] + " | " + fila[1] + " | " + fila[2]);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (em != null)
				em.close();
			if (emf != null)
				emf.close();
		}
	}
	
	public FichaRegistroTO findById(Long id) {
	    EntityManagerFactory emf = null;
	    EntityManager em = null;
	    FichaRegistroTO ficha = null;

	    try {
	        emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
	        em = emf.createEntityManager();

	        ficha = em.find(FichaRegistroTO.class, id);

	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        if (em != null) em.close();
	        if (emf != null) emf.close();
	    }

	    return ficha;
	}
	
	public FichaRegistroTO findByIdCompleta(Long id) {
	    EntityManager em = null;
	    EntityManagerFactory emf = null;

	    try {
	        emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
	        em = emf.createEntityManager();

	        return em.createQuery(
	            "SELECT f FROM FichaRegistroTO f " +
	            "LEFT JOIN FETCH f.parroquia " +
	            "LEFT JOIN FETCH f.vivienda " +
	            "LEFT JOIN FETCH f.solicitante s " +
	            "LEFT JOIN FETCH s.familiares " +   // ✅ UNA SOLA LISTA
	            "WHERE f.id = :id",
	            FichaRegistroTO.class
	        )
	        .setParameter("id", id)
	        .getSingleResult();

	    } finally {
	        if (em != null) em.close();
	        if (emf != null) emf.close();
	    }
	}
	public List<AsistenciaBrindadaTO> obtenerAsistenciasPorFicha(Long idFicha) {
	    EntityManager em = null;
	    EntityManagerFactory emf = null;

	    try {
	        emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
	        em = emf.createEntityManager();

	        return em.createQuery(
	            "SELECT a FROM AsistenciaBrindadaTO a " +
	            "JOIN FETCH a.tipoAsistencia " +
	            "WHERE a.fichaRegistro.id = :id",
	            AsistenciaBrindadaTO.class
	        )
	        .setParameter("id", idFicha)
	        .getResultList();

	    } finally {
	        if (em != null) em.close();
	        if (emf != null) emf.close();
	    }
	}
}