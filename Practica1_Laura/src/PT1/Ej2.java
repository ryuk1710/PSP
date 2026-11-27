package PT1;

import java.io.IOException;

public class Ej2 {
	public static void main(String[] args) throws IOException {
//proceso y ejecutarlo
		ProcessBuilder pai = new ProcessBuilder("mspaint.exe");
		for (int i = 0; i < 3; i++) {
			pai.start();

		}
	}
}
