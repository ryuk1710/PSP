package Pract2;
import java.io.BufferedReader;
	import java.io.InputStreamReader;

	//	10) Crea un programa Java que ejecute el comando tasklist y busque si existe
//	un proceso llamado notepad.exe. Si existe debe mostrar el mensaje “El bloc de notas
//	está en ejecución” y “El número de instancias es X” (siendo X el número de
//	instancias). En caso contrario, debe de mostrar el mensaje “El bloc de notas no está
//	en ejecución”
	
public class Ej10 {
	

	    public static void main(String[] args) throws Exception {

	        // Ejecutamos el comando tasklist para obtener
	        // los procesos que están actualmente en ejecución
	        ProcessBuilder pb = new ProcessBuilder(
	                "cmd", "/c", "tasklist"
	        );

	        Process proceso = pb.start();

	        // Leemos la salida del comando
	        BufferedReader br = new BufferedReader(
	                new InputStreamReader(proceso.getInputStream())
	        );

	        String linea;

	        // Variable para contar las instancias de notepad.exe
	        int instancias = 0;

	        // Recorremos todas las líneas de tasklist
	        while ((linea = br.readLine()) != null) {

	            // Comprobamos si la línea corresponde a notepad.exe
	            if (linea.toLowerCase().startsWith("notepad.exe")) {
	           
	                instancias++;
	            }
	        }
	        
	        // Mostramos el resultado
	        
	        if (instancias > 0) {
	            System.out.println("El bloc de notas está en ejecución");
	            System.out.println("El número de instancias es " + instancias);
	        } else {
	            System.out.println("El bloc de notas no está en ejecución");
	        }
	    }
	}

