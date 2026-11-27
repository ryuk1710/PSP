package Examen;

import java.io.IOException;

public class Ej1 {
public static void main(String[] args) throws IOException {
	long pid ;
	ProcessBuilder p = new ProcessBuilder("calc.exe");
	
	Process pr = p.start();
	pid = pr.pid();
	
	
	System.out.println("Estoy lanzando la calculadora con el PID: " + pid);
}
}
