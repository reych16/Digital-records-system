package diocesis.modelo;

import java.io.Serializable;
import java.lang.Long;
import java.lang.String;
import javax.persistence.*;

/**
 * Entity implementation class for Entity: AsistenciaBrindadaTO
 *
 */
@Entity

public class AsistenciaBrindadaTO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String modalidad;
	private String frecuencia;
	private String duracion;
	private String valor;
	private String comentario;

	@ManyToOne
	@JoinColumn(name = "tipo_asistencia_id")
	private TipoAsistenciaTO tipoAsistencia;

	@ManyToOne
	@JoinColumn(name = "ficha_registro_id")
	private FichaRegistroTO fichaRegistro;

	private static final long serialVersionUID = 1L;

	public AsistenciaBrindadaTO() {
		super();
	}

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getModalidad() {
		return this.modalidad;
	}

	public FichaRegistroTO getFichaRegistro() {
		return fichaRegistro;
	}

	public void setFichaRegistro(FichaRegistroTO fichaRegistro) {
		this.fichaRegistro = fichaRegistro;
	}

	public void setModalidad(String modalidad) {
		this.modalidad = modalidad;
	}

	public String getFrecuencia() {
		return this.frecuencia;
	}

	public void setFrecuencia(String frecuencia) {
		this.frecuencia = frecuencia;
	}

	public String getDuracion() {
		return this.duracion;
	}

	public void setDuracion(String duracion) {
		this.duracion = duracion;
	}

	public String getValor() {
		return this.valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	public String getComentario() {
		return this.comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

	public TipoAsistenciaTO getTipoAsistencia() {
		return tipoAsistencia;
	}

	public void setTipoAsistencia(TipoAsistenciaTO tipoAsistencia) {
		this.tipoAsistencia = tipoAsistencia;
	}

}
