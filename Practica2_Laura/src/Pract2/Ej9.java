package Pract2;
import java.io.BufferedReader;
	import java.io.InputStreamReader;
//	9) Crea un programa que ejecute 2 comandos seguidos, hostname y whoami y
//	muestre la salida por separado (primero una, siguiente línea otra)

public class Ej9 {
	

	    public static void main(String[] args) throws Exception {

	        // Ejecutamos el comando hostname
	        ProcessBuilder pb1 = new ProcessBuilder(
	                "cmd", "/c", "hostname"
	        );

	        Process proceso1 = pb1.start();

	        BufferedReader br1 = new BufferedReader(
	                new InputStreamReader(proceso1.getInputStream())
	        );

	        // Mostramos la salida de hostname
	        String linea1;
	        while ((linea1 = br1.readLine()) != null) {
	            System.out.println(linea1);
	        }
	        // Ejecutamos el comando whoami
	        ProcessBuilder pb2 = new ProcessBuilder("cmd", "/c", "whoami");

	        Process proceso2 = pb2.start();

	        BufferedReader br2 = new BufferedReader(
	                new InputStreamReader(proceso2.getInputStream())
	        );

	        // Mostramos la salida
	        String linea2;
	        while ((linea2 = br2.readLine()) != null) {
	            System.out.println(linea2);
	        }
	    }
	}

