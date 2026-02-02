package diocesis.modelo;

import java.io.Serializable;
import java.lang.Integer;
import java.lang.String;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

/**
 * Entity implementation class for Entity: TipoAsistenciaTO
 *
 */
@Entity

public class TipoAsistenciaTO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String tipoAsistencia;

	@OneToMany(mappedBy = "tipoAsistencia", cascade = CascadeType.ALL)
	private List<AsistenciaBrindadaTO> asistencias = new ArrayList<>();

	private static final long serialVersionUID = 1L;

	public TipoAsistenciaTO() {
		super();
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTipoAsistencia() {
		return this.tipoAsistencia;
	}

	public void setTipoAsistencia(String tipoAsistencia) {
		this.tipoAsistencia = tipoAsistencia;
	}

}
