package diocesis.servicio;

import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;

import org.mindrot.jbcrypt.BCrypt;

import diocesis.dao.Dao;
import diocesis.modelo.RolUsuarioTO;
import diocesis.modelo.UsuarioTO;

public class ServicioUsuarioDao implements Dao<UsuarioTO> {

	private static EntityManager em = null;
	private static EntityManagerFactory entityManagerFactory = null;

	@Override
	public void save(UsuarioTO usuario) {
	    EntityManagerFactory emf = null;
	    EntityManager em = null;

	    try {
	        emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	        em = emf.createEntityManager();
	        em.getTransaction().begin();

	        RolUsuarioTO rol = em.find(RolUsuarioTO.class, usuario.getRol_usuario().getId());
	        if (rol == null) {
	            throw new RuntimeException("❌ El rol con ID " + usuario.getRol_usuario().getId() + " no existe.");
	        }
	        usuario.setRol_usuario(rol);

	        // 🔒 Encriptar solo si NO parece BCrypt ya
	        if (usuario.getPassword() != null && !usuario.getPassword().startsWith("$2a$") && !usuario.getPassword().startsWith("$2b$")) {
	            String hash = BCrypt.hashpw(usuario.getPassword(), BCrypt.gensalt(10));
	            usuario.setPassword(hash);
	        }

	        em.persist(usuario);
	        em.getTransaction().commit();

	    } catch (Exception e) {
	        e.printStackTrace();
	        if (em != null && em.getTransaction().isActive()) em.getTransaction().rollback();
	    } finally {
	        if (em != null) em.close();
	        if (emf != null) emf.close();
	    }
	}

	public UsuarioTO login(long cedula, String passwordIngresada) {
		EntityManagerFactory emf = null;
		EntityManager em = null;

		try {
			emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
			em = emf.createEntityManager();

			List<UsuarioTO> lista = em
					.createQuery("SELECT u FROM UsuarioTO u WHERE u.cedula = :cedula", UsuarioTO.class)
					.setParameter("cedula", cedula).getResultList();

			// ❌ No existe usuario
			if (lista.isEmpty()) {
				return null;
			}

			UsuarioTO usuario = lista.get(0);

			// ❌ Usuario inactivo
			if (!usuario.isActive()) {
				return null;
			}

			// 🔒 Validar password encriptado
			if (BCrypt.checkpw(passwordIngresada, usuario.getPassword())) {
				return usuario;
			}

			// ❌ Password incorrecto
			return null;

		} finally {
			if (em != null)
				em.close();
			if (emf != null)
				emf.close();
		}
	}

