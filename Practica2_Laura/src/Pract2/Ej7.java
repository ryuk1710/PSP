package Pract2;
import java.io.BufferedReader;
	import java.io.InputStreamReader;
public class Ej7 {
	//7) Ejecuta ipconfig y muestra SOLO las líneas que tengan la palabra IPv4
	    public static void main(String[] args) throws Exception {

	        // Ejecutamos ipconfig
	        ProcessBuilder pb = new ProcessBuilder(
	                "cmd", "/c", "ipconfig"
	        );

	        Process proceso = pb.start();

	        // Leemos la salida
	        BufferedReader br = new BufferedReader(
	                new InputStreamReader(proceso.getInputStream())
	        );

	        String linea;

	        // Recorremos todas las líneas
	        while ((linea = br.readLine()) != null) {

	            // Comprobamos si contiene la palabra IPv4
	            if (linea.contains("IPv4")) {
	                System.out.println(linea);
	            }
	        }
	    }
	}

