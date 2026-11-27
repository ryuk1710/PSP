package PT1;

import java.io.IOException;
import java.util.Scanner;

public class Ej7 {

	public static void main(String[] args) throws IOException {
//variables

		int optionMax = 3;
		int optionMin = 1;
//Procesos

		ProcessBuilder pai = new ProcessBuilder("mspaint.exe");
		ProcessBuilder cal = new ProcessBuilder("Calc.exe");
		ProcessBuilder not = new ProcessBuilder("notepad.exe");
//Menu

		System.out.println("-----MENU-----\n\n-1 Abrir el paint \n-2 Abrir la calculadora\n-3 Abrir Notepad");
//Creamos el num aleatorio y abre el proceso q salio

		int aleatorio = (int) (Math.random() * (optionMax + 1)) + optionMin;

		switch (aleatorio) {
		case 1:
			pai.start();
			break;

		case 2:
			cal.start();
			break;

		case 3:
			not.start();
			break;

		}

		System.out.println("Fin del Programa");
	}

}
