package proyecto.diocesis.controller;

import diocesis.modelo.*;
import diocesis.servicio.ServicioFichaRegistroDao;
import diocesis.servicio.ServicioParroquiaDao;
import diocesis.servicio.ServicioTipoAsistencia;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import proyecto.diocesis.dto.AsistenciaRow;

@ManagedBean(name = "FichaCompletaController")
@ViewScoped
public class FichaCompletaController implements Serializable {

    private static final long serialVersionUID = 1L;

    // =========================
    // Objetos principales
    // =========================
    private FichaRegistroTO fichaRegistro = new FichaRegistroTO();
    private SolicitanteTO solicitante = new SolicitanteTO();
    private ViviendaTO vivienda = new ViviendaTO();

    // =========================
    // Familiares
    // =========================
    private List<FamiliarTO> familiares = new ArrayList<>();
    private FamiliarTO familiarNuevo = new FamiliarTO();
    private boolean editandoFamiliar = false;

    // =========================
    // Parroquias
    // =========================
    private List<ParroquiaTO> parroquias;
    private ParroquiaTO parroquiaSeleccionada;
    private ServicioParroquiaDao parroquiaDao = new ServicioParroquiaDao();

    // =========================
    // Asistencias (tabla)
    // =========================
    private List<AsistenciaRow> asistenciasTable = new ArrayList<>();

    // =========================
    // Servicios
    // =========================
    private ServicioFichaRegistroDao servicioFicha = new ServicioFichaRegistroDao();

    // =========================
    // Modo Edición
    // =========================
    private Long idFicha; // viene por URL ?idFicha=123
    private boolean modoEdicion = false;

    // =========================
    // INIT
    // =========================
    @PostConstruct
    public void init() {

        // =========================
        // 1) Cargar parroquias
        // =========================
        parroquias = parroquiaDao.getAll();

        // =========================
        // 2) Cargar tipos de asistencia (tabla)
        // =========================
        ServicioTipoAsistencia tipoDao = new ServicioTipoAsistencia();
        List<TipoAsistenciaTO> tipos = tipoDao.getAll();

        asistenciasTable = new ArrayList<>();
        if (tipos != null) {
            for (TipoAsistenciaTO t : tipos) {
                asistenciasTable.add(new AsistenciaRow(t));
            }
        }

        // =========================
        // 3) Leer parámetro idFicha
        // =========================
        FacesContext ctx = FacesContext.getCurrentInstance();
        Map<String, String> params = ctx.getExternalContext().getRequestParameterMap();
        String param = params.get("idFicha");

        if (param != null && !param.trim().isEmpty()) {
            try {
                idFicha = Long.valueOf(param.trim());
            } catch (NumberFormatException e) {
                idFicha = null;
            }
        }

        // =========================
        // 4) Modo edición: cargar ficha
        // =========================
        if (idFicha != null) {
            modoEdicion = true;

            // 👉 CARGA PRINCIPAL (SIN asistenciasBrindadas)
            FichaRegistroTO fichaBD = servicioFicha.findByIdCompleta(idFicha);

            if (fichaBD == null) {
                modoEdicion = false;
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR,
                                "No se encontró la ficha", "ID: " + idFicha));
                return;
            }

            // =========================
            // 5) Asignar objetos base
            // =========================
            this.fichaRegistro = fichaBD;
            this.parroquiaSeleccionada = fichaBD.getParroquia();

            // Vivienda
            this.vivienda = (fichaBD.getVivienda() != null)
                    ? fichaBD.getVivienda()
                    : new ViviendaTO();

            // =========================
            // 6) Solicitante + familiares
            // =========================
            if (fichaBD.getSolicitante() != null) {
                this.solicitante = fichaBD.getSolicitante();

                if (this.solicitante.getFamiliares() == null) {
                    this.solicitante.setFamiliares(new ArrayList<>());
                }

                this.familiares = this.solicitante.getFamiliares();

            } else {
                this.solicitante = new SolicitanteTO();
                this.familiares = new ArrayList<>();
                this.solicitante.setFamiliares(this.familiares);
            }

            // =========================
            // 7) Cargar asistencias EN QUERY SEPARADO (CLAVE)
            // =========================
            List<AsistenciaBrindadaTO> asistenciasBD
                    = servicioFicha.obtenerAsistenciasPorFicha(idFicha);

