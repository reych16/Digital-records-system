package diocesis.modelo;

import java.io.Serializable;
import java.lang.Integer;
import java.lang.String;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

/**
 * Entity implementation class for Entity: ParroquiaTO
 *
 */
@Entity

public class ParroquiaTO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String nombreParroquia;
	private String filial;
	private static final long serialVersionUID = 1L;

	@OneToMany(mappedBy = "parroquia")
	private List<FichaRegistroTO> fichas = new ArrayList<>();

	@OneToMany(mappedBy = "parroquia", cascade = CascadeType.ALL)
	private List<EventosTO> eventos;

	public ParroquiaTO() {
		super();
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombreParroquia() {
		return this.nombreParroquia;
	}

	public void setNombreParroquia(String nombreParroquia) {
		this.nombreParroquia = nombreParroquia;
	}

	public String getFilial() {
		return this.filial;
	}

	public void setFilial(String filial) {
		this.filial = filial;
	}

	public List<FichaRegistroTO> getFichas() {
		return fichas;
	}

	public void setFichas(List<FichaRegistroTO> fichas) {
		this.fichas = fichas;
	}

	public List<EventosTO> getEventos() {
		return eventos;
	}

	public void setEventos(List<EventosTO> eventos) {
		this.eventos = eventos;
	}

	
}
