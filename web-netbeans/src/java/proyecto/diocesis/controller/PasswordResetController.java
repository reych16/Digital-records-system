package proyecto.diocesis.controller;

import java.io.Serializable;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;

import diocesis.servicio.ServicioUsuarioDao;

@ManagedBean(name = "passwordResetController")
@SessionScoped
public class PasswordResetController implements Serializable {

    private static final long serialVersionUID = 1L;

    private String email;

    private String token;
    private String nuevaContrasena;
    private String confirmarContrasena;

    private final ServicioUsuarioDao servicioUsuario = new ServicioUsuarioDao();

    public String generarToken() {
    FacesContext fc = FacesContext.getCurrentInstance();

    System.out.println(">>> ENTRE A generarToken(), email=" + email);

    if (email == null || email.trim().isEmpty()) {
        fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                "El correo es obligatorio", ""));
        return null;
    }

    String tokenGenerado = servicioUsuario.generarTokenRecuperacionPorEmail(email.trim(), 15);
    System.out.println(">>> tokenGenerado=" + tokenGenerado);

    if (tokenGenerado == null) {
        fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                "No se encontró el correo o no se pudo generar token", ""));
        return null;
    }

    this.token = tokenGenerado;

    // ✅ Navegación JSF (IMPORTANTE el / al inicio)
    return "/resetContrasena.xhtml?faces-redirect=true";
}


    public String resetearContrasena() {
    FacesContext fc = FacesContext.getCurrentInstance();

    try {
        if (token == null || token.trim().isEmpty()) {
            fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Error", "Ingresá el token."));
            return null;
        }

        if (nuevaContrasena == null || confirmarContrasena == null ||
            !nuevaContrasena.equals(confirmarContrasena)) {
            fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Error", "La nueva contraseña y la confirmación no coinciden."));
            return null;
        }

        boolean ok = servicioUsuario.resetPasswordConToken(token.trim(), nuevaContrasena);

        if (!ok) {
            fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Error", "Token inválido o expirado."));
            return null; // ⛔ NO navega
        }

        // ✅ AQUÍ ES DONDE VA
        fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
                "Listo", "Contraseña restablecida. Ya podés iniciar sesión."));

        // limpiar sesión
        this.token = null;
        this.nuevaContrasena = null;
        this.confirmarContrasena = null;
        this.email = null;

        return "index?faces-redirect=true"; // 👈 AQUÍ MISMO

    } catch (Exception e) {
        e.printStackTrace();
        fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                "Error", "Ocurrió un error restableciendo la contraseña."));
        return null;
    }
}

    // Getters/Setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getNuevaContrasena() { return nuevaContrasena; }
    public void setNuevaContrasena(String nuevaContrasena) { this.nuevaContrasena = nuevaContrasena; }

    public String getConfirmarContrasena() { return confirmarContrasena; }
    public void setConfirmarContrasena(String confirmarContrasena) { this.confirmarContrasena = confirmarContrasena; }
}
