package PT1;

import java.io.IOException;

public class Ej1 {
	public static void main(String[] args) throws IOException {
//		proceso que abre la calculadora
		ProcessBuilder cal = new ProcessBuilder("Calc.exe");
		cal.start();
	}

}
