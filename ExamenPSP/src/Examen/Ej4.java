package Examen;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Ej4 {
	public static void main(String[] args) throws IOException {
		File fl = new File("salida.txt");
		String linea = "";
		PrintWriter pw = new PrintWriter(fl);
		ProcessBuilder p = new ProcessBuilder("cmd","/c","hostname");
		Process pr = p.start();		
		BufferedReader br = new BufferedReader( new InputStreamReader(pr.getInputStream()));
		while (linea != null) {

		linea = br.readLine();
		pw.println(linea);
	
		
		}
		System.out.println("La ruta del archivo es: " + fl.getAbsoluteFile());
		
		
		
		
		
		
		pw.close();
	}

}
