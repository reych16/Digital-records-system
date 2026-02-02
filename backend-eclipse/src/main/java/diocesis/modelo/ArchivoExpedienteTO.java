package diocesis.modelo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Entity
public class ArchivoExpedienteTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreArchivo;
    private String tipoContenido;
    private String rutaFisica;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSubida;

    @ManyToOne
    @JoinColumn(name = "ficha_registro_id", nullable = false)
    private FichaRegistroTO fichaRegistro;

    public ArchivoExpedienteTO() {
        this.fechaSubida = new Date();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getTipoContenido() {
        return tipoContenido;
    }

    public void setTipoContenido(String tipoContenido) {
        this.tipoContenido = tipoContenido;
    }

    public String getRutaFisica() {
        return rutaFisica;
    }

    public void setRutaFisica(String rutaFisica) {
        this.rutaFisica = rutaFisica;
    }

    public Date getFechaSubida() {
        return fechaSubida;
    }

    public void setFechaSubida(Date fechaSubida) {
        this.fechaSubida = fechaSubida;
    }

    public FichaRegistroTO getFichaRegistro() {
        return fichaRegistro;
    }

    public void setFichaRegistro(FichaRegistroTO fichaRegistro) {
        this.fichaRegistro = fichaRegistro;
    }
}