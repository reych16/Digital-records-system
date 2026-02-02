package diocesis.modelo;

import java.io.Serializable;
import javax.persistence.*;

/**
 * Entity implementation class for Entity: ServicioPublicoTO
 *
 */
@Entity
@DiscriminatorValue("SERVICIO_PUBLICO")
public class ServicioPublicoTO extends GastoTO implements Serializable {
	@Enumerated(EnumType.STRING)
    @Column(name = "tipo_servicio")
	private TipoServicioPublico tipo;
	private static final long serialVersionUID = 1L;

	public ServicioPublicoTO() {
		super();
	}

	public TipoServicioPublico getTipo() {
		return tipo;
	}

	public void setTipo(TipoServicioPublico tipo) {
		this.tipo = tipo;
	}

}