	public boolean actualizarEstadoUsuario(long cedula, boolean activo) {
		EntityManagerFactory emf = null;
		EntityManager em = null;

		try {
			emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
			em = emf.createEntityManager();

			em.getTransaction().begin();

			UsuarioTO usuario = em.createQuery("SELECT u FROM UsuarioTO u WHERE u.cedula = :cedula", UsuarioTO.class)
					.setParameter("cedula", cedula).getSingleResult();

			usuario.setActive(activo);

			em.merge(usuario);

			em.getTransaction().commit();

			System.out.println("Estado del usuario actualizado. Cédula: " + cedula + " | Activo: " + activo);

			return true;

		} catch (NoResultException e) {
			System.out.println("❌ No existe usuario con cédula: " + cedula);
			if (em != null && em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			return false;

		} catch (Exception e) {
			e.printStackTrace();
			if (em != null && em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			return false;

		} finally {
			if (em != null)
				em.close();
			if (emf != null)
				emf.close();
		}
	}

	public boolean actualizarRolUsuario(Long userId, Integer rolId) {
	    EntityManagerFactory emf = null;
	    EntityManager em = null;

	    try {
	        emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	        em = emf.createEntityManager();

	        em.getTransaction().begin();

	        UsuarioTO usuario = em.find(UsuarioTO.class, userId);
	        if (usuario == null) {
	            em.getTransaction().rollback();
	            return false;
	        }

	        RolUsuarioTO rol = em.find(RolUsuarioTO.class, rolId);
	        if (rol == null) {
	            em.getTransaction().rollback();
	            return false;
	        }

	        usuario.setRol_usuario(rol);
	        em.merge(usuario);

	        em.getTransaction().commit();
	        System.out.println("Rol actualizado. userId=" + userId + " rolId=" + rolId);
	        return true;

	    } catch (Exception e) {
	        e.printStackTrace();
	        if (em != null && em.getTransaction().isActive()) em.getTransaction().rollback();
	        return false;
	    } finally {
	        if (em != null) em.close();
	        if (emf != null) emf.close();
	    }
	}
	
	public boolean cambiarPasswordBCrypt(Long userId, String actualPlain, String nuevaPlain) {
	    EntityManagerFactory emf = null;
	    EntityManager em = null;

	    try {
	        emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	        em = emf.createEntityManager();

	        UsuarioTO u = em.find(UsuarioTO.class, userId);
	        if (u == null) return false;

	        if (u.getPassword() == null || !BCrypt.checkpw(actualPlain, u.getPassword())) {
	            return false;
	        }

	        String nuevoHash = BCrypt.hashpw(nuevaPlain, BCrypt.gensalt(10));

	        em.getTransaction().begin();
	        u.setPassword(nuevoHash);
	        em.merge(u);
	        em.getTransaction().commit();

	        return true;

	    } catch (Exception e) {
	        e.printStackTrace();
	        if (em != null && em.getTransaction().isActive()) em.getTransaction().rollback();
	        return false;
	    } finally {
	        if (em != null) em.close();
	        if (emf != null) emf.close();
	    }
	}

	public String generarTokenRecuperacionPorEmail(String email, int minutosValidez) {
	    EntityManagerFactory emf = null;
	    EntityManager em = null;

	    try {
	        emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	        em = emf.createEntityManager();

	        UsuarioTO u = em.createQuery(
	                "SELECT u FROM UsuarioTO u WHERE u.email = :email", UsuarioTO.class)
	                .setParameter("email", email)
	                .getResultList()
	                .stream()
	                .findFirst()
	                .orElse(null);

	        if (u == null) return null;

	        String token = generarTokenSeguro(32);

	        Date ahora = new Date();
	        Date expira = new Date(ahora.getTime() + (minutosValidez * 60L * 1000L));

	        em.getTransaction().begin();
	        u.setTokenRecuperacion(token);
	        u.setTokenExpira(expira);
	        em.merge(u);
	        em.getTransaction().commit();

	        return token;

	    } catch (Exception e) {
	        e.printStackTrace();
	        if (em != null && em.getTransaction().isActive()) em.getTransaction().rollback();
	        return null;
	    } finally {
	        if (em != null) em.close();
	        if (emf != null) emf.close();
	    }
	}
	
	public boolean resetPasswordConToken(String token, String nuevaPlain) {
	    EntityManagerFactory emf = null;
	    EntityManager em = null;

	    try {
	        emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
	        em = emf.createEntityManager();

	        String tokenLimpio = (token == null) ? null : token.trim();
	        if (tokenLimpio == null || tokenLimpio.isEmpty()) return false;

	        UsuarioTO u = em.createQuery(
	                "SELECT u FROM UsuarioTO u WHERE u.tokenRecuperacion = :t", UsuarioTO.class)
	                .setParameter("t", tokenLimpio)
	                .getResultList()
	                .stream()
	                .findFirst()
	                .orElse(null);

	        if (u == null) return false;

	        Date ahora = new Date();
	        if (u.getTokenExpira() == null || u.getTokenExpira().before(ahora)) {
	            return false;
	        }

	        String nuevoHash = BCrypt.hashpw(nuevaPlain, BCrypt.gensalt(10));

	        em.getTransaction().begin();
	        u.setPassword(nuevoHash);
	        u.setTokenRecuperacion(null);
	        u.setTokenExpira(null);
	        em.merge(u);
	        em.getTransaction().commit();

	        return true;

	    } catch (Exception e) {
	        e.printStackTrace();
	        if (em != null && em.getTransaction().isActive()) em.getTransaction().rollback();
	        return false;
	    } finally {
	        if (em != null) em.close();
	        if (emf != null) emf.close();
	    }
	}
	
	private String generarTokenSeguro(int bytes) {
	    java.security.SecureRandom sr = new java.security.SecureRandom();
	    byte[] b = new byte[bytes];
	    sr.nextBytes(b);
	    return java.util.Base64.getUrlEncoder().withoutPadding().encodeToString(b);
	}


	public List<UsuarioTO> getUsers() {
		EntityManagerFactory emf = null;
		EntityManager em = null;

		try {
			emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
			em = emf.createEntityManager();

			return em.createQuery("SELECT u FROM UsuarioTO u ORDER BY u.cedula", UsuarioTO.class).getResultList();

		} catch (Exception e) {
			e.printStackTrace();
			return new java.util.ArrayList<>();
		} finally {
			if (em != null)
				em.close();
			if (emf != null)
				emf.close();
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
	public List<UsuarioTO> getAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void update(UsuarioTO t) {
		// TODO Auto-generated method stub

	}

	@Override
	public void delete(UsuarioTO t) {
		// TODO Auto-generated method stub

	}
}
