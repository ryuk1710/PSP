package PT1;

import java.io.IOException;

import java.util.Scanner;

public class Ej6 {

		public static void main(String[] args) throws IOException {
//			variables,scanner y procesos
			int option = 0;
			int veces = 0;
			Scanner sc = new Scanner(System.in);
			ProcessBuilder pai = new ProcessBuilder("mspaint.exe");
			ProcessBuilder cal = new ProcessBuilder("Calc.exe");
			ProcessBuilder not = new ProcessBuilder("notepad.exe");
//hacemos un bucle para q se repita hasta q pulsemos el 4
			do {
//				menu
				System.out.println(
						"-----MENU-----\n\n-1 Abrir el paint \n-2 Abrir la calculadora\n-3 Abrir Notepad\n-4 Salir");
//elegimos la opcion
				option = sc.nextInt();
//preguntamos cuantas veces se repite
				System.out.println("Cuantas veces quieres abrirlo?");
				veces = sc.nextInt();
				
				for (int i = 0; i < veces; i++) {
//					elegimos la opcion
				switch (option) {
				case 1: 
					pai.start();
					break;
				
				case 2: 
					cal.start();
					break;
				
				case 3: 
					not.start();
					break;
				
				case 4: 
					break;
				}
				
				}
			} while (option != 4);
			System.out.println("Fin del Programa");
			sc.close();
		}
	

}
