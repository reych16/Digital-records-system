package proyecto.diocesis.dto;

import diocesis.modelo.TipoAsistenciaTO;
import diocesis.modelo.AsistenciaBrindadaTO;

public class AsistenciaRow {

    private TipoAsistenciaTO tipoAsistencia;
    private boolean seleccionada;

    private AsistenciaBrindadaTO asistencia = new AsistenciaBrindadaTO();

    public AsistenciaRow(TipoAsistenciaTO tipoAsistencia) {
        this.tipoAsistencia = tipoAsistencia;
    }

    public TipoAsistenciaTO getTipoAsistencia() {
        return tipoAsistencia;
    }

    public boolean isSeleccionada() {
        return seleccionada;
    }

    public void setSeleccionada(boolean seleccionada) {
        this.seleccionada = seleccionada;
    }

    public AsistenciaBrindadaTO getAsistencia() {
        return asistencia;
    }
    
    public void setAsistencia(AsistenciaBrindadaTO asistencia) {
    this.asistencia = asistencia;
}

}
