package diocesis.servicio;
 
import java.util.Scanner;
 
public class TestMostrarRegistros {
 

	 public static void main(String[] args) {
	        ServicioFichaRegistroDao servicio = new ServicioFichaRegistroDao();
	        Scanner scanner = new Scanner(System.in);

	        System.out.println("Seleccione una opción:");
	        System.out.println("1. Mostrar todos los registros");
	        System.out.println("2. Buscar por cédula");
	        int opcion = Integer.parseInt(scanner.nextLine());

	        switch (opcion) {
	            case 1:
	                //servicio.mostrarTodosRegistros();
	                break;
	            case 2:
	                System.out.println("Ingrese la cédula del solicitante:");
	                long cedula = Long.parseLong(scanner.nextLine());
	                servicio.mostrarRegistrosPorCedula(cedula);
	                break;
	            default:
	                System.out.println("Opción no válida.");
	        }

	        scanner.close();
	    }
	}
