package Pract2;
import java.io.BufferedReader;
	import java.io.InputStreamReader;
	import java.util.Scanner;
	
//8) Muestra en menú con distintas opciones. Opciones menú:
//	1. hostname
//	2. whoami
//	3. date
//	4. time
//	5. salir
	
public class Ej8 {
	

	    public static void main(String[] args) throws Exception {

	        Scanner teclado = new Scanner(System.in);
	        int opcion;

	        do {
	            // Mostramos el menú
	            System.out.println("\n--- MENÚ ---");
	            System.out.println("1. hostname");
	            System.out.println("2. whoami");
	            System.out.println("3. date");
	            System.out.println("4. time");
	            System.out.println("5. salir");
	            System.out.print("Elige una opción: ");

	            opcion = teclado.nextInt();

	            String comando = "";

	            // Dependiendo de la opción elegida,
	            // seleccionamos el comando correspondiente
	            switch (opcion) {
	                case 1:
	                    comando = "hostname";
	                    break;

	                case 2:
	                    comando = "whoami";
	                    break;

	                case 3:
	                    comando = "date /t";
	                    break;

	                case 4:
	                    comando = "time /t";
	                    break;

	                case 5:
	                    System.out.println("Saliendo...");
	                    break;

	                default:
	                    System.out.println("Opción no válida.");
	            }

	            // Si no hemos elegido salir, ejecutamos el comando
	            if (opcion >= 1 && opcion <= 4) {

	                ProcessBuilder pb = new ProcessBuilder("cmd", "/c", comando);

	                Process proceso = pb.start();

	                BufferedReader br = new BufferedReader(
	                        new InputStreamReader(proceso.getInputStream())
	                );

	                String linea;

	                // Mostramos el resultado del comando
	                while ((linea = br.readLine()) != null) {
	                    System.out.println(linea);
	                }
	            }

	        } while (opcion != 5);

	        teclado.close();
	    }
	}
