package diocesis.modelo;

import java.io.Serializable;
import java.lang.Integer;
import java.lang.String;
import java.util.Date;

import javax.persistence.*;

/**
 * Entity implementation class for Entity: EventosTO
 *
 */
@Entity

public class EventosTO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String nombreEvento;
	private String lugarEvento;
	private String descripcionEvento;
	@Temporal(TemporalType.DATE)
	private Date fechaEvento;

	@ManyToOne
	@JoinColumn(name = "parroquia_id")
	private ParroquiaTO parroquia;
	private static final long serialVersionUID = 1L;

	public EventosTO() {
		super();
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombreEvento() {
		return this.nombreEvento;
	}

	public void setNombreEvento(String nombreEvento) {
		this.nombreEvento = nombreEvento;
	}

	public String getLugarEvento() {
		return this.lugarEvento;
	}

	public void setLugarEvento(String lugarEvento) {
		this.lugarEvento = lugarEvento;
	}

	public String getDescripcionEvento() {
		return this.descripcionEvento;
	}

	public void setDescripcionEvento(String descripcionEvento) {
		this.descripcionEvento = descripcionEvento;
	}

	public Date getFechaEvento() {
		return fechaEvento;
	}

	public void setFechaEvento(Date fechaEvento) {
		this.fechaEvento = fechaEvento;
	}

	public ParroquiaTO getParroquia() {
		return parroquia;
	}

	public void setParroquia(ParroquiaTO parroquia) {
		this.parroquia = parroquia;
	}

}
