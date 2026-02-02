/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package proyecto.diocesis.controller;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import diocesis.modelo.RolUsuarioTO;
import diocesis.modelo.UsuarioTO;
import diocesis.servicio.ServicioRolDao;
import diocesis.servicio.ServicioUsuarioDao;

/**
 *
 * @author sques
 */
@ManagedBean(name = "loginController")
@SessionScoped
public class LoginController implements Serializable {

    private UsuarioTO usuarioTO = new UsuarioTO();
    List<UsuarioTO> listaUsuarioTO = new ArrayList<UsuarioTO>();
    private ServicioUsuarioDao objServicioUsuario = new ServicioUsuarioDao();
    private UsuarioTO selectedUsuario;
    private List<RolUsuarioTO> listaRoles = new ArrayList<>();
    private ServicioRolDao objServicioRol = new ServicioRolDao();

    public LoginController() {
    }

    @PostConstruct
    public void init() {
        cargarUsuarios();
        cargarRoles();
    }

    public void cargarUsuarios() {
        this.listaUsuarioTO = objServicioUsuario.getUsers();
        System.out.println("Usuarios cargados: " + (listaUsuarioTO != null ? listaUsuarioTO.size() : "null"));
    }

    public void cargarRoles() {
        this.listaRoles = objServicioRol.getAll();
        System.out.println("Roles cargados: " + (listaRoles != null ? listaRoles.size() : "null"));
    }

    public void cambiarEstadoUsuario(UsuarioTO u) {
        boolean ok = objServicioUsuario.actualizarEstadoUsuario(u.getCedula(), u.isActive());

        if (ok) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,
                            "Éxito", "Estado actualizado para cédula: " + u.getCedula()));
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "No se pudo actualizar el estado."));

            // Revertir visualmente si falló
            u.setActive(!u.isActive());
        }
    }

    public void ingresar() {

        ServicioUsuarioDao servicioUsuario = new ServicioUsuarioDao();

        // Llamada al nuevo método login()
        UsuarioTO usuarioTORetorno = servicioUsuario.login(this.getUsuarioTO().getCedula(),
                this.getUsuarioTO().getPassword());

        if (usuarioTORetorno != null) {
            this.usuarioTO = usuarioTORetorno;

            this.listaUsuarioTO = servicioUsuario.getUsers();

            this.redireccionar("/mostrarExpedientes.xhtml");
        } else {
            FacesContext.getCurrentInstance().addMessage(
                    "sticky-key",
                    new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Campos inválidos o usuario inactivo",
                            "La clave o cédula no corresponden a un usuario activo"));
        }
    }

    public void cerrarSesion() {
        try {
            FacesContext facesContext = FacesContext.getCurrentInstance();
            HttpServletRequest request
                    = (HttpServletRequest) facesContext.getExternalContext().getRequest();

            // 🔥 Invalidar sesión
            request.getSession().invalidate();

            // 🔁 Redirigir al login
            facesContext.getExternalContext()
                    .redirect(request.getContextPath() + "/index.xhtml");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

public void cambiarRolUsuario(UsuarioTO u) {
    if (u == null || u.getId() == null || u.getRol_usuario() == null || u.getRol_usuario().getId() == null) {
        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage(FacesMessage.SEVERITY_WARN, "Atención", "Debe seleccionar un rol válido."));
        return;
    }

    Integer rolId = u.getRol_usuario().getId(); // <-- viene del select
    boolean ok = objServicioUsuario.actualizarRolUsuario(u.getId(), rolId);

    if (ok) {
        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage(FacesMessage.SEVERITY_INFO, "Éxito",
                "Rol actualizado para cédula: " + u.getCedula()));
    } else {
        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error",
                "No se pudo actualizar el rol."));
    }

    // opcional pero recomendado para que quede 100% sincronizado con DB:
    cargarUsuarios();
}


    public void redireccionar(String ruta) {

        HttpServletRequest request;
        try {
            request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            FacesContext.getCurrentInstance().getExternalContext().redirect(request.getContextPath() + ruta);
        } catch (Exception e) {

        }
    }

    public void openNew() {
        this.selectedUsuario = new UsuarioTO();
    }

    public UsuarioTO getUsuarioTO() {
        return usuarioTO;
    }

    public void setUsuarioTO(UsuarioTO usuarioTO) {
        this.usuarioTO = usuarioTO;
    }

    public List<UsuarioTO> getListaUsuarioTO() {
        return listaUsuarioTO;
    }

    public void setListaUsuarioTO(List<UsuarioTO> listaUsuarioTO) {
        this.listaUsuarioTO = listaUsuarioTO;
    }

    public ServicioUsuarioDao getObjServicioUsuario() {
        return objServicioUsuario;
    }

    public void setObjServicioUsuario(ServicioUsuarioDao objServicioUsuario) {
        this.objServicioUsuario = objServicioUsuario;
    }

    public UsuarioTO getSelectedUsuario() {
        return selectedUsuario;
    }

    public void setSelectedUsuario(UsuarioTO selectedUsuario) {
        this.selectedUsuario = selectedUsuario;
    }

    public List<RolUsuarioTO> getListaRoles() {
        return listaRoles;
    }

    public void setListaRoles(List<RolUsuarioTO> listaRoles) {
        this.listaRoles = listaRoles;
    }

    public ServicioRolDao getObjServicioRol() {
        return objServicioRol;
    }

    public void setObjServicioRol(ServicioRolDao objServicioRol) {
        this.objServicioRol = objServicioRol;
    }
    
    

}
