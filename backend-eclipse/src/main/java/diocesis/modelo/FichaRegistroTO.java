package diocesis.modelo;

import javax.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.io.Serializable;

@Entity
public class FichaRegistroTO implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private int fichaNumero;
	private Date fechaInicio;
	private Date fechaPrevistaConclusion;

	private Date prolongacionesAyuda1;
	private Date prolongacionesAyuda2;
	private Date prolongacionesAyuda3;
	private Date prolongacionesAyuda4;
	private Date prolongacionesAyuda5;

	private String direccion;
	private String telefono1;
	private String telefono2;
	private String telefono3;
	private String nombreEntrevistador;
	private String observaciones;
	@Column(name = "consentimientoFirmado", nullable = true)
	private Boolean consentimientoFirmado;


	@OneToOne(mappedBy = "fichaRegistro", cascade = CascadeType.ALL)
	private ViviendaTO vivienda;

	@OneToOne(mappedBy = "fichaRegistro", cascade = CascadeType.ALL)
	private SolicitanteTO solicitante;

	@OneToMany(mappedBy = "fichaRegistro", cascade = CascadeType.ALL)
	private List<AsistenciaBrindadaTO> asistenciasBrindadas = new ArrayList<>();

	@ManyToOne
	@JoinColumn(name = "parroquia_id", nullable = false)
	private ParroquiaTO parroquia;
	
	@OneToMany(mappedBy = "ficha")
	private List<GastoTO> gastos;
	
	@OneToMany(mappedBy = "fichaRegistro", cascade = CascadeType.ALL)
	private List<ObservacionesEntrevistaTO> observacionesEntrevista = new ArrayList<>();
	
	@OneToMany(mappedBy = "fichaRegistro", cascade = CascadeType.ALL)
	private List<RecomendacionEntrevistaTO> recomendaciones = new ArrayList<>();

	public List<RecomendacionEntrevistaTO> getRecomendaciones() {
		return recomendaciones;
	}

	public void setRecomendaciones(List<RecomendacionEntrevistaTO> recomendaciones) {
		this.recomendaciones = recomendaciones;
	}

	/**
	 * 
	 */
	public FichaRegistroTO() {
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
	 * @return the fichaNumero
	 */
	public int getFichaNumero() {
		return fichaNumero;
	}

	/**
	 * @param fichaNumero the fichaNumero to set
	 */
	public void setFichaNumero(int fichaNumero) {
		this.fichaNumero = fichaNumero;
	}

	/**
	 * @return the fechaInicio
	 */
	public Date getFechaInicio() {
		return fechaInicio;
	}

	/**
	 * @param fechaInicio the fechaInicio to set
	 */
	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	/**
	 * @return the fechaPrevistaConclusion
	 */
	public Date getFechaPrevistaConclusion() {
		return fechaPrevistaConclusion;
	}

	/**
	 * @param fechaPrevistaConclusion the fechaPrevistaConclusion to set
	 */
	public void setFechaPrevistaConclusion(Date fechaPrevistaConclusion) {
		this.fechaPrevistaConclusion = fechaPrevistaConclusion;
	}

	/**
	 * @return the prolongacionesAyuda1
	 */
	public Date getProlongacionesAyuda1() {
		return prolongacionesAyuda1;
	}

	/**
	 * @param prolongacionesAyuda1 the prolongacionesAyuda1 to set
	 */
	public void setProlongacionesAyuda1(Date prolongacionesAyuda1) {
		this.prolongacionesAyuda1 = prolongacionesAyuda1;
	}

	/**
	 * @return the prolongacionesAyuda2
	 */
	public Date getProlongacionesAyuda2() {
		return prolongacionesAyuda2;
	}

	/**
	 * @param prolongacionesAyuda2 the prolongacionesAyuda2 to set
	 */
	public void setProlongacionesAyuda2(Date prolongacionesAyuda2) {
		this.prolongacionesAyuda2 = prolongacionesAyuda2;
	}

	/**
	 * @return the prolongacionesAyuda3
	 */
	public Date getProlongacionesAyuda3() {
		return prolongacionesAyuda3;
	}

	/**
	 * @param prolongacionesAyuda3 the prolongacionesAyuda3 to set
	 */
	public void setProlongacionesAyuda3(Date prolongacionesAyuda3) {
		this.prolongacionesAyuda3 = prolongacionesAyuda3;
	}

	/**
	 * @return the prolongacionesAyuda4
	 */
	public Date getProlongacionesAyuda4() {
		return prolongacionesAyuda4;
	}

	/**
	 * @param prolongacionesAyuda4 the prolongacionesAyuda4 to set
	 */
	public void setProlongacionesAyuda4(Date prolongacionesAyuda4) {
		this.prolongacionesAyuda4 = prolongacionesAyuda4;
	}

	/**
	 * @return the prolongacionesAyuda5
	 */
	public Date getProlongacionesAyuda5() {
		return prolongacionesAyuda5;
	}

	public List<AsistenciaBrindadaTO> getAsistenciasBrindadas() {
		return asistenciasBrindadas;
	}

	public void setAsistenciasBrindadas(List<AsistenciaBrindadaTO> asistenciasBrindadas) {
		this.asistenciasBrindadas = asistenciasBrindadas;
	}

	public ParroquiaTO getParroquia() {
		return parroquia;
	}

	public void setParroquia(ParroquiaTO parroquia) {
		this.parroquia = parroquia;
	}

	/**
	 * @param prolongacionesAyuda5 the prolongacionesAyuda5 to set
	 */
	public void setProlongacionesAyuda5(Date prolongacionesAyuda5) {
		this.prolongacionesAyuda5 = prolongacionesAyuda5;
	}

	/**
	 * @return the direccion
	 */
	public String getDireccion() {
		return direccion;
	}

	/**
	 * @param direccion the direccion to set
	 */
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	/**
	 * @return the telefono1
	 */
	public String getTelefono1() {
		return telefono1;
	}

	/**
	 * @param telefono1 the telefono1 to set
	 */
	public void setTelefono1(String telefono1) {
		this.telefono1 = telefono1;
	}

	/**
	 * @return the telefono2
	 */
	public String getTelefono2() {
		return telefono2;
	}

	/**
	 * @param telefono2 the telefono2 to set
	 */
	public void setTelefono2(String telefono2) {
		this.telefono2 = telefono2;
	}

	/**
	 * @return the telefono3
	 */
	public String getTelefono3() {
		return telefono3;
	}

	/**
	 * @param telefono3 the telefono3 to set
	 */
	public void setTelefono3(String telefono3) {
		this.telefono3 = telefono3;
	}

	/**
	 * @return the nombreEntrevistador
	 */
	public String getNombreEntrevistador() {
		return nombreEntrevistador;
	}

	/**
	 * @param nombreEntrevistador the nombreEntrevistador to set
	 */
	public void setNombreEntrevistador(String nombreEntrevistador) {
		this.nombreEntrevistador = nombreEntrevistador;
	}

	/**
	 * @return the observaciones
	 */
	public String getObservaciones() {
		return observaciones;
	}

	/**
	 * @param observaciones the observaciones to set
	 */
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	/**
	 * @return the vivienda
	 */
	public ViviendaTO getVivienda() {
		return vivienda;
	}

	/**
	 * @param vivienda the vivienda to set
	 */
	public void setVivienda(ViviendaTO vivienda) {
		this.vivienda = vivienda;
	}

	/**
	 * @return the solicitante
	 */
	public SolicitanteTO getSolicitante() {
		return solicitante;
	}

	/**
	 * @param solicitante the solicitante to set
	 */
	public void setSolicitante(SolicitanteTO solicitante) {
		this.solicitante = solicitante;
	}

	public List<GastoTO> getGastos() {
		return gastos;
	}

	public void setGastos(List<GastoTO> gastos) {
		this.gastos = gastos;
	}

	public List<ObservacionesEntrevistaTO> getObservacionesEntrevista() {
		return observacionesEntrevista;
	}

	public void setObservacionesEntrevista(List<ObservacionesEntrevistaTO> observacionesEntrevista) {
		this.observacionesEntrevista = observacionesEntrevista;
	}	public Boolean getConsentimientoFirmado() {
		return consentimientoFirmado;
	}

	public void setConsentimientoFirmado(Boolean consentimientoFirmado) {
		this.consentimientoFirmado = consentimientoFirmado;
	}
	
}