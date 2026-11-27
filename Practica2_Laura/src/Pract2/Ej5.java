package Pract2;
import java.io.BufferedReader;
	import java.io.InputStreamReader;
import java.util.Iterator;
	
//	5) Muestra las 10 primeras líneas del resultado del comando ipconfig indicando
//	todo el rato en qué linea te encuentras:
	
public class Ej5 {
	

	    public static void main(String[] args) throws Exception {

	        // Ejecutamos ipconfig
	        ProcessBuilder pb = new ProcessBuilder(
	                "cmd", "/c", "ipconfig"
	        );

	        // Iniciamos el proceso
	        Process proceso = pb.start();

	        // Leemos la salida
	        BufferedReader br = new BufferedReader(
	                new InputStreamReader(proceso.getInputStream())
	        );

	        String linea;
	        int numeroLinea = 0;

	        // Leemos las líneas hasta llegar a 10
	        while ((linea = br.readLine()) != null && numeroLinea < 10) {
	        
	            // Incrementamos el número de línea
	            numeroLinea++;

	            // Mostramos en qué línea estamos
	            System.out.println("Línea " + numeroLinea + ": " + linea);
	        }
	    }
	}
