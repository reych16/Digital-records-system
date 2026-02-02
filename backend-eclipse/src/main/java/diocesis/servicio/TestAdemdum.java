package diocesis.servicio;

import java.time.LocalDate;

import diocesis.modelo.FichaRegistroTO;
import diocesis.modelo.GastoSaludTO;
import diocesis.modelo.GastoViviendaTO;
import diocesis.modelo.ObservacionesEntrevistaTO;
import diocesis.modelo.OtroGastoTO;
import diocesis.modelo.RecomendacionEntrevistaTO;
import diocesis.modelo.ServicioPublicoTO;
import diocesis.modelo.TipoGastoSalud;
import diocesis.modelo.TipoGastoVivienda;
import diocesis.modelo.TipoServicioPublico;

public class TestAdemdum {

	   /* public static void main(String[] args) {

	        ServicioGastoDAO servicio = new ServicioGastoDAO();
	        ServicioFichaRegistroDao fichaDAO = new ServicioFichaRegistroDao();

	        // ===============================
	        // 0. CARGAR FICHA EXISTENTE
	        // ===============================
	        FichaRegistroTO ficha = fichaDAO.findByNumero(1234);

	        if (ficha == null) {
	            System.out.println("❌ Error: La ficha NO existe.");
	            return;
	        }

	        // ===============================
	        // 1. SERVICIO PÚBLICO
	        // ===============================
	        ServicioPublicoTO s1 = new ServicioPublicoTO();
	        s1.setFecha(LocalDate.now());
	        s1.setMonto(9500);
	        s1.setTipo(TipoServicioPublico.ELECTRICIDAD);
	        s1.setFicha(ficha);
	        servicio.save(s1);

	        // ===============================
	        // 2. GASTO DE VIVIENDA
	        // ===============================
	        GastoViviendaTO gV = new GastoViviendaTO();
	        gV.setFecha(LocalDate.now());
	        gV.setMonto(23000);
	        gV.setTipo(TipoGastoVivienda.ALQUILER);
	        gV.setFicha(ficha);
	        servicio.save(gV);

	        // ===============================
	        // 3. GASTO DE SALUD
	        // ===============================
	        GastoSaludTO gS = new GastoSaludTO();
	        gS.setFecha(LocalDate.now());
	        gS.setMonto(12000);
	        gS.setTipo(TipoGastoSalud.MEDICAMENTO);
	        gS.setFicha(ficha);
	        servicio.save(gS);

	        // ===============================
	        // 4. OTROS GASTOS
	        // ===============================
	        OtroGastoTO otros = new OtroGastoTO();
	        otros.setFecha(LocalDate.now());
	        otros.setMonto(5000);
	        otros.setDescripcionLibre("Compra de útiles");
	        otros.setFicha(ficha);
	        servicio.save(otros);

	        System.out.println("\n✔ Inserciones completas asociadas a la ficha #112.");
	    }*/
		public static void main(String[] args) {

		    // ===============================
		    // 0. Cargar la ficha
		    // ===============================
		   /* ServicioFichaRegistroDao fichaDAO = new ServicioFichaRegistroDao();
		    FichaRegistroTO ficha = fichaDAO.findByNumero(95);

		    if (ficha == null) {
		        System.out.println("❌ Error: la ficha NO existe.");
		        return;
		    }

		    System.out.println("✔ Ficha encontrada: #" + ficha.getFichaNumero());


		    // ===============================
		    // 1. Crear OBSERVACIÓN
		    // ===============================
		    ObservacionesEntrevistaTO obs = new ObservacionesEntrevistaTO();
		    obs.setObservaciones("El solicitante presenta mejoría, seguimiento programado.");
		   // obs.setFecha(new Date()); // <── ahora usa java.util.Date
		    obs.setFichaRegistro(ficha);


		    // ===============================
		    // 2. Crear RECOMENDACIÓN
		    // ===============================
		    RecomendacionEntrevistaTO rec = new RecomendacionEntrevistaTO();
		    rec.setRecomendada(true);
		    rec.setFecha(new Date());   // <── cambiado LocalDate → Date
		    rec.setFichaRegistro(ficha);


		    // ===============================
		    // 3. Crear GASTO
		    // ===============================
		    GastoViviendaTO gasto = new GastoViviendaTO();
		    gasto.setFecha(new Date());  // <── cambiado LocalDate → Date
		    gasto.setMonto(23000);
		    gasto.setTipo(TipoGastoVivienda.ALQUILER);
		    gasto.setFicha(ficha);


		    // ===============================
		    // 4. Crear instancia del DAO real
		    // ===============================
		    ServicioGastoDAO servicioGastoDAO = new ServicioGastoDAO();
		    ServicioGastoDAO.RegistroEntrevistaDAO regDao =
		            servicioGastoDAO.new RegistroEntrevistaDAO();


		    // ===============================
		    // 5. Ejecutar la transacción unificada
		    // ===============================
		    regDao.saveAllEnUnaTransaccion(
		            obs,
		            rec,
		            gasto
		    );

		    System.out.println("\n🎉 Todo se guardó correctamente en UNA transacción.");*/
		}
		}