package proyecto.diocesis.controller;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import diocesis.modelo.EventosTO;
import diocesis.modelo.ParroquiaTO;
import diocesis.servicio.ServicioEventosDao;
import diocesis.servicio.ServicioParroquiaDao;

@ManagedBean(name = "eventoController")
@ViewScoped
public class EventoController implements Serializable {

    private static final long serialVersionUID = 1L;

    // ====== CAMPOS DEL FORMULARIO (CREAR EVENTO) ======
    private String nombreEvento;
    private String lugarEvento;
    private String descripcion;
    private Date fechaEvento;
    

    // ====== PARROQUIAS ======
    private List<ParroquiaTO> parroquias;
    private ParroquiaTO parroquiaSeleccionada;

    // ====== LISTADO DE EVENTOS ======
    private List<EventosTO> listaEventos;

    // ====== SERVICIOS ======
    private ServicioParroquiaDao servicioParroquia;
    private ServicioEventosDao servicioEvento;

    // ====== CONSTRUCTOR ======
    public EventoController() {
        servicioParroquia = new ServicioParroquiaDao();
        servicioEvento = new ServicioEventosDao();
    }

    // ====== INICIALIZACIÓN ======
    @PostConstruct
    public void init() {
        System.out.println(">>> EventoController.init()");

        // Cargar parroquias para el combo (pantalla crearEvento.xhtml)
        parroquias = servicioParroquia.getAll();

        // Cargar eventos para el listado
        cargarEventos();
    }

    // ==============================
    //   LISTADO: CARGAR TODOS
    // ==============================
    public void cargarEventos() {
        System.out.println(">>> Cargando eventos desde ServicioEventosDao.getAll()");
        try {
            listaEventos = servicioEvento.getAll();
            if (listaEventos != null) {
                System.out.println("Total eventos encontrados: " + listaEventos.size());
            } else {
                System.out.println("listaEventos es null");
            }
        } catch (Exception e) {
            e.printStackTrace();
            FacesContext.getCurrentInstance().addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Error",
                            "No se pudieron cargar los eventos: " + e.getMessage())
            );
        }
    }

    // ==============================
    //   ACCIÓN: GUARDAR EVENTO
    // ==============================
    public String guardar() {
        System.out.println(">>> Entrando a EventoController.guardar()");

        try {
            EventosTO evento = new EventosTO();

            evento.setNombreEvento(nombreEvento);
            evento.setLugarEvento(lugarEvento);
            evento.setDescripcionEvento(descripcion);
            evento.setFechaEvento(fechaEvento);
            evento.setParroquia(parroquiaSeleccionada);

            System.out.println("Datos a guardar:");
            System.out.println("  Nombre: " + nombreEvento);
            System.out.println("  Lugar: " + lugarEvento);
            System.out.println("  Descripción: " + descripcion);
            System.out.println("  Fecha: " + fechaEvento);
            System.out.println("  Parroquia: "
                    + (parroquiaSeleccionada != null ? parroquiaSeleccionada.getNombreParroquia() : "null"));

            servicioEvento.save(evento);

            System.out.println(">>> Evento guardado correctamente en la base de datos.");

            FacesContext.getCurrentInstance().addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Éxito",
                            "El evento se guardó correctamente.")
            );

            // recargar listado por si estás en la página de eventos
            cargarEventos();

            limpiarFormulario();

        } catch (Exception e) {
            e.printStackTrace();

            FacesContext.getCurrentInstance().addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Error",
                            "Ocurrió un error al guardar el evento: " + e.getMessage())
            );
        }

        return null;
    }

    // ====== LIMPIAR CAMPOS ======
    public void limpiarFormulario() {
        nombreEvento = null;
        lugarEvento = null;
        descripcion = null;
        fechaEvento = null;
        parroquiaSeleccionada = null;
    }

    // ====== GETTERS & SETTERS ======

    public String getNombreEvento() {
        return nombreEvento;
    }

    public void setNombreEvento(String nombreEvento) {
        this.nombreEvento = nombreEvento;
    }

    public String getLugarEvento() {
        return lugarEvento;
    }

    public void setLugarEvento(String lugarEvento) {
        this.lugarEvento = lugarEvento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(Date fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    public List<ParroquiaTO> getParroquias() {
        return parroquias;
    }

    public void setParroquias(List<ParroquiaTO> parroquias) {
        this.parroquias = parroquias;
    }

    public ParroquiaTO getParroquiaSeleccionada() {
        return parroquiaSeleccionada;
    }

    public void setParroquiaSeleccionada(ParroquiaTO parroquiaSeleccionada) {
        this.parroquiaSeleccionada = parroquiaSeleccionada;
    }

    public List<EventosTO> getListaEventos() {
        return listaEventos;
    }

    public void setListaEventos(List<EventosTO> listaEventos) {
        this.listaEventos = listaEventos;
    }

    public ServicioParroquiaDao getServicioParroquia() {
        return servicioParroquia;
    }

    public void setServicioParroquia(ServicioParroquiaDao servicioParroquia) {
        this.servicioParroquia = servicioParroquia;
    }

    public ServicioEventosDao getServicioEvento() {
        return servicioEvento;
    }

    public void setServicioEvento(ServicioEventosDao servicioEvento) {
        this.servicioEvento = servicioEvento;
    }
    
    
    
    
    
    // ====== EDICIÓN ======
private EventosTO eventoEdit;
private Integer parroquiaIdEdit;
public EventosTO getEventoEdit() {
    return eventoEdit;
}

public void setEventoEdit(EventosTO eventoEdit) {
    this.eventoEdit = eventoEdit;
}

public Integer getParroquiaIdEdit() {
    return parroquiaIdEdit;
}

public void setParroquiaIdEdit(Integer parroquiaIdEdit) {
    this.parroquiaIdEdit = parroquiaIdEdit;
}

public void prepararEdicion(EventosTO ev) {
    System.out.println(">>> Preparando edición del evento ID: " + ev.getId());

    // Clonar referencia
    eventoEdit = ev;

    // Setear parroquia seleccionada en el combo
    if (ev.getParroquia() != null) {
        parroquiaIdEdit = ev.getParroquia().getId();
    } else {
        parroquiaIdEdit = null;
    }
}



public void actualizarEvento() {
    try {
        System.out.println(">>> Actualizando evento ID: " + eventoEdit.getId());

        // Asignar parroquia por ID
        if (parroquiaIdEdit != null) {
            for (ParroquiaTO p : parroquias) {
                if (p.getId().equals(parroquiaIdEdit)) {
                    eventoEdit.setParroquia(p);
                    break;
                }
            }
        }

        servicioEvento.update(eventoEdit);

        FacesContext.getCurrentInstance().addMessage(
                null,
                new FacesMessage(
                        FacesMessage.SEVERITY_INFO,
                        "Éxito",
                        "Evento actualizado correctamente")
        );

        // Recargar listado
        cargarEventos();

    } catch (Exception e) {
        e.printStackTrace();
        FacesContext.getCurrentInstance().addMessage(
                null,
                new FacesMessage(
                        FacesMessage.SEVERITY_ERROR,
                        "Error",
                        "No se pudo actualizar el evento")
        );
    }
}





}
