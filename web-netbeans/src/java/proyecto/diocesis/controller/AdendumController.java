package proyecto.diocesis.controller;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import diocesis.modelo.FichaRegistroTO;
import diocesis.modelo.GastoSaludTO;
import diocesis.modelo.GastoTO;
import diocesis.modelo.GastoViviendaTO;
import diocesis.modelo.ObservacionesEntrevistaTO;
import diocesis.modelo.OtroGastoTO;
import diocesis.modelo.RecomendacionEntrevistaTO;
import diocesis.modelo.ServicioPublicoTO;
import diocesis.modelo.TipoGastoSalud;
import diocesis.modelo.TipoGastoVivienda;
import diocesis.modelo.TipoServicioPublico;
import diocesis.servicio.ServicioFichaRegistroDao;
import diocesis.servicio.ServicioGastoDAO;

/**
 *
 * @author sques
 */
@ManagedBean(name = "adendumController")
@ViewScoped
public class AdendumController implements Serializable {

    private GastoTO gastoTo = new GastoTO() {
    };
    private GastoSaludTO gastoSaludTo = new GastoSaludTO();
    private GastoViviendaTO gastoViviendaTO = new GastoViviendaTO();
    private ServicioPublicoTO servicioPublicoTO = new ServicioPublicoTO();
    private OtroGastoTO otroGastoTO = new OtroGastoTO();
    private ObservacionesEntrevistaTO observacionesTO = new ObservacionesEntrevistaTO();
    private RecomendacionEntrevistaTO recomendacionTO = new RecomendacionEntrevistaTO();
    private ServicioGastoDAO servicioGastoDAO = new ServicioGastoDAO();
    private ServicioFichaRegistroDao servicioFicha = new ServicioFichaRegistroDao();
    private ServicioGastoDAO.RegistroEntrevistaDAO regDao = servicioGastoDAO.new RegistroEntrevistaDAO();
    private List<GastoSaludTO> listaGastosSalud = new ArrayList<>();
    private List<GastoViviendaTO> listaGastosVivienda = new ArrayList<>();
    private List<ServicioPublicoTO> listaServiciosPublicos = new ArrayList<>();
    private List<OtroGastoTO> listaOtrosGastos = new ArrayList<>();
    private List<ObservacionesEntrevistaTO> listaObservaciones = new ArrayList<>();
    private List<RecomendacionEntrevistaTO> listaRecomendaciones = new ArrayList<>();

    private String tipoGasto;
    private double monto;
    private Date fecha;
    private int numeroExpediente;
    private String observacion;
    private String detalleGasto;
    private String detalleOtro;

    private TipoServicioPublico serviciosPublicos1;
    private TipoGastoVivienda gastosVivienda1;
    private TipoGastoSalud gastosSalud1;

    private List<GastoTO> listaGastos = new ArrayList<>();

    private FichaRegistroTO fichaSeleccionada;
    private boolean expedienteValido = false;
    private FichaRegistroTO fichaEncontrada;

    private boolean modoEdicion = false;
    private int expedienteOriginal = 0;

    private Long idFicha;

    // ==============================
    // ✅ AGREGADO: variables para edición
    // ==============================
    private GastoTO gastoEditando = null;
    private ObservacionesEntrevistaTO obsEditando = null;

