package Boletin_Repaso;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;


public class Ej1 {
	public static String Procesos(String pala) throws IOException {

		ProcessBuilder info = new ProcessBuilder("cmd", "/c", pala);
		Process s = info.start();
		InputStream salida = s.getInputStream();
		InputStreamReader conversor = new InputStreamReader(salida);
		BufferedReader buffer = new BufferedReader(conversor);
		String linea = buffer.readLine();
		
		
		return linea;
	}

	public static void main(String[] args) throws IOException {
		String pala = "whoami";
		
		String usuario = Procesos(pala);
		pala = "hostname";
		String equipo = Procesos(pala);

		

		System.out.println("===== INFORMACIÓN DEL EQUIPO =====" + "\n\n");
		System.out.println("Usuario: " + usuario);
		System.out.println("Equipo: " + equipo + "\n\n");
		System.out.println("==================================");
		}
	}


