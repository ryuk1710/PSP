package Examen;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ej3 {
	public static void main(String[] args) throws IOException, InterruptedException {
		String linea = "";
		ProcessBuilder p = new ProcessBuilder("cmd","/c","ping google.com");
		Process pr = p.start();		
		BufferedReader br = new BufferedReader( new InputStreamReader(pr.getInputStream()));
		while (linea != null) {

		linea = br.readLine();
		System.out.println(linea);
		
		}
		System.out.println("El codigo de salida es: " + pr.waitFor());
		
	}

}
