package Pract2;

//4) Abre desde java la página de youtube. Pista: son en el ProcessBuilder 4
//parámetros en lugar de 3: programa, /c, instrucción inicio, web

public class Ej4 {
	
	    public static void main(String[] args) throws Exception {

	        // Abrimos cmd y utilizamos el comando start
	        // Los 4 parámetros son:
	        // cmd, /c, start, dirección web
	        ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "start", "https://www.youtube.com");

	        // Ejecutamos el proceso
	        pb.start();
	    }
	}

