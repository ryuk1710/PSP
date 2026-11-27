package Boletin_Repaso;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Ej4 {
	public static void main(String[] args) throws IOException {
		
		String pala = "";
		int num = (int) (Math.random() * 3) + 1;
		
		switch(num){
		case 1:
			pala = "hostname";
			break;
		case 2:
			pala = "whoami";
			break;
		case 3:
			pala = "ipconfig";
			break;
		}
		
		
		System.out.println("El proceso q se va a ejecutar es el num: " + num);
		List<String> result = Procesos(pala);
		
			for (String l : result) {
				System.out.println(l);
			}
	}
	public static List<String> Procesos(String pala) throws IOException {
		List<String> lineas = new ArrayList<>();

		ProcessBuilder info = new ProcessBuilder("cmd", "/c", pala);
		Process s = info.start();
		InputStream salida = s.getInputStream();
		InputStreamReader conversor = new InputStreamReader(salida);
		BufferedReader buffer = new BufferedReader(conversor);
		String linea = "";
		while (linea != null) {				
			lineas.add(linea);
		linea = buffer.readLine();
	}	
		return lineas;
	}
}
