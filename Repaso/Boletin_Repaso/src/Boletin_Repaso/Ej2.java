package Boletin_Repaso;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Ej2 {

	public static void main(String[] args) throws IOException {
		int numero = 0;
		ProcessBuilder info = new ProcessBuilder("cmd", "/c", "ipconfig  -all");
		Process s = info.start();
		InputStream salida = s.getInputStream();
		InputStreamReader conversor = new InputStreamReader(salida);
		BufferedReader buffer = new BufferedReader(conversor);
		String linea = buffer.readLine();

		while (linea != null) {

			if (linea.contains("IPv4") ) {
				System.out.println(linea);
				numero++;
			}
			if (linea.contains("Puerta")) {
				System.out.println(linea);
		
			}
			
			linea = buffer.readLine();
		}
		System.out.println("Numero de IPv4 encontradas " + numero);
	}

}
