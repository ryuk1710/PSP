package Pract2;

//2) Abre un navegador desde un programa java. Debes llamar al cmd desde el
//programa java con el el comando específico

public class Ej2 {
	    public static void main(String[] args) throws Exception {

	        // Ejecutamos cmd mediante ProcessBuilder
	        // "start" abre el navegador predeterminado
	        ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "start chrome");

	        // Iniciamos el proceso
	        pb.start();
	    }
	}


