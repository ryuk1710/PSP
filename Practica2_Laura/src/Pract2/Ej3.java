package Pract2;
	import java.io.BufferedReader;
	import java.io.InputStreamReader;
public class Ej3 {

//	3) Muestra la fecha del sistema llamando desde java al proceso adecuado
	
	    public static void main(String[] args) throws Exception {

	        // Ejecutamos el comando date de Windows
	        ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "date");

	        // Iniciamos el proceso
	        Process proceso = pb.start();

	        // Preparamos un lector para recoger la salida
	        BufferedReader br = new BufferedReader(
	                new InputStreamReader(proceso.getInputStream())
	        );

	        // Mostramos la fecha
	        String linea;
	        while ((linea = br.readLine()) != null) {
	            System.out.println(linea);
	        }
	    }
	}

