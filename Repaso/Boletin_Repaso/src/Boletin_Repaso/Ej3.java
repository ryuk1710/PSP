package Boletin_Repaso;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ej3 {
	public static void main(String[] args) throws IOException {

		Scanner sc = new Scanner(System.in);
		List<String> lineas = new ArrayList<>();


		ProcessBuilder info = new ProcessBuilder("cmd", "/c", "tasklist");
		Process s = info.start();
		InputStream salida = s.getInputStream();
		InputStreamReader conversor = new InputStreamReader(salida);
		BufferedReader buffer = new BufferedReader(conversor);

		Boolean condit = false;	
		String linea = "";

		
			int cont = 0;
			while (linea != null) {				
					lineas.add(linea);
				linea = buffer.readLine();
				cont++;
			}

			System.out.println("Lineas en la tasklist: " + cont);
			System.out.println("Quieres que salga la lista entera? (true/false)");
			
				condit = sc.nextBoolean();
				
			

		if(condit) {
			for (String l : lineas) {
				System.out.println(l);
			}
			sc.close();
		}
	}
}
