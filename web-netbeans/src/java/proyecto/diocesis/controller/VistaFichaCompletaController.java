package proyecto.diocesis.controller;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import diocesis.modelo.AsistenciaBrindadaTO;
import diocesis.modelo.FamiliarTO;
import diocesis.modelo.SolicitanteTO;
import diocesis.modelo.ViviendaTO;

import diocesis.servicio.ServicioAsistenciaBrindada;
import diocesis.servicio.ServicioFamiliarDao;
import diocesis.servicio.ServicioSolicitanteDao;
import diocesis.servicio.ServicioViviendaDao;

@ManagedBean(name = "vistaFichaCompletaController")
@ViewScoped
public class VistaFichaCompletaController implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idFicha; // viene por f:viewParam
    private String mensaje;

    private SolicitanteTO solicitante;
    private List<FamiliarTO> familiares;
    private ViviendaTO vivienda;
    private List<AsistenciaBrindadaTO> asistencias;

    private boolean cargado;

    // Servicios
    private final ServicioSolicitanteDao servicioSolicitante = new ServicioSolicitanteDao();
    private final ServicioFamiliarDao servicioFamiliar = new ServicioFamiliarDao();
    private final ServicioViviendaDao servicioVivienda = new ServicioViviendaDao();
    private final ServicioAsistenciaBrindada servicioAsistencia = new ServicioAsistenciaBrindada();

    public VistaFichaCompletaController() {
        // por si la vista intenta renderizar antes de cargar()
        this.familiares = new ArrayList<>();
        this.asistencias = new ArrayList<>();
        this.cargado = false;
    }

    /** Se llama al entrar a la página */
    public void cargar() {
        mensaje = null;
        cargado = false;

        // limpiar estado previo
        solicitante = null;
        vivienda = null;
        familiares = new ArrayList<>();
        asistencias = new ArrayList<>();

        if (idFicha == null || idFicha <= 0) {
            mensaje = "No se recibió el id de la ficha.";
            return;
        }

        try {
            // 1) Solicitante por ficha
            solicitante = servicioSolicitante.buscarPorIdFichaRegistro(idFicha);

            if (solicitante == null) {
                mensaje = "No existe solicitante para la ficha " + idFicha;
                return;
            }

            // 2) Familiares por solicitante
            if (solicitante.getId() != null) {
                List<FamiliarTO> fam = servicioFamiliar.buscarFamiliaresPorIdSolicitante(solicitante.getId());
                familiares = (fam != null) ? fam : Collections.emptyList();
            }

            // 3) Vivienda por ficha
            vivienda = servicioVivienda.buscarViviendaPorIdFichaRegistro(idFicha);

            // 4) Asistencias por ficha (con tipo ya cargado)
            List<AsistenciaBrindadaTO> asis = servicioAsistencia.buscarPorIdFichaConTipo(idFicha);
            asistencias = (asis != null) ? asis : Collections.emptyList();

            // ✅ IMPORTANTE: marcar como cargado
            cargado = true;

        } catch (Exception e) {
            e.printStackTrace();
            mensaje = "Ocurrió un error cargando la ficha " + idFicha;
            cargado = false;
        }
    }

    // Getters/Setters
    public Long getIdFicha() { return idFicha; }
    public void setIdFicha(Long idFicha) { this.idFicha = idFicha; }

    public String getMensaje() { return mensaje; }

    public SolicitanteTO getSolicitante() { return solicitante; }
    public List<FamiliarTO> getFamiliares() { return familiares; }
    public ViviendaTO getVivienda() { return vivienda; }
    public List<AsistenciaBrindadaTO> getAsistencias() { return asistencias; }

    public boolean isCargado() { return cargado; }
}
