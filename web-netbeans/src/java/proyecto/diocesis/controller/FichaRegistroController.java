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
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import diocesis.modelo.FichaRegistroTO;
import diocesis.servicio.ServicioFichaRegistroDao;

/**
 *
 * @author sques
 */

@ManagedBean(name = "fichaController")
//@ViewScoped
public class FichaRegistroController implements Serializable {

    private FichaRegistroTO fichaRegistroTO = new FichaRegistroTO();
    private List<FichaRegistroTO> listaFichaTO = new ArrayList<FichaRegistroTO>();
    private ServicioFichaRegistroDao objServicioFicha = new ServicioFichaRegistroDao();
    private FichaRegistroTO selectedFicha;
    
    
    @PostConstruct
    public void init() {
        cargarFichas(); // Cargar datos al iniciar
    }

public void cargarFichas() {
        ServicioFichaRegistroDao servicioFicha = new ServicioFichaRegistroDao();
        this.listaFichaTO = servicioFicha.obtenerRegistros();

        // ---------------------------
        // LOG DE FICHAS CARGADAS
        // ---------------------------
        System.out.println("Total fichas cargadas: " + listaFichaTO.size());

        for (FichaRegistroTO f : listaFichaTO) {
            System.out.println(
                "Ficha: " + f.getFichaNumero() +
                " | Solicitante: " + 
                (f.getSolicitante() != null ? f.getSolicitante().getIdentificacion() : "NULL") +
                " | Parroquia: " + 
                (f.getParroquia() != null ? f.getParroquia().getNombreParroquia() : "NULL")
            );
        }
    }
    
    public void verFichas(){
        cargarFichas();
    }


    public FichaRegistroTO getFichaRegistroTO() {
        return fichaRegistroTO;
    }

    public void setFichaRegistroTO(FichaRegistroTO fichaRegistroTO) {
        this.fichaRegistroTO = fichaRegistroTO;
    }

    public List<FichaRegistroTO> getListaFichaTO() {
        return listaFichaTO;
    }

    public void setListaFichaTO(List<FichaRegistroTO> listaFichaTO) {
        this.listaFichaTO = listaFichaTO;
    }

    public ServicioFichaRegistroDao getObjServicioFicha() {
        return objServicioFicha;
    }

    public void setObjServicioFicha(ServicioFichaRegistroDao objServicioFicha) {
        this.objServicioFicha = objServicioFicha;
    }

    public FichaRegistroTO getSelectedFicha() {
        return selectedFicha;
    }

    public void setSelectedFicha(FichaRegistroTO selectedFicha) {
        this.selectedFicha = selectedFicha;
    }
    
}
