package proyecto.diocesis.controller;

import diocesis.modelo.AsistenciaBrindadaTO;
import diocesis.servicio.ServicioAsistenciaBrindada;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

@ManagedBean(name = "asistenciasBrindadasController")
@ViewScoped
public class AsistenciasBrindadasController implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<AsistenciaBrindadaTO> listaAsistencias = new ArrayList<>();
    private Long fichaIdSeleccionada;

    private final ServicioAsistenciaBrindada servicio = new ServicioAsistenciaBrindada();

    public void cargarAsistencias(Long fichaId) {
        this.fichaIdSeleccionada = fichaId;
        listaAsistencias = servicio.findByFichaId(fichaId);
        if (listaAsistencias == null) {
            listaAsistencias = new ArrayList<>();
        }
    }

    public List<AsistenciaBrindadaTO> getListaAsistencias() {
        return listaAsistencias;
    }

    public Long getFichaIdSeleccionada() {
        return fichaIdSeleccionada;
    }
}
