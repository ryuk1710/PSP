package Juegos.Juego1;

import java.util.Scanner;

public class mazmorras {

	public static void operacionMazmorra() throws InterruptedException {
		
		Scanner sc = new Scanner(System.in);
		String nombre1;
		String nombre2;
	
		System.out.println("----MAZMORRAS----");
		System.out.println("Dime el nombre de tu Personaje");
		nombre1 = sc.nextLine();
		System.out.println("Tu personaje " + nombre1 + " es un Guerrero");
		

		System.out.println("Dime el nombre de tu Personaje");
		nombre2 = sc.nextLine();
		System.out.println("Tu personaje " + nombre2 + " es un Mago");
		
		Personaje p1 = new Personaje(nombre1,"Guerrero");
		
		Personaje p2 = new Personaje(nombre2,"Mago");
		
		Thread hilo1 = new Thread(p1, "hilo1-G");
		Thread hilo2 = new Thread(p2, "hilo2-M");
		System.out.println("Comienza la carrera");
		
		hilo1.start();
		hilo2.start();
		
		while (hilo1.isAlive() || hilo2.isAlive()) {
			while (hilo1.isAlive() || hilo2.isAlive()) {
				System.out.println("ESTADO PERSONAJES");
				System.out.println(p1.getNombre() + ": " + hilo1.getState());
				System.out.println(p2.getNombre() + ": " + hilo2.getState());
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			System.out.println("ESTADO PERSONAJES");
			System.out.println(p1.getNombre() + ": " + hilo1.getState());
			System.out.println(p2.getNombre() + ": " + hilo2.getState());
		}
		try {
		hilo1.join();
		hilo2.join();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		System.out.println("Resultados");
		System.out.println(p1.getNombre() + " ha tardado " + p1.getTiempoTotal() + "ms");
		System.out.println(p2.getNombre() + " ha tardado " + p2.getTiempoTotal() + "ms");
		
		if (p1.getTiempoTotal()>p2.getTiempoTotal()) {
			System.out.println(p1.getNombre() + " ha ganado la carrera!!!");
		}else {
			System.out.println(p2.getNombre() + " ha ganado la carrera!!!");
		}
		
	}

}