    @PostConstruct
    public void init() {
        listaRecomendaciones = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            listaRecomendaciones.add(new RecomendacionEntrevistaTO());
        }
    }

    // ==============================
    // ✅ MODIFICADO (mínimo): si edita, reemplaza
    // ==============================
    public void guardarGasto() {

        // Si estoy editando, elimino el anterior y lo vuelvo a crear (simple y seguro)
        if (gastoEditando != null) {
            listaGastos.remove(gastoEditando);
            gastoEditando = null;
        }

        FichaRegistroTO ficha = new FichaRegistroTO();
        ficha.setFichaNumero(numeroExpediente);

        GastoTO nuevoGasto = null;

        switch (tipoGasto) {
            case "Servicios Públicos":
                ServicioPublicoTO sp = new ServicioPublicoTO();
                sp.setTipo(TipoServicioPublico.valueOf(detalleGasto));
                nuevoGasto = sp;
                break;

            case "Gasto de Vivienda":
                GastoViviendaTO gv = new GastoViviendaTO();
                gv.setTipo(TipoGastoVivienda.valueOf(detalleGasto));
                nuevoGasto = gv;
                break;

            case "Gasto de Salud":
                GastoSaludTO gs = new GastoSaludTO();
                gs.setTipo(TipoGastoSalud.valueOf(detalleGasto));
                nuevoGasto = gs;
                break;

            case "Otros Gastos":
                OtroGastoTO og = new OtroGastoTO();
                og.setDescripcionLibre(detalleOtro);
                nuevoGasto = og;
                break;
        }

        if (nuevoGasto != null) {
            nuevoGasto.setFecha(fecha);
            nuevoGasto.setMonto(monto);
            nuevoGasto.setFicha(ficha);
            listaGastos.add(nuevoGasto);
        }

        limpiarGasto();
    }

    public void cargarAdendum() {

        if (numeroExpediente <= 0) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_WARN,
                            "Debe indicar un expediente válido", ""));
            return;
        }

        try {
            // ============================
            // 1) Cargar desde BD
            // ============================
            List<GastoTO> gastosBD = regDao.obtenerGastosPorExpediente(numeroExpediente);
            List<ObservacionesEntrevistaTO> obsBD = regDao.obtenerObservacionesPorExpediente(numeroExpediente);
            List<RecomendacionEntrevistaTO> recsBD = regDao.obtenerRecomendacionesPorExpediente(numeroExpediente);

            // ============================
            // 2) Setear listas al controller (evitar null)
            // ============================
            this.listaGastos = (gastosBD != null) ? gastosBD : new ArrayList<>();
            this.listaObservaciones = (obsBD != null) ? obsBD : new ArrayList<>();

            // Recomendaciones: traer las de BD y completar hasta 3 filas para UI
            this.listaRecomendaciones = new ArrayList<>();

            if (recsBD != null && !recsBD.isEmpty()) {
                this.listaRecomendaciones.addAll(recsBD);
            }

            while (this.listaRecomendaciones.size() < 3) {
                this.listaRecomendaciones.add(new RecomendacionEntrevistaTO());
            }

            // ============================
            // 3) ✅ MARCAR MODO EDICIÓN
            // ============================
            boolean tieneAlgo
                    = (this.listaGastos != null && !this.listaGastos.isEmpty())
                    || (this.listaObservaciones != null && !this.listaObservaciones.isEmpty())
                    || (recsBD != null && !recsBD.isEmpty());

            this.modoEdicion = tieneAlgo;
            this.expedienteOriginal = this.numeroExpediente;

            // mantener el expediente validado
            this.expedienteValido = true;

        } catch (Exception e) {
            e.printStackTrace();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error cargando adendum", "Revisá consola"));
        }
    }

    public void limpiarGasto() {
        tipoGasto = null;
        monto = 0;
        fecha = null;
        detalleGasto = null;
        detalleOtro = null;
    }

    private void limpiarFormulario() {

        // Campos principales
        numeroExpediente = 0;

        // Observaciones
        listaObservaciones = new ArrayList<>();

        // Recomendaciones: regeneramos las 3 filas vacías
        listaRecomendaciones = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            listaRecomendaciones.add(new RecomendacionEntrevistaTO());
        }

        // Gastos
        tipoGasto = null;
        monto = 0;
        fecha = null;
        detalleGasto = null;
        detalleOtro = null;
        listaGastos = new ArrayList<>();
    }

    // ==============================
    // ✅ MODIFICADO (mínimo): si edita obs, actualiza
    // ==============================
    public void agregarObservacion() {

        // EDITAR
        if (obsEditando != null) {
            obsEditando.setObservaciones(observacion);
            obsEditando = null;
            observacion = null;
            return;
        }

        // AGREGAR
        FichaRegistroTO ficha = new FichaRegistroTO();
        ficha.setFichaNumero(numeroExpediente);

        ObservacionesEntrevistaTO obs = new ObservacionesEntrevistaTO();
        obs.setObservaciones(observacion);
        obs.setFichaRegistro(ficha);

        listaObservaciones.add(obs);

        observacion = null;
    }

    public void agregarRecomendacion() {
        listaRecomendaciones.add(recomendacionTO);
        recomendacionTO = new RecomendacionEntrevistaTO();
    }

    public void guardarRecomendaciones() {

        FichaRegistroTO ficha = new FichaRegistroTO();
        ficha.setFichaNumero(numeroExpediente);

        for (RecomendacionEntrevistaTO rec : listaRecomendaciones) {
            rec.setFichaRegistro(ficha);
        }
    }

    private boolean isRecomendacionLlena(RecomendacionEntrevistaTO rec) {
        return rec.getRecomendada() != null && rec.getFecha() != null;
    }

    public void guardarTodo() {

        // 0) Validación rápida
        if (numeroExpediente <= 0) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Debes indicar un número de expediente válido.", ""));
            return;
        }

        // 1) Filtrar recomendaciones válidas y contar las "llenas"
        List<RecomendacionEntrevistaTO> recomendacionesValidas = new ArrayList<>();
        int llenas = 0;

        for (RecomendacionEntrevistaTO rec : listaRecomendaciones) {

            // Si está totalmente vacía, se ignora
            if (rec.getRecomendada() == null && rec.getFecha() == null) {
                continue;
            }

            // Asignar la ficha por número de expediente
            FichaRegistroTO ficha = new FichaRegistroTO();
            ficha.setFichaNumero(numeroExpediente);
            rec.setFichaRegistro(ficha);

            recomendacionesValidas.add(rec);

            // Cuenta como "llena" si tiene ambos: Sí/No y Fecha
            if (rec.getRecomendada() != null && rec.getFecha() != null) {
                llenas++;
            }
        }

        // Exigir al menos 1 recomendación "llena"
        if (llenas == 0) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Debes completar al menos una recomendación con Sí/No y Fecha.", ""));
            return;
        }

        try {
            // Antes de guardar, borrar lo anterior para NO duplicar
            regDao.eliminarTodoPorExpediente(numeroExpediente);

            // Guardar todo (en una transacción)
            regDao.saveAllEnUnaTransaccion(
                    numeroExpediente,
                    listaObservaciones,
                    recomendacionesValidas,
                    listaGastos
            );

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,
                            "Datos guardados correctamente", ""));

            limpiarFormulario();

        } catch (Exception e) {
            e.printStackTrace();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error guardando el Adendum. Revisa el log.", ""));
        }
    }

    public void validarExpediente() {

        expedienteValido = false;
        fichaEncontrada = null;

        try {
            fichaEncontrada = servicioFicha.findByNumero(numeroExpediente);

            if (fichaEncontrada == null) {
                FacesContext.getCurrentInstance().addMessage("form:expediente",
                        new FacesMessage(FacesMessage.SEVERITY_ERROR,
                                "❌ Expediente no existe", ""));
                return;
            }

            expedienteValido = true;

            FacesContext.getCurrentInstance().addMessage("form:expediente",
                    new FacesMessage(FacesMessage.SEVERITY_INFO,
                            "✔️ Expediente válido", ""));

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage("form:expediente",
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "❌ Error consultando el expediente", ""));
        }
    }

    public void guardarCambios() {

        // 1) Re-armar recomendaciones válidas (igual que ya lo hacías)
        List<RecomendacionEntrevistaTO> recomendacionesValidas = new ArrayList<>();
        int llenas = 0;

        for (RecomendacionEntrevistaTO rec : listaRecomendaciones) {

            if (rec.getRecomendada() == null && rec.getFecha() == null) {
                continue;
            }

            // Creamos NUEVO objeto (para evitar detached)
            RecomendacionEntrevistaTO recNuevo = new RecomendacionEntrevistaTO();
            recNuevo.setRecomendada(rec.getRecomendada());
            recNuevo.setFecha(rec.getFecha());

            FichaRegistroTO ficha = new FichaRegistroTO();
            ficha.setFichaNumero(numeroExpediente);
            recNuevo.setFichaRegistro(ficha);

            recomendacionesValidas.add(recNuevo);

            if (recNuevo.getRecomendada() != null && recNuevo.getFecha() != null) {
                llenas++;
            }
        }

        if (llenas == 0) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Debes completar al menos una recomendación con Sí/No y Fecha.", ""));
            return;
        }

        // 2) ✅ Crear lista NUEVA de observaciones (sin IDs)
        List<ObservacionesEntrevistaTO> obsLimpias = new ArrayList<>();
        if (listaObservaciones != null) {
            for (ObservacionesEntrevistaTO obs : listaObservaciones) {
                if (obs == null) {
                    continue;
                }

                ObservacionesEntrevistaTO obsNuevo = new ObservacionesEntrevistaTO();
                obsNuevo.setObservaciones(obs.getObservaciones());

                FichaRegistroTO ficha = new FichaRegistroTO();
                ficha.setFichaNumero(numeroExpediente);
                obsNuevo.setFichaRegistro(ficha);

                obsLimpias.add(obsNuevo);
            }
        }

        // 3) ✅ Crear lista NUEVA de gastos (sin IDs)
        List<GastoTO> gastosLimpios = new ArrayList<>();
        if (listaGastos != null) {
            for (GastoTO g : listaGastos) {
                if (g == null) {
                    continue;
                }

                GastoTO nuevoGasto = null;

                if (g instanceof ServicioPublicoTO) {
                    ServicioPublicoTO spOld = (ServicioPublicoTO) g;
                    ServicioPublicoTO spNew = new ServicioPublicoTO();
                    spNew.setTipo(spOld.getTipo());
                    nuevoGasto = spNew;

                } else if (g instanceof GastoViviendaTO) {
                    GastoViviendaTO gvOld = (GastoViviendaTO) g;
                    GastoViviendaTO gvNew = new GastoViviendaTO();
                    gvNew.setTipo(gvOld.getTipo());
                    nuevoGasto = gvNew;

                } else if (g instanceof GastoSaludTO) {
                    GastoSaludTO gsOld = (GastoSaludTO) g;
                    GastoSaludTO gsNew = new GastoSaludTO();
                    gsNew.setTipo(gsOld.getTipo());
                    nuevoGasto = gsNew;

                } else if (g instanceof OtroGastoTO) {
                    OtroGastoTO ogOld = (OtroGastoTO) g;
                    OtroGastoTO ogNew = new OtroGastoTO();
                    ogNew.setDescripcionLibre(ogOld.getDescripcionLibre());
                    nuevoGasto = ogNew;
                }

                if (nuevoGasto != null) {
                    nuevoGasto.setFecha(g.getFecha());
                    nuevoGasto.setMonto(g.getMonto());

                    FichaRegistroTO ficha = new FichaRegistroTO();
                    ficha.setFichaNumero(numeroExpediente);
                    nuevoGasto.setFicha(ficha);

                    gastosLimpios.add(nuevoGasto);
                }
            }
        }

        try {
            // 4) Borrar lo anterior del expediente original
            regDao.eliminarTodoPorExpediente(expedienteOriginal);

            // 5) Guardar lo actual con OBJETOS NUEVOS (sin detached)
            regDao.saveAllEnUnaTransaccion(
                    numeroExpediente,
                    obsLimpias,
                    recomendacionesValidas,
                    gastosLimpios
            );

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,
                            "Cambios guardados correctamente", ""));

            // ✅ mantener modo edición
            modoEdicion = true;
            expedienteOriginal = numeroExpediente;

            // ✅ refrescar listas en pantalla desde BD (para ver exactamente lo guardado)
            cargarAdendum();

        } catch (Exception e) {
            e.printStackTrace();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error guardando cambios", "Revisá el log"));
        }
    }

    public void cargarPorIdFicha() {
        try {
            if (idFicha == null) {
                return;
            }

            FichaRegistroTO ficha = servicioFicha.findById(idFicha);

            if (ficha == null) {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR,
                                "No se encontró la ficha", "ID: " + idFicha));
                return;
            }

            this.numeroExpediente = ficha.getFichaNumero();
            this.expedienteValido = true;

            cargarAdendum();

        } catch (Exception e) {
            e.printStackTrace();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error cargando el adendum", "Revisá consola"));
        }
    }

    // ==========================================================
    // ✅ AGREGADO: Cancelar cambios (recarga desde BD)
    // ==========================================================
    public void cancelarCambios() {
        // volver al expediente original
        this.numeroExpediente = this.expedienteOriginal;
        this.expedienteValido = true;

        // limpiar estados de edición en memoria
        this.gastoEditando = null;
        this.obsEditando = null;
        this.observacion = null;
        limpiarGasto();

        // recargar desde BD
        cargarAdendum();

        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Cambios cancelados.", ""));
    }

    // ==========================================================
    // ✅ AGREGADO: Editar/Eliminar Gastos y Observaciones
    // ==========================================================
    public void prepararEdicionGasto(GastoTO gasto) {
        this.gastoEditando = gasto;

        // Cargar campos del diálogo
        this.fecha = gasto.getFecha();
        this.monto = gasto.getMonto();

        if (gasto instanceof ServicioPublicoTO) {
            this.tipoGasto = "Servicios Públicos";
            ServicioPublicoTO sp = (ServicioPublicoTO) gasto;
            this.detalleGasto = (sp.getTipo() != null) ? sp.getTipo().name() : null;
            this.detalleOtro = null;

        } else if (gasto instanceof GastoViviendaTO) {
            this.tipoGasto = "Gasto de Vivienda";
            GastoViviendaTO gv = (GastoViviendaTO) gasto;
            this.detalleGasto = (gv.getTipo() != null) ? gv.getTipo().name() : null;
            this.detalleOtro = null;

        } else if (gasto instanceof GastoSaludTO) {
            this.tipoGasto = "Gasto de Salud";
            GastoSaludTO gs = (GastoSaludTO) gasto;
            this.detalleGasto = (gs.getTipo() != null) ? gs.getTipo().name() : null;
            this.detalleOtro = null;

        } else if (gasto instanceof OtroGastoTO) {
            this.tipoGasto = "Otros Gastos";
            OtroGastoTO og = (OtroGastoTO) gasto;
            this.detalleOtro = og.getDescripcionLibre();
            this.detalleGasto = null;
        }
    }

    public void eliminarGasto(GastoTO gasto) {
        if (listaGastos != null) {
            listaGastos.remove(gasto);
        }
    }

    public void prepararEdicionObs(ObservacionesEntrevistaTO obs) {
        this.obsEditando = obs;
        this.observacion = obs.getObservaciones();
    }

    public void eliminarObservacion(ObservacionesEntrevistaTO obs) {
        if (listaObservaciones != null) {
            listaObservaciones.remove(obs);
        }
    }

    // ==============================
    // GETTERS / SETTERS (igual que tenías)
    // ==============================
    public GastoTO getGastoTo() {
        return gastoTo;
    }

    public void setGastoTo(GastoTO gastoTo) {
        this.gastoTo = gastoTo;
    }

    public GastoSaludTO getGastoSaludTo() {
        return gastoSaludTo;
    }

    public void setGastoSaludTo(GastoSaludTO gastoSaludTo) {
        this.gastoSaludTo = gastoSaludTo;
    }

    public GastoViviendaTO getGastoViviendaTO() {
        return gastoViviendaTO;
    }

    public void setGastoViviendaTO(GastoViviendaTO gastoViviendaTO) {
        this.gastoViviendaTO = gastoViviendaTO;
    }

    public ServicioPublicoTO getServicioPublicoTO() {
        return servicioPublicoTO;
    }

    public void setServicioPublicoTO(ServicioPublicoTO servicioPublicoTO) {
        this.servicioPublicoTO = servicioPublicoTO;
    }

    public OtroGastoTO getOtroGastoTO() {
        return otroGastoTO;
    }

    public void setOtroGastoTO(OtroGastoTO otroGastoTO) {
        this.otroGastoTO = otroGastoTO;
    }

    public ObservacionesEntrevistaTO getObservacionesTO() {
        return observacionesTO;
    }

    public void setObservacionesTO(ObservacionesEntrevistaTO observacionesTO) {
        this.observacionesTO = observacionesTO;
    }

    public RecomendacionEntrevistaTO getRecomendacionTO() {
        return recomendacionTO;
    }

    public void setRecomendacionTO(RecomendacionEntrevistaTO recomendacionTO) {
        this.recomendacionTO = recomendacionTO;
    }

    public List<GastoTO> getListaGastos() {
        return listaGastos;
    }

    public void setListaGastos(List<GastoTO> listaGastos) {
        this.listaGastos = listaGastos;
    }

    public List<GastoSaludTO> getListaGastosSalud() {
        return listaGastosSalud;
    }

    public void setListaGastosSalud(List<GastoSaludTO> listaGastosSalud) {
        this.listaGastosSalud = listaGastosSalud;
    }

    public List<GastoViviendaTO> getListaGastosVivienda() {
        return listaGastosVivienda;
    }

    public void setListaGastosVivienda(List<GastoViviendaTO> listaGastosVivienda) {
        this.listaGastosVivienda = listaGastosVivienda;
    }

    public List<ServicioPublicoTO> getListaServiciosPublicos() {
        return listaServiciosPublicos;
    }

    public void setListaServiciosPublicos(List<ServicioPublicoTO> listaServiciosPublicos) {
        this.listaServiciosPublicos = listaServiciosPublicos;
    }

    public List<OtroGastoTO> getListaOtrosGastos() {
        return listaOtrosGastos;
    }

    public void setListaOtrosGastos(List<OtroGastoTO> listaOtrosGastos) {
        this.listaOtrosGastos = listaOtrosGastos;
    }

    public List<ObservacionesEntrevistaTO> getListaObservaciones() {
        return listaObservaciones;
    }

    public void setListaObservaciones(List<ObservacionesEntrevistaTO> listaObservaciones) {
        this.listaObservaciones = listaObservaciones;
    }

    public List<RecomendacionEntrevistaTO> getListaRecomendaciones() {
        return listaRecomendaciones;
    }

    public void setListaRecomendaciones(List<RecomendacionEntrevistaTO> listaRecomendaciones) {
        this.listaRecomendaciones = listaRecomendaciones;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getTipoGasto() {
        return tipoGasto;
    }

    public void setTipoGasto(String tipoGasto) {
        this.tipoGasto = tipoGasto;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public int getNumeroExpediente() {
        return numeroExpediente;
    }

    public void setNumeroExpediente(int numeroExpediente) {
        this.numeroExpediente = numeroExpediente;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public TipoServicioPublico[] getServiciosPublicos() {
        return TipoServicioPublico.values();
    }

    public TipoGastoVivienda[] getGastosVivienda() {
        return TipoGastoVivienda.values();
    }

    public TipoGastoSalud[] getGastosSalud() {
        return TipoGastoSalud.values();
    }

    public String getDetalleGasto() {
        return detalleGasto;
    }

    public void setDetalleGasto(String detalleGasto) {
        this.detalleGasto = detalleGasto;
    }

    public String getDetalleOtro() {
        return detalleOtro;
    }

    public void setDetalleOtro(String detalleOtro) {
        this.detalleOtro = detalleOtro;
    }

    public TipoServicioPublico getServiciosPublicos1() {
        return serviciosPublicos1;
    }

    public void setServiciosPublicos1(TipoServicioPublico serviciosPublicos) {
        this.serviciosPublicos1 = serviciosPublicos;
    }

    public TipoGastoVivienda getGastosVivienda1() {
        return gastosVivienda1;
    }

    public void setGastosVivienda1(TipoGastoVivienda gastosVivienda1) {
        this.gastosVivienda1 = gastosVivienda1;
    }

    public TipoGastoSalud getGastosSalud1() {
        return gastosSalud1;
    }

    public void setGastosSalud1(TipoGastoSalud gastosSalud1) {
        this.gastosSalud1 = gastosSalud1;
    }

    public ServicioGastoDAO getServicioGastoDAO() {
        return servicioGastoDAO;
    }

    public void setServicioGastoDAO(ServicioGastoDAO servicioGastoDAO) {
        this.servicioGastoDAO = servicioGastoDAO;
    }

    public ServicioGastoDAO.RegistroEntrevistaDAO getRegDao() {
        return regDao;
    }

    public void setRegDao(ServicioGastoDAO.RegistroEntrevistaDAO regDao) {
        this.regDao = regDao;
    }

    public FichaRegistroTO getFichaSeleccionada() {
        return fichaSeleccionada;
    }

    public void setFichaSeleccionada(FichaRegistroTO fichaSeleccionada) {
        this.fichaSeleccionada = fichaSeleccionada;
    }

    public boolean isExpedienteValido() {
        return expedienteValido;
    }

    public void setExpedienteValido(boolean expedienteValido) {
        this.expedienteValido = expedienteValido;
    }

    public FichaRegistroTO getFichaEncontrada() {
        return fichaEncontrada;
    }

    public void setFichaEncontrada(FichaRegistroTO fichaEncontrada) {
        this.fichaEncontrada = fichaEncontrada;
    }

    public Long getIdFicha() {
        return idFicha;
    }

    public void setIdFicha(Long idFicha) {
        this.idFicha = idFicha;
    }

    public boolean isModoEdicion() {
        return modoEdicion;
    }

    public int getExpedienteOriginal() {
        return expedienteOriginal;
    }

    public String obtenerTipo(GastoTO gasto) {
        if (gasto instanceof GastoViviendaTO) {
            return "Vivienda";
        }
        if (gasto instanceof GastoSaludTO) {
            return "Salud";
        }
        if (gasto instanceof ServicioPublicoTO) {
            return "Servicio Público";
        }
        if (gasto instanceof OtroGastoTO) {
            return "Otro";
        }
        return "Desconocido";
    }

    public String obtenerDetalle(GastoTO gasto) {

        if (gasto instanceof ServicioPublicoTO) {
            ServicioPublicoTO sp = (ServicioPublicoTO) gasto;
            return sp.getTipo() != null ? sp.getTipo().toString() : "-";
        }

        if (gasto instanceof GastoViviendaTO) {
            GastoViviendaTO gv = (GastoViviendaTO) gasto;
            return gv.getTipo() != null ? gv.getTipo().toString() : "-";
        }

        if (gasto instanceof GastoSaludTO) {
            GastoSaludTO gs = (GastoSaludTO) gasto;
            return gs.getTipo() != null ? gs.getTipo().toString() : "-";
        }

        if (gasto instanceof OtroGastoTO) {
            OtroGastoTO og = (OtroGastoTO) gasto;
            return og.getDescripcionLibre() != null ? og.getDescripcionLibre() : "-";
        }

        return "-";
    }

    // ==============================
    // getters para estados internos
    // ==============================
    public GastoTO getGastoEditando() {
        return gastoEditando;
    }

    public ObservacionesEntrevistaTO getObsEditando() {
        return obsEditando;
    }
}