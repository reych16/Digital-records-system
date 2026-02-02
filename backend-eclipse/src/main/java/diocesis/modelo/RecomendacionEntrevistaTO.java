package diocesis.modelo;

import java.io.Serializable;
import java.lang.Boolean;
import java.lang.Integer;
import java.time.LocalDate;
import java.util.Date;

import javax.persistence.*;

/**
 * Entity implementation class for Entity: RecomendacionEntrevistaTO
 *
 */
@Entity

public class RecomendacionEntrevistaTO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private Boolean recomendada;
	private Date fecha;
	@ManyToOne
	@JoinColumn(name = "ficha_id", nullable = false)
	private FichaRegistroTO fichaRegistro;

	private static final long serialVersionUID = 1L;

	public Boolean getRecomendada() {
		return recomendada;
	}

	public void setRecomendada(Boolean recomendada) {
		this.recomendada = recomendada;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public FichaRegistroTO getFichaRegistro() {
		return fichaRegistro;
	}

	public void setFichaRegistro(FichaRegistroTO fichaRegistro) {
		this.fichaRegistro = fichaRegistro;
	}

	public RecomendacionEntrevistaTO() {
		super();
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Boolean getRecomendacion() {
		return this.recomendada;
	}

	public void setRecomendacion(Boolean recomendacion) {
		this.recomendada = recomendacion;
	}

}
