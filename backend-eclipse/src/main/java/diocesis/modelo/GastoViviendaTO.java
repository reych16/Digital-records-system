package diocesis.modelo;

import java.io.Serializable;
import javax.persistence.*;

/**
 * Entity implementation class for Entity: GastoVivienda
 *
 */
@Entity
@DiscriminatorValue("VIVIENDA")
public class GastoViviendaTO extends GastoTO implements Serializable {
	@Enumerated(EnumType.STRING)
    @Column(name = "tipo_gasto_vivienda")
	private TipoGastoVivienda tipo;
	private static final long serialVersionUID = 1L;

	public GastoViviendaTO() {
		super();
	}

	public TipoGastoVivienda getTipo() {
		return tipo;
	}

	public void setTipo(TipoGastoVivienda tipo) {
		this.tipo = tipo;
	}
   
}
