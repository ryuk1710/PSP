package Boletin_Repaso;
import java.io.IOException;
	import java.util.Scanner;
public class Ej9 {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Process proceso = null;
	        int opcion;

	        do {
	            System.out.println("\n===== CONTROL DE PROCESO =====");
	            System.out.println("1. Lanzar Bloc de notas");
	            System.out.println("2. Comprobar estado");
	            System.out.println("3. Mostrar PID");
	            System.out.println("4. Salir");
	            System.out.print("Opción: ");
	            opcion = sc.nextInt();

	            switch (opcion) {
	                case 1:
	                    if (proceso != null && proceso.isAlive()) {
	                        System.out.println("El Bloc de notas ya está lanzado.");
	                    } else {
	                        try {
	                            proceso = new ProcessBuilder("notepad").start();
	                            System.out.println("Bloc de notas lanzado correctamente.");
	                        } catch (IOException e) {
	                            System.out.println("Error al lanzar: " + e.getMessage());
	                        }
	                    }
	                    break;

	                case 2:
	                    if (proceso == null) {
	                        System.out.println("El Bloc de notas no se ha lanzado todavía");
	                    } else if (proceso.isAlive()) {
	                        System.out.println("El Bloc de notas está en ejecución");
	                    } else {
	                        System.out.println("El Bloc de notas ha terminado"  );
	                    }
	                    break;

	                case 3:
	                    if (proceso == null) {
	                        System.out.println("No hay ningún proceso lanzado");
	                    } else {
	                        System.out.println("PID: " + proceso.pid());
	                    }
	                    break;

	                case 4:
	                    System.out.println("Saliendo...");
	                    break;

	                default:
	                    System.out.println("Opción no válida.");
	            }
	        } while (opcion != 4);

	        sc.close();
	    }
	}
