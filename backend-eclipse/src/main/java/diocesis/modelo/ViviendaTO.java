package diocesis.modelo;

import java.io.Serializable;

import javax.persistence.*;

@Entity
public class ViviendaTO implements Serializable{
	private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TipoVivienda tipoVivienda;

    @Enumerated(EnumType.STRING)
    private TipoTenencia tenencia;

    @Enumerated(EnumType.STRING)
    private TipoCondicionVivienda condicionVivienda;

    @OneToOne
    @JoinColumn(name = "idfichaRegistro")
    private FichaRegistroTO fichaRegistro;

	/**
	 * 
	 */
	public ViviendaTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return the tipoVivienda
	 */
	public TipoVivienda getTipoVivienda() {
		return tipoVivienda;
	}

	/**
	 * @param tipoVivienda the tipoVivienda to set
	 */
	public void setTipoVivienda(TipoVivienda tipoVivienda) {
		this.tipoVivienda = tipoVivienda;
	}

	/**
	 * @return the tenencia
	 */
	public TipoTenencia getTenencia() {
		return tenencia;
	}

	/**
	 * @param tenencia the tenencia to set
	 */
	public void setTenencia(TipoTenencia tenencia) {
		this.tenencia = tenencia;
	}

	/**
	 * @return the condicionVivienda
	 */
	public TipoCondicionVivienda getCondicionVivienda() {
		return condicionVivienda;
	}

	/**
	 * @param condicionVivienda the condicionVivienda to set
	 */
	public void setCondicionVivienda(TipoCondicionVivienda condicionVivienda) {
		this.condicionVivienda = condicionVivienda;
	}

	/**
	 * @return the fichaRegistro
	 */
	public FichaRegistroTO getFichaRegistro() {
		return fichaRegistro;
	}

	/**
	 * @param fichaRegistro the fichaRegistro to set
	 */
	public void setFichaRegistro(FichaRegistroTO fichaRegistro) {
		this.fichaRegistro = fichaRegistro;
	}    
}