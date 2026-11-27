package Pract2;
import java.io.InputStreamReader;
import java.io.BufferedReader;

//1) Crea un programa Java que ejecute el comando whoami y muestre por pantalla
//el nombre del equipo.

public class Ej1 {
	    public static void main(String[] args) throws Exception {

	        // Creamos el proceso para ejecutar el comando whoami
	        ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "whoami");

	        // Ejecutamos el proceso
	        Process proceso = pb.start();

	        // Leemos la salida del comando
	        BufferedReader br = new BufferedReader(new InputStreamReader(proceso.getInputStream()));

	        // Mostramos el resultado
	        String linea;
	        while ((linea = br.readLine()) != null) {
	            System.out.println(linea);
	        }
	    }
	}