            if (asistenciasBD != null) {
                for (AsistenciaBrindadaTO a : asistenciasBD) {
                    if (a.getTipoAsistencia() == null) {
                        continue;
                    }

                    for (AsistenciaRow row : asistenciasTable) {
                        if (row.getTipoAsistencia() != null
                                && row.getTipoAsistencia().getId()
                                        .equals(a.getTipoAsistencia().getId())) {

                            row.setSeleccionada(true);
                            row.setAsistencia(a);
                        }
                    }
                }
            }

        } else {
            // =========================
            // Modo crear
            // =========================
            modoEdicion = false;
        }
    }

    // =========================
    // Combos vivienda
    // =========================
    public TipoVivienda[] getTiposVivienda() { return TipoVivienda.values(); }
    public TipoTenencia[] getTiposTenencia() { return TipoTenencia.values(); }
    public TipoCondicionVivienda[] getCondicionesVivienda() { return TipoCondicionVivienda.values(); }

    // =========================
    // Familiares
    // =========================
    public void agregarFamiliar() {
        if (editandoFamiliar) {
            return;
        }

        // Validación mínima
        if (familiarNuevo == null) {
            familiarNuevo = new FamiliarTO();
        }

        if (familiarNuevo.getIdentificacion() <= 0) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Debe ingresar la identificación del familiar", null));
            return;
        }

        // Evitar duplicados en la lista (antes de llegar a BD)
        for (FamiliarTO f : familiares) {
            if (f.getIdentificacion() == familiarNuevo.getIdentificacion()) {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR,
                                "Ya existe un familiar con esa identificación", null));
                return;
            }
        }

        familiarNuevo.setSolicitante(solicitante);
        familiares.add(familiarNuevo);
        familiarNuevo = new FamiliarTO();
    }


    public void eliminarFamiliar(FamiliarTO fam) {
        familiares.remove(fam);
    }

    public void editarFamiliar(FamiliarTO fam) {
        this.familiarNuevo = fam;       // carga el mismo objeto
        this.editandoFamiliar = true;
    }

    public void guardarCambiosFamiliar() {
        // como es el mismo objeto, ya quedó editado
        this.editandoFamiliar = false;
        this.familiarNuevo = new FamiliarTO();
    }

    public void cancelarEdicionFamiliar() {
        // ojo: esto NO revierte cambios si ya los digitaste
        // solo sale del modo edición
        this.editandoFamiliar = false;
        this.familiarNuevo = new FamiliarTO();
    }

    // =========================
    // Guardar ficha (crear o editar)
    // =========================
    public void guardarFichaCompleta() {
        try {
            // 1) parroquia
            if (parroquiaSeleccionada != null) {
                fichaRegistro.setParroquia(parroquiaSeleccionada);
            }

            // 2) consentimiento default (por si tu DB es NOT NULL)
            if (fichaRegistro.getConsentimientoFirmado() == null) {
                fichaRegistro.setConsentimientoFirmado(Boolean.FALSE);
            }

            // 3) vivienda
            if (vivienda != null) {
                fichaRegistro.setVivienda(vivienda);
                vivienda.setFichaRegistro(fichaRegistro);
            }

            // 4) solicitante + familiares
            if (solicitante != null) {
                fichaRegistro.setSolicitante(solicitante);
                solicitante.setFichaRegistro(fichaRegistro);

                solicitante.setFamiliares(familiares);
                if (familiares != null) {
                    for (FamiliarTO fam : familiares) {
                        fam.setSolicitante(solicitante);
                    }
                }
            }

            // 5) asistencias seleccionadas
            List<AsistenciaBrindadaTO> asistencias = new ArrayList<>();
            if (asistenciasTable != null) {
                for (AsistenciaRow row : asistenciasTable) {
                    if (row.isSeleccionada()) {
                        AsistenciaBrindadaTO a = row.getAsistencia();
                        a.setTipoAsistencia(row.getTipoAsistencia());
                        a.setFichaRegistro(fichaRegistro);
                        asistencias.add(a);
                    }
                }
            }
            fichaRegistro.setAsistenciasBrindadas(asistencias);

            // ✅ Crear vs editar
            if (fichaRegistro.getId() == null) {
                // NUEVA
                servicioFicha.saveFichaCompleta(
                        fichaRegistro,
                        vivienda,
                        solicitante,
                        familiares,
                        asistencias,
                        parroquiaSeleccionada != null ? parroquiaSeleccionada.getId() : null
                );

                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_INFO,
                                "Ficha creada", "Se guardó correctamente."));

                limpiarFormulario();
                modoEdicion = false;
                idFicha = null;

            } else {
                // EDITAR
                servicioFicha.update(fichaRegistro);

                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_INFO,
                                "Cambios guardados", "La ficha se actualizó correctamente."));

                modoEdicion = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error al guardar",
                            e.getCause() != null ? e.getCause().getMessage() : e.getMessage()));
        }
    }

    // =========================
    // Limpiar formulario (modo crear)
    // =========================
    public void limpiarFormulario() {
        fichaRegistro = new FichaRegistroTO();
        solicitante = new SolicitanteTO();
        vivienda = new ViviendaTO();

        familiares = new ArrayList<>();
        familiarNuevo = new FamiliarTO();
        editandoFamiliar = false;

        parroquiaSeleccionada = null;

        if (asistenciasTable != null) {
            for (AsistenciaRow row : asistenciasTable) {
                row.setSeleccionada(false);
                row.setAsistencia(new AsistenciaBrindadaTO());
            }
        }
    }

    // =========================
    // Getters / Setters
    // =========================
    public FichaRegistroTO getFichaRegistro() { return fichaRegistro; }
    public SolicitanteTO getSolicitante() { return solicitante; }
    public ViviendaTO getVivienda() { return vivienda; }

    public List<FamiliarTO> getFamiliares() { return familiares; }
    public FamiliarTO getFamiliarNuevo() { return familiarNuevo; }
    public void setFamiliarNuevo(FamiliarTO familiarNuevo) { this.familiarNuevo = familiarNuevo; }

    public List<ParroquiaTO> getParroquias() { return parroquias; }
    public ParroquiaTO getParroquiaSeleccionada() { return parroquiaSeleccionada; }
    public void setParroquiaSeleccionada(ParroquiaTO parroquiaSeleccionada) { this.parroquiaSeleccionada = parroquiaSeleccionada; }

    public List<AsistenciaRow> getAsistenciasTable() { return asistenciasTable; }

    public Long getIdFicha() { return idFicha; }
    public void setIdFicha(Long idFicha) { this.idFicha = idFicha; }

    public boolean isModoEdicion() { return modoEdicion; }

    public boolean isEditandoFamiliar() { return editandoFamiliar; }
}
