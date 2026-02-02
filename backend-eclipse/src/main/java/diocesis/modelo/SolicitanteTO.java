package diocesis.modelo;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;

@Entity
public class SolicitanteTO implements Serializable{
	private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private long identificacion;
    private String nombre1;
    private String nombre2;
    private String apellido1;
    private String apellido2;
    private String telefono1;
    private String telefono2;
    private String telefono3;
    private String direccion;
    private String sexo;
    private String jefatura;
    private String relacion;
    private int edad;
    private String pais;
    private String migracion;
    private String eduacion;
    private String salud;
    private String seguro;
    private String ocupacionPension;
    private String trabaja;
    private Double ingresoMensual;

    @OneToOne
    @JoinColumn(name = "idfichaRegistro")
    private FichaRegistroTO fichaRegistro;

    @OneToMany(mappedBy = "solicitante", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FamiliarTO> familiares;

	/**
	 * 
	 */
	public SolicitanteTO() {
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
	 * @return the identificacion
	 */
	public long getIdentificacion() {
		return identificacion;
	}

	/**
	 * @param identificacion the identificacion to set
	 */
	public void setIdentificacion(long identificacion) {
		this.identificacion = identificacion;
	}

	/**
	 * @return the nombre1
	 */
	public String getNombre1() {
		return nombre1;
	}

	/**
	 * @param nombre1 the nombre1 to set
	 */
	public void setNombre1(String nombre1) {
		this.nombre1 = nombre1;
	}

	/**
	 * @return the nombre2
	 */
	public String getNombre2() {
		return nombre2;
	}

	/**
	 * @param nombre2 the nombre2 to set
	 */
	public void setNombre2(String nombre2) {
		this.nombre2 = nombre2;
	}

	/**
	 * @return the apellido1
	 */
	public String getApellido1() {
		return apellido1;
	}

	/**
	 * @param apellido1 the apellido1 to set
	 */
	public void setApellido1(String apellido1) {
		this.apellido1 = apellido1;
	}

	/**
	 * @return the apellido2
	 */
	public String getApellido2() {
		return apellido2;
	}

	/**
	 * @param apellido2 the apellido2 to set
	 */
	public void setApellido2(String apellido2) {
		this.apellido2 = apellido2;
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
	 * @return the sexo
	 */
	public String getSexo() {
		return sexo;
	}

	/**
	 * @param sexo the sexo to set
	 */
	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	/**
	 * @return the jefatura
	 */
	public String getJefatura() {
		return jefatura;
	}

	/**
	 * @param jefatura the jefatura to set
	 */
	public void setJefatura(String jefatura) {
		this.jefatura = jefatura;
	}

	/**
	 * @return the relacion
	 */
	public String getRelacion() {
		return relacion;
	}

	/**
	 * @param relacion the relacion to set
	 */
	public void setRelacion(String relacion) {
		this.relacion = relacion;
	}

	/**
	 * @return the edad
	 */
	public int getEdad() {
		return edad;
	}

	/**
	 * @param edad the edad to set
	 */
	public void setEdad(int edad) {
		this.edad = edad;
	}

	/**
	 * @return the pais
	 */
	public String getPais() {
		return pais;
	}

	/**
	 * @param pais the pais to set
	 */
	public void setPais(String pais) {
		this.pais = pais;
	}

	/**
	 * @return the migracion
	 */
	public String getMigracion() {
		return migracion;
	}

	/**
	 * @param migracion the migracion to set
	 */
	public void setMigracion(String migracion) {
		this.migracion = migracion;
	}

	/**
	 * @return the eduacion
	 */
	public String getEduacion() {
		return eduacion;
	}

	/**
	 * @param eduacion the eduacion to set
	 */
	public void setEduacion(String eduacion) {
		this.eduacion = eduacion;
	}

	/**
	 * @return the salud
	 */
	public String getSalud() {
		return salud;
	}

	/**
	 * @param salud the salud to set
	 */
	public void setSalud(String salud) {
		this.salud = salud;
	}

	/**
	 * @return the seguro
	 */
	public String getSeguro() {
		return seguro;
	}

	/**
	 * @param seguro the seguro to set
	 */
	public void setSeguro(String seguro) {
		this.seguro = seguro;
	}

	/**
	 * @return the ocupacionPension
	 */
	public String getOcupacionPension() {
		return ocupacionPension;
	}

	/**
	 * @param ocupacionPension the ocupacionPension to set
	 */
	public void setOcupacionPension(String ocupacionPension) {
		this.ocupacionPension = ocupacionPension;
	}

	/**
	 * @return the trabaja
	 */
	public String getTrabaja() {
		return trabaja;
	}

	/**
	 * @param trabaja the trabaja to set
	 */
	public void setTrabaja(String trabaja) {
		this.trabaja = trabaja;
	}

	/**
	 * @return the ingresoMensual
	 */
	public Double getIngresoMensual() {
		return ingresoMensual;
	}

	/**
	 * @param ingresoMensual the ingresoMensual to set
	 */
	public void setIngresoMensual(Double ingresoMensual) {
		this.ingresoMensual = ingresoMensual;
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

	/**
	 * @return the familiares
	 */
	public List<FamiliarTO> getFamiliares() {
		return familiares;
	}

	/**
	 * @param familiares the familiares to set
	 */
	public void setFamiliares(List<FamiliarTO> familiares) {
		this.familiares = familiares;
	}
    
}
