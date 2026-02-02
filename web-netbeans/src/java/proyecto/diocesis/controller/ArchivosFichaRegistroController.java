package proyecto.diocesis.controller;



import diocesis.modelo.ArchivosFichaRegistroTO;
import diocesis.modelo.FichaRegistroTO;
import diocesis.servicio.ServicioArchivosFichaRegistroDao;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.model.file.UploadedFile;

@ManagedBean(name = "archivosFichaRegistroController")
@ViewScoped
public class ArchivosFichaRegistroController implements Serializable {

    private static final long serialVersionUID = 1L;

    // ✅ RUTA FÍSICA ACTUALIZADA (Mac)
    private static final String RUTA_CARPETA_FISICA =
            "/Users/reyvn/Desktop/ProyectoFinal/ProyectoComponentesWeb/web/resources/archivos/";

    ServicioArchivosFichaRegistroDao servicio = new ServicioArchivosFichaRegistroDao();

    private List<ArchivosFichaRegistroTO> listaArchivos;

    private String nombreArchivoUsuario;
    private UploadedFile archivoSubir;
    private Long fichaIdSeleccionada;

    public void cargarArchivos(Long fichaId) {
        listaArchivos = servicio.findByFichaId(fichaId);
    }

    public List<ArchivosFichaRegistroTO> getListaArchivos() {
        return listaArchivos;
    }

    public UploadedFile getArchivoSubir() {
        return archivoSubir;
    }

    public void setArchivoSubir(UploadedFile archivoSubir) {
        this.archivoSubir = archivoSubir;
    }

    public Long getFichaIdSeleccionada() {
        return fichaIdSeleccionada;
    }

    public void setFichaIdSeleccionada(Long fichaIdSeleccionada) {
        this.fichaIdSeleccionada = fichaIdSeleccionada;
    }

    public String getNombreArchivoUsuario() {
        return nombreArchivoUsuario;
    }

    public void setNombreArchivoUsuario(String nombreArchivoUsuario) {
        this.nombreArchivoUsuario = nombreArchivoUsuario;
    }

    public void prepararSubida(Long fichaId) {
        this.fichaIdSeleccionada = fichaId;
        this.nombreArchivoUsuario = null;
        this.archivoSubir = null;
    }

    public void subirArchivoConNombre() {
        System.out.println("Método subirArchivoConNombre ejecutado");

        if (archivoSubir == null) {
            System.out.println("archivoSubir es null");
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Debe seleccionar un archivo.", null));
            return;
        }

        if (fichaIdSeleccionada == null) {
            System.out.println("fichaIdSeleccionada es null");
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "No hay ficha seleccionada.", null));
            return;
        }

        if (nombreArchivoUsuario == null || nombreArchivoUsuario.trim().isEmpty()) {
            System.out.println("nombreArchivoUsuario es null o vacío");
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Debe ingresar el nombre del archivo.", null));
            return;
        }

        try {
            String nombreUnico = System.currentTimeMillis() + "_" + archivoSubir.getFileName();

            // ✅ crear carpeta si no existe
            Files.createDirectories(Paths.get(RUTA_CARPETA_FISICA));

            String rutaCompleta = RUTA_CARPETA_FISICA + java.io.File.separator + nombreUnico;

            System.out.println("Guardando archivo en: " + rutaCompleta);

            Files.copy(
                    archivoSubir.getInputStream(),
                    Paths.get(rutaCompleta),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );

            // Guardar en BD la ruta relativa para mostrarlo desde /resources
            ArchivosFichaRegistroTO archivoBD = new ArchivosFichaRegistroTO();
            archivoBD.setRutaArchivo("resources/archivos/" + nombreUnico);
            archivoBD.setNombreArchivo(nombreArchivoUsuario);

            FichaRegistroTO ficha = new FichaRegistroTO();
            ficha.setId(fichaIdSeleccionada);
            archivoBD.setFichaRegistro(ficha);

            System.out.println("fichaIdSeleccionada: " + fichaIdSeleccionada);
            System.out.println("nombreArchivoUsuario: " + nombreArchivoUsuario);

            servicio.save(archivoBD);

            cargarArchivos(fichaIdSeleccionada);

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Archivo subido correctamente.", null));

        } catch (Exception e) {
            e.printStackTrace();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al subir el archivo: " + e.getMessage(), null));
        }
    }

    public void eliminarArchivo(ArchivosFichaRegistroTO archivo) {
        if (archivo == null || archivo.getId() == null) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Archivo inválido.", null));
            return;
        }

        try {
            // 1) Borrar archivo físico
            String rutaRelativa = archivo.getRutaArchivo(); // resources/archivos/xxx.ext

            String nombreFisico = rutaRelativa;
            if (nombreFisico != null) {
                // quitar "resources/archivos/" si viene así
                nombreFisico = nombreFisico.replace("resources/archivos/", "").replace("\\", "/");
            }

            if (nombreFisico != null && !nombreFisico.trim().isEmpty()) {
                Path path = Paths.get(RUTA_CARPETA_FISICA, nombreFisico);
                Files.deleteIfExists(path);
                System.out.println("Archivo físico eliminado: " + path.toString());
            }

            // 2) Borrar registro en BD
            servicio.delete(archivo);

            // 3) Recargar lista
            if (fichaIdSeleccionada != null) {
                cargarArchivos(fichaIdSeleccionada);
            }

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Archivo eliminado correctamente.", null));

        } catch (Exception e) {
            e.printStackTrace();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al eliminar: " + e.getMessage(), null));
        }
    }
}