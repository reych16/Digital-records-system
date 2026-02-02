package diocesis.servicio;

import diocesis.modelo.AsistenciaBrindadaTO;
import diocesis.modelo.FamiliarTO;
import diocesis.modelo.FichaRegistroTO;
import diocesis.modelo.ParroquiaTO;
import diocesis.modelo.SolicitanteTO;
import diocesis.modelo.TipoAsistenciaTO;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TestFichaCompleta {

    public static void main(String[] args) {

        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
            em = emf.createEntityManager();
            em.getTransaction().begin();

            // ---------------------------
            // 1) Crear FICHA (datos fijos)
            // ---------------------------
            FichaRegistroTO ficha = new FichaRegistroTO();
            ficha.setFichaNumero(5);

            ficha.setFechaInicio(toDate(LocalDate.now()));
            ficha.setFechaPrevistaConclusion(toDate(LocalDate.now().plusMonths(6)));

            // Prolongaciones (ejemplos, opcionales)
            ficha.setProlongacionesAyuda1(toDate(LocalDate.of(2026, 1, 1)));
            ficha.setProlongacionesAyuda2(toDate(LocalDate.of(2026, 2, 1)));
            ficha.setProlongacionesAyuda3(toDate(LocalDate.of(2026, 3, 1)));
            ficha.setProlongacionesAyuda4(toDate(LocalDate.of(2026, 4, 1)));
            ficha.setProlongacionesAyuda5(toDate(LocalDate.of(2026, 5, 1)));

            // Dirección y teléfonos
            ficha.setDireccion("Calle Principal 123");
            ficha.setTelefono1("8888-1111");
            ficha.setTelefono2("8888-2222");
            ficha.setTelefono3("8888-3333");
            ficha.setNombreEntrevistador("Pedro Ramírez");
            ficha.setObservaciones("Ficha completa con relaciones de prueba (hardcoded).");
            ficha.setConsentimientoFirmado(Boolean.TRUE);

            // ---------------------------
            // 2) Parroquia (OBLIGATORIA)
            // ---------------------------
            Integer parroquiaId = 1; // <-- Ajusta este ID a uno que exista en tu BD
            ParroquiaTO parroquia = em.find(ParroquiaTO.class, parroquiaId);
            if (parroquia == null) {
                throw new RuntimeException("❌ La parroquia con ID " + parroquiaId + " no existe.");
            }
            ficha.setParroquia(parroquia);

            // ---------------------------
            // 3) Solicitante
            // ---------------------------
            SolicitanteTO solicitante = new SolicitanteTO();
            solicitante.setIdentificacion(215528L);
            solicitante.setNombre1("Juan");
            solicitante.setApellido1("Pérez");
            solicitante.setTelefono1("8888-8888");
            solicitante.setEdad(35);
            solicitante.setPais("Costa Rica");

            solicitante.setFichaRegistro(ficha);
            ficha.setSolicitante(solicitante);

            // ---------------------------
            // 4) Familiares
            // ---------------------------
            List<FamiliarTO> familiares = new ArrayList<>();

            FamiliarTO fam1 = new FamiliarTO();
            fam1.setIdentificacion(1417558L);
            fam1.setNombre1("Ana");
            fam1.setApellido1("Gómez");
            fam1.setEdad(28);
            fam1.setRelacion("Hija");
            fam1.setSolicitante(solicitante);
            familiares.add(fam1);

            FamiliarTO fam2 = new FamiliarTO();
            fam2.setIdentificacion(3517558L);
            fam2.setNombre1("Luis");
            fam2.setApellido1("Gómez");
            fam2.setEdad(30);
            fam2.setRelacion("Hijo");
            fam2.setSolicitante(solicitante);
            familiares.add(fam2);

            solicitante.setFamiliares(familiares);

            // ---------------------------
            // 5) Asistencias
            // ---------------------------
            List<AsistenciaBrindadaTO> asistencias = new ArrayList<>();

            // Asistencia 1
            AsistenciaBrindadaTO a1 = new AsistenciaBrindadaTO();
            a1.setModalidad("Económica");
            a1.setFrecuencia("Mensual");
            a1.setDuracion("6 meses");
            a1.setValor("₡50,000");
            a1.setComentario("Apoyo temporal por desempleo");

            Integer tipoId1 = 1;
            TipoAsistenciaTO tipo1 = em.find(TipoAsistenciaTO.class, tipoId1);
            if (tipo1 != null) {
                a1.setTipoAsistencia(tipo1);
                a1.setFichaRegistro(ficha);
                asistencias.add(a1);
            } else {
                System.out.println("⚠️ TipoAsistencia id=" + tipoId1 + " no existe. Se omite a1.");
            }

            // Asistencia 2
            AsistenciaBrindadaTO a2 = new AsistenciaBrindadaTO();
            a2.setModalidad("Alimentos");
            a2.setFrecuencia("Semanal");
            a2.setDuracion("8 semanas");
            a2.setValor("Paquete básico");
            a2.setComentario("Entrega vía pastoral social");

            Integer tipoId2 = 2;
            TipoAsistenciaTO tipo2 = em.find(TipoAsistenciaTO.class, tipoId2);
            if (tipo2 != null) {
                a2.setTipoAsistencia(tipo2);
                a2.setFichaRegistro(ficha);
                asistencias.add(a2);
            } else {
                System.out.println("⚠️ TipoAsistencia id=" + tipoId2 + " no existe. Se omite a2.");
            }

            if (ficha.getAsistenciasBrindadas() == null) {
                ficha.setAsistenciasBrindadas(new ArrayList<>());
            }
            ficha.getAsistenciasBrindadas().addAll(asistencias);

            // ---------------------------
            // 6) Persistir todo
            // ---------------------------
            em.persist(ficha);

            em.getTransaction().commit();
            System.out.println("✅ Ficha completa guardada con parroquia, solicitante, familiares y asistencias.");

        } catch (Exception e) {

            e.printStackTrace();
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
                System.out.println("⚠️ Transacción revertida por error.");
            }

        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }

    // Helper para convertir LocalDate → java.util.Date
    private static Date toDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
}