package Pract2;
import java.io.BufferedReader;
	import java.io.InputStreamReader;
public class Ej6 {
	
	//6) Cuenta las líneas que devuelve ipconfig. Muestra al final: Total de líneas: X
	
	    public static void main(String[] args) throws Exception {

	        // Ejecutamos ipconfig
	        ProcessBuilder pb = new ProcessBuilder(
	                "cmd", "/c", "ipconfig"
	        );

	        Process proceso = pb.start();

	        // Leemos la salida del proceso
	        BufferedReader br = new BufferedReader(
	                new InputStreamReader(proceso.getInputStream())
	        );
	        
	        String linea;
	        int contador = 0;

	        // Contamos cada línea que devuelve ipconfig
	        while ((linea = br.readLine()) != null) {
	            contador++;
	        }

	        // Mostramos el número total de líneas
	        System.out.println("Total de líneas: " + contador);
	    }
	}

