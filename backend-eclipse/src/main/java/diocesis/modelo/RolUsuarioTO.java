package diocesis.modelo;

import java.io.Serializable;
import java.lang.Integer;
import javax.persistence.*;

/**
 * Entity implementation class for Entity: RolUsuario
 *
 */
@Entity

public class RolUsuarioTO implements Serializable {

	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Enumerated(EnumType.STRING)
	private TipoRol rol;
	

	private static final long serialVersionUID = 1L;

	public RolUsuarioTO() {
		super();
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public TipoRol getRol() {
		return rol;
	}

	public void setRol(TipoRol rol) {
		this.rol = rol;
	}

	
	@Override
	public boolean equals(Object o) {
	    if (this == o) return true;
	    if (!(o instanceof RolUsuarioTO)) return false;
	    RolUsuarioTO other = (RolUsuarioTO) o;
	    return id != null && id.equals(other.getId());
	}

	@Override
	public int hashCode() {
	    return getClass().hashCode();
	}

}
