package PT1;

import java.io.IOException;
import java.util.Scanner;

public class Ej4 {
	public static void main(String[] args) throws IOException {
//		variables,scanner y procesos

		int n = 0;
		Scanner sc = new Scanner(System.in);
		ProcessBuilder cal = new ProcessBuilder("Calc.exe");
		ProcessBuilder pai = new ProcessBuilder("mspaint.exe");
//damos las opciones
		System.out.println("Pon un numero \n|<5 calculadora\n|>5 paint");
		n = sc.nextInt();
		if (n < 5) {
			cal.start();
		} else {
			pai.start();
		}
		sc.close();
	}
}
