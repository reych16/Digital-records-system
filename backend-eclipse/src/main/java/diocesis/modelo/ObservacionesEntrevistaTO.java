package diocesis.modelo;

import java.io.Serializable;
import java.lang.Integer;
import java.lang.String;
import javax.persistence.*;

/**
 * Entity implementation class for Entity: ObservacionesEntrevistaTO
 *
 */
@Entity

public class ObservacionesEntrevistaTO implements Serializable {

	   
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String observaciones;
	@ManyToOne
	@JoinColumn(name = "ficha_id", nullable = false)
	private FichaRegistroTO fichaRegistro;
	private static final long serialVersionUID = 1L;

	public ObservacionesEntrevistaTO() {
		super();
	}   
	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}   
	public String getObservaciones() {
		return this.observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	public FichaRegistroTO getFichaRegistro() {
		return fichaRegistro;
	}
	public void setFichaRegistro(FichaRegistroTO fichaRegistro) {
		this.fichaRegistro = fichaRegistro;
	}
   
}
