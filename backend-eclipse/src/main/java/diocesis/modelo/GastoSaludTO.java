package diocesis.modelo;

import java.io.Serializable;
import javax.persistence.*;

/**
 * Entity implementation class for Entity: GastoSaludTO
 *
 */
@Entity
@DiscriminatorValue("SALUD")
public class GastoSaludTO extends GastoTO implements Serializable {
	@Enumerated(EnumType.STRING)
    @Column(name = "tipo_gasto_salud")
	private TipoGastoSalud tipo;
	private static final long serialVersionUID = 1L;

	public GastoSaludTO() {
		super();
	}

	public TipoGastoSalud getTipo() {
		return tipo;
	}

	public void setTipo(TipoGastoSalud tipo) {
		this.tipo = tipo;
	}
	
	
   
}
