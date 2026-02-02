package diocesis.modelo;

import java.io.Serializable;
import java.lang.Integer;
import java.lang.String;
import java.util.Date;

import javax.persistence.*;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Entity implementation class for Entity: UsuarioTO
 *
 */
@Entity

public class UsuarioTO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long cedula;
	private String password;
	private String email;
	private String nombre;
	private String segundoNombre;
	private String apellido1;
	private String apellido2;
	private String usuario;
	private String telefono;
	private boolean active;

	@OneToOne
	@JoinColumn(name = "rol_id") // FK a la tabla de roles
	private RolUsuarioTO rol_usuario;
	@Column(name = "token_recuperacion", length = 100)
	private String tokenRecuperacion;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "token_expira")
	private Date tokenExpira;

	private static final long serialVersionUID = 1L;

	public RolUsuarioTO getRol_usuario() {
		return rol_usuario;
	}

	public void setRol_usuario(RolUsuarioTO rol_usuario) {
		this.rol_usuario = rol_usuario;
	}

	public UsuarioTO() {
		super();
	}

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getCedula() {
		return this.cedula;
	}

	public void setCedula(Long cedula) {
		this.cedula = cedula;
	}

	public String getPassword() {
		return this.password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido1() {
		return this.apellido1;
	}

	public void setApellido1(String apellido1) {
		this.apellido1 = apellido1;
	}

	public String getApellido2() {
		return this.apellido2;
	}

	public void setApellido2(String apellido2) {
		this.apellido2 = apellido2;
	}

	public String getSegundoNombre() {
		return segundoNombre;
	}

	public void setSegundoNombre(String segundoNombre) {
		this.segundoNombre = segundoNombre;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public String getTokenRecuperacion() {
		return tokenRecuperacion;
	}

	public void setTokenRecuperacion(String tokenRecuperacion) {
		this.tokenRecuperacion = tokenRecuperacion;
	}

	public Date getTokenExpira() {
		return tokenExpira;
	}

	public void setTokenExpira(Date tokenExpira) {
		this.tokenExpira = tokenExpira;
	}
}
