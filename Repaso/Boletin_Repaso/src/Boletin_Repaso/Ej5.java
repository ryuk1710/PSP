package Boletin_Repaso;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ej5 {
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
	public static void main(String[] args) throws IOException {
		
		String pala = "";
		int num = 0;
		Scanner sc = new Scanner(System.in);
		do {
			

		
		System.out.println("\n\n===== HERRAMIENTAS =====\r\n"
				+ "1. ¿Quién soy?\r\n"
				+ "2. ¿Cómo se llama este equipo?\r\n"
				+ "3. ¿Qué hora es?\r\n"
				+ "4. ¿Qué procesos están ejecutándose?\r\n"
				+ "5. Salir");
		System.out.print("Selecciona una opcion: ");
		num = sc.nextInt();
		switch(num) {
		case 1:
			pala = "whoami";
			
			break;
		case 2:
			pala = "hostname";
			
			break;
		case 3:
			pala = "time /t";
			
			break;
		case 4:
			pala = "tasklist";
			
			break;
		case 5:
			break;
		}
		if (num != 5) {
			
		
		List<String> result = Procesos(pala);
		
		for (String l : result) {
			System.out.println(l);
		}
		}
		}while(num != 5);
		sc.close();
	}

}
