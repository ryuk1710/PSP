package Examen;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ej2 {
	public static void main(String[] args) throws IOException {
		String linea ="";
		int cont = 0;
		ProcessBuilder p = new ProcessBuilder("cmd","/c","ipconfig");
		
		Process pr = p.start();
		BufferedReader br = new BufferedReader( new InputStreamReader(pr.getInputStream()));

			while (linea != null) {
				
				linea = br.readLine();
				
				if (cont == 5) {
					System.out.println(cont + linea);
					cont = 0;

				}else {
					cont++;
				
				
				} 
				
				
			}
	
	
	
	}

}
