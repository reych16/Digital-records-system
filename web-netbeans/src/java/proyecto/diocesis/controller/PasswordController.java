package proyecto.diocesis.controller;

import java.io.Serializable;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;

import diocesis.modelo.UsuarioTO;
import diocesis.servicio.ServicioUsuarioDao;

@ManagedBean(name = "passwordController")
@SessionScoped
public class PasswordController implements Serializable {

    private static final long serialVersionUID = 1L;

    private String contrasenaActual;
    private String nuevaContrasena;
    private String confirmarContrasena;

    private final ServicioUsuarioDao servicioUsuario = new ServicioUsuarioDao();

    public String cambiarContrasena() {
    FacesContext fc = FacesContext.getCurrentInstance();

    try {
        if (nuevaContrasena == null || !nuevaContrasena.equals(confirmarContrasena)) {
            fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Error", "La nueva contraseña y la confirmación no coinciden."));
            return null;
        }

        LoginController login = (LoginController) fc.getApplication()
                .evaluateExpressionGet(fc, "#{loginController}", LoginController.class);

        UsuarioTO user = (login != null) ? login.getUsuarioTO() : null;

        if (user == null || user.getId() == null) {
            fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Error", "No hay sesión activa. Inicie sesión de nuevo."));
            return "index?faces-redirect=true";
        }

        boolean ok = servicioUsuario.cambiarPasswordBCrypt(user.getId(), contrasenaActual, nuevaContrasena);

        if (!ok) {
            fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Error", "La contraseña actual no es correcta."));
            return null;
        }

        contrasenaActual = null;
        nuevaContrasena = null;
        confirmarContrasena = null;

        fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
                "Listo", "Contraseña actualizada correctamente."));

        return null; // ✅ SIN WARNING (o cambia a index?faces-redirect=true)

    } catch (Exception e) {
        e.printStackTrace();
        fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                "Error", "Ocurrió un error cambiando la contraseña."));
        return null;
    }
}


    // Getters/Setters
    public String getContrasenaActual() { return contrasenaActual; }
    public void setContrasenaActual(String contrasenaActual) { this.contrasenaActual = contrasenaActual; }

    public String getNuevaContrasena() { return nuevaContrasena; }
    public void setNuevaContrasena(String nuevaContrasena) { this.nuevaContrasena = nuevaContrasena; }

    public String getConfirmarContrasena() { return confirmarContrasena; }
    public void setConfirmarContrasena(String confirmarContrasena) { this.confirmarContrasena = confirmarContrasena; }
}
