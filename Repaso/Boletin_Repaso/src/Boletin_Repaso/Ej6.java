package Boletin_Repaso;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ej6 {
	public static int Procesos(String palabra) throws IOException {
		List<String> lineas = new ArrayList<>();
		int cont = 0;
		

		ProcessBuilder info = new ProcessBuilder("cmd", "/c", "tasklist");
		Process s = info.start();
		InputStream salida = s.getInputStream();
		InputStreamReader conversor = new InputStreamReader(salida);
		BufferedReader buffer = new BufferedReader(conversor);
		String linea = "";
		while (linea != null) {				
			lineas.add(linea);
			if(linea.contains(palabra)) {
				cont++;
			}
		linea = buffer.readLine();
	}	
		return cont;
	}
	public static void main(String[] args) throws IOException {
		String palabra = "";
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Que proceso quieres buscar? ");
		palabra = sc.nextLine().toLowerCase();
		
		int result = Procesos(palabra);
		System.out.println("Proceso buscado: " + palabra);
		if(result != 0) {
			System.out.println("El proceso se esta ejecutando");
			System.out.println("Numero de estancias: " + result);
			if (result > 1) {
				System.out.println("Hay varias instancias abiertas");
				
			}else {
				System.out.println("Solo hay una instancia");
			}
		}else {
			System.out.println("El proceso no está en ejecucion");
		}
		
		sc.close();

		
	}

}
