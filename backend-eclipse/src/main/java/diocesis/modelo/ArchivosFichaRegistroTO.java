package diocesis.modelo;

import javax.persistence.*;
import java.io.Serializable;

@Entity
public class ArchivosFichaRegistroTO implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String rutaArchivo; // Ruta donde se guarda el archivo (obligatorio)
    
    @Column(nullable = false)
    private String nombreArchivo; // Nombre del archivo (obligatorio)

    @ManyToOne
    @JoinColumn(name = "ficha_registro_id", nullable = false)
    private FichaRegistroTO fichaRegistro; // Relación: muchos archivos para una ficha

    // Constructor vacío
    public ArchivosFichaRegistroTO() {}

    // Getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRutaArchivo() {
        return rutaArchivo;
    }

    public void setRutaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    
    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }
    
    public FichaRegistroTO getFichaRegistro() {
        return fichaRegistro;
    }

    public void setFichaRegistro(FichaRegistroTO fichaRegistro) {
        this.fichaRegistro = fichaRegistro;
    }
}
