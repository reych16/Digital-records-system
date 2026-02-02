/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.diocesis.controller;

import java.io.Serializable;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.mindrot.jbcrypt.BCrypt;

import diocesis.modelo.UsuarioTO;
import diocesis.modelo.RolUsuarioTO;

@ManagedBean(name = "registroController")
@ViewScoped
public class RegistroController implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private String correo;
    private String telefono;
    private String cedula;
    private String usuario;
    private String contrasena;
    private String confirmarContrasena;

    // ===================== GETTERS Y SETTERS =====================

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getSegundoNombre() { return segundoNombre; }
    public void setSegundoNombre(String segundoNombre) { this.segundoNombre = segundoNombre; }

    public String getPrimerApellido() { return primerApellido; }
    public void setPrimerApellido(String primerApellido) { this.primerApellido = primerApellido; }

    public String getSegundoApellido() { return segundoApellido; }
    public void setSegundoApellido(String segundoApellido) { this.segundoApellido = segundoApellido; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getConfirmarContrasena() { return confirmarContrasena; }
    public void setConfirmarContrasena(String confirmarContrasena) { this.confirmarContrasena = confirmarContrasena; }

    // ==== MÉTODO DE REGISTRO ====

    public String registrar() {
        FacesContext context = FacesContext.getCurrentInstance();
        boolean valido = true;

        // ---- Validaciones básicas ----
        if (vacio(nombre) || vacio(primerApellido) || vacio(segundoApellido)
                || vacio(correo) || vacio(telefono) || vacio(cedula)
                || vacio(usuario) || vacio(contrasena)) {

            context.addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Campos incompletos",
                    "Debe completar todos los campos obligatorios."
            ));
            valido = false;
        }

        if (!vacio(telefono) && !telefono.matches("\\d{8}")) {
            context.addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Teléfono inválido",
                    "Debe contener exactamente 8 dígitos numéricos."
            ));
            valido = false;
        }

        if (!vacio(correo) && !correo.matches("^[^@]+@[^@]+\\.[^@]+$")) {
            context.addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Correo inválido",
                    "Formato incorrecto (ej: usuario@dominio.com)."
            ));
            valido = false;
        }

        if (!contrasena.equals(confirmarContrasena)) {
            context.addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Contraseñas no coinciden",
                    "Debe escribir la misma contraseña."
            ));
            valido = false;
        }

        if (contrasena.length() < 8 ||
                !contrasena.matches(".*[A-Za-z].*") ||
                !contrasena.matches(".*\\d.*")) {

            context.addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Contraseña insegura",
                    "Debe tener mínimo 8 caracteres con letras y números."
            ));
            valido = false;
        }

        if (!valido) return null;

        // ==== GUARDAR EN BD ====
        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            // 1) Cifrar contraseña
            String hash = BCrypt.hashpw(contrasena, BCrypt.gensalt());

            // 2) Crear EntityManager
            emf = Persistence.createEntityManagerFactory("ProyectoComponentes");
            em = emf.createEntityManager();
            em.getTransaction().begin();

            // 3) Crear el objeto UsuarioTO y llenarlo con los datos del formulario
            UsuarioTO u = new UsuarioTO();
            u.setNombre(nombre);
            u.setSegundoNombre(segundoNombre);
            u.setApellido1(primerApellido);
            u.setApellido2(segundoApellido);
            u.setEmail(correo);
            u.setTelefono(telefono);
            u.setUsuario(usuario);
            u.setActive(true);
            if (!vacio(cedula)) {
                try {
                    u.setCedula(Long.parseLong(cedula));
                } catch (NumberFormatException ex) {
                    context.addMessage(null, new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Cédula inválida",
                            "La cédula debe ser numérica."
                    ));
                    em.getTransaction().rollback();
                    return null;
                }
            }
            u.setPassword(hash);

            // 4) Asignar rol por defecto (si existe el rol id=1)
            RolUsuarioTO rol = em.find(RolUsuarioTO.class, 1);
            if (rol != null) {
                u.setRol_usuario(rol);
            }

            // 5) Persistir usuario
            em.persist(u);
            em.getTransaction().commit();

            context.addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_INFO,
                    "Registro exitoso",
                    "El usuario ha sido registrado."
            ));

            limpiar();
            
            context.getExternalContext().getRequestMap().put("redirectLogin", true);

            return null;

        } catch (Exception e) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            context.addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Error inesperado",
                    e.getMessage()
            ));
            return null;
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }

    // ===================== MÉTODOS AUXILIARES =====================

    private boolean vacio(String v) {
        return v == null || v.trim().isEmpty();
    }

    private void limpiar() {
        nombre = segundoNombre = primerApellido = segundoApellido = null;
        correo = telefono = cedula = usuario = null;
        contrasena = confirmarContrasena = null;
    }
}
