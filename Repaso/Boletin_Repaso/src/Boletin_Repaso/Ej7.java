package Boletin_Repaso;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Ej7 {
	public static String Procesos() throws IOException {
		ProcessBuilder info = new ProcessBuilder("cmd", "/c", "hostname");
		Process s = info.start();
		InputStream salida = s.getInputStream();
		InputStreamReader conversor = new InputStreamReader(salida);
		BufferedReader buffer = new BufferedReader(conversor);
		String linea = buffer.readLine();

		return linea;
	}

	public static void main(String[] args) throws IOException {
		String nombre = "";
		int cont = 0;

		nombre = Procesos();
		System.out.println("Nombre de el dispositivo: " + nombre);
		char[] letras = nombre.toCharArray();
		for (char c : letras) {
			cont++;
		}
		System.out.println("El numero de caracteres " + cont);

	}

}
