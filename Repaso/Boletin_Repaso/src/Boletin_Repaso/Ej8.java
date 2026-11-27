package Boletin_Repaso;
	import java.io.IOException;
	import java.util.Random;
	import java.util.Scanner;
public class Ej8 {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Random rnd = new Random();
	        String[] nombres = {"Paint", "Calculadora", "Bloc de notas"};
	        String[] comandos = {"mspaint", "calc", "notepad"};
	        boolean suerte = false;

	        while (!suerte) {
	            System.out.println("¿Cuál es tu aplicación favorita?");
	            System.out.println("1. Paint");
	            System.out.println("2. Calculadora");
	            System.out.println("3. Bloc de notas");
	            System.out.print("Opción: ");

	            int opcion = sc.nextInt();
	            if (opcion < 1 || opcion > 3) {
	                System.out.println("Opción no válida.\n");
	                continue;
	            }

	            int generado = rnd.nextInt(3) + 1;
	            System.out.println("Opción elegida: " + opcion);
	            System.out.println("Número generado: " + generado);

	            if (opcion == generado) {
	                System.out.println("¡Has tenido suerte!");
	                try {
	                    new ProcessBuilder(comandos[opcion - 1]).start();
	                    System.out.println("Abriendo " + nombres[opcion - 1] + "...");
	                } catch (IOException e) {
	                    System.out.println("No se pudo abrir la aplicación: ");
	                }
	                suerte = true;
	            } else {
	                System.out.println("Hoy no hay suerte...\n");
	            }
	        }
	        sc.close();
	    }
	
}
