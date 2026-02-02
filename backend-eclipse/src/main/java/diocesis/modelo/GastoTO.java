package diocesis.modelo;

import java.io.Serializable;
import java.lang.Long;
import java.time.LocalDate;
import java.util.Date;

import javax.persistence.*;

/**
 * Entity implementation class for Entity: GastoTO
 *
 */
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "categoria")
public abstract class GastoTO implements Serializable {

	   
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private Date fecha;
	private double monto;
	@ManyToOne
	@JoinColumn(name = "ficha_numero")
	private FichaRegistroTO ficha;
	private static final long serialVersionUID = 1L;

	public GastoTO() {
		super();
	}   
	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}   
	public double getMonto() {
		return this.monto;
	}

	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public void setMonto(double monto) {
		this.monto = monto;
	}
	public FichaRegistroTO getFicha() {
		return ficha;
	}
	public void setFicha(FichaRegistroTO ficha) {
		this.ficha = ficha;
	}
   
	
}
