package diocesis.modelo;

import java.io.Serializable;
import javax.persistence.*;

/**
 * Entity implementation class for Entity: OtroGastoTO
 *
 */
@Entity
@DiscriminatorValue("OTROS")
public class OtroGastoTO extends GastoTO implements Serializable {
	
    @Column(name = "tipo_gasto_otro")
	private String descripcionLibre;
	private static final long serialVersionUID = 1L;

	public OtroGastoTO() {
		super();
	}

	public String getDescripcionLibre() {
		return descripcionLibre;
	}

	public void setDescripcionLibre(String descripcionLibre) {
		this.descripcionLibre = descripcionLibre;
	}
   
}
