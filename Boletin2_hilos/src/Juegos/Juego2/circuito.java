package Juegos.Juego2;

import java.util.Scanner;

public class circuito {
	
	public static void caosEnElCircuito() throws InterruptedException {
	
		Scanner sc = new Scanner(System.in);
		String nomCoche1;
		String nomCoche2;
		String nomCoche3;
		long tiempoFinal;
		
		
		System.out.println("CIRCUITO");
		
		System.out.println("Me vas a tener q decir el nombre de los tres vehiculos q componen tu equipo");
		System.out.println("\n\n Empecemos con el primero:");
		nomCoche1 = sc.nextLine();
		System.out.println("\n\n Sigamos con el Segundo:");
		nomCoche2 = sc.nextLine();
		System.out.println("\n\n Acabemos con el Tercero:");
		nomCoche3 = sc.nextLine();		
		
		Vehiculo coche1 = new Vehiculo(nomCoche1);
		Vehiculo coche2 = new Vehiculo(nomCoche2);
		Vehiculo coche3 = new Vehiculo(nomCoche3);
		
		System.out.println("Nombre del primer coche: "+ coche1.getNombre());
		System.out.println("Nombre del segundo coche: "+ coche2.getNombre());
		System.out.println("Nombre del tercer coche: "+ coche3.getNombre());
		
		Thread hilo1 = new Thread(coche1,"hiloCoche1");
		Thread hilo2 = new Thread(coche2,"hiloCoche2");
		Thread hilo3 = new Thread(coche3,"hiloCoche3");
		
		System.out.println("COMIENZA LA CARRERA!!");

		
		hilo1.start();
		hilo1.join();
		hilo2.start();
		hilo2.join();
		hilo3.start();
		hilo3.join();
		System.out.println("----RESULTADOS----");
		System.out.println(nomCoche1 + " ha tardado: " + coche1.getTiempoTotal() + "ms en acabar la carrera" );
		System.out.println(nomCoche2 + " ha tardado: " + coche2.getTiempoTotal() + "ms en acabar la carrera" );
		System.out.println(nomCoche3 + " ha tardado: " + coche3.getTiempoTotal() + "ms en acabar la carrera" );

		
		tiempoFinal = coche1.getTiempoTotal()+coche2.getTiempoTotal()+coche3.getTiempoTotal();
		if (tiempoFinal > 12000) {
			System.out.println("La abuela ha cogido el coche?");
		}else {
			System.out.println("Que velocidad!!, Se viene la 33??");
		}
		
		
		
		
	}

}
