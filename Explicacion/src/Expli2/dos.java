package Expli2;


public class dos {
	public static void main(String[] args) {
//		Cleamos objeto de la clase tarea
		
		
		uno uno = new uno();
		
		Thread hilo = new Thread(uno,"hilo1");
		System.out.println("Estado inicial" + hilo.getState());
		
//		Iniciamos hilo
		hilo.start();
		
//		Comprobamos si esta vivo
		
		System.out.println("Esta vivo??" + hilo.isAlive());
		
		System.out.println("Estado medio "+ hilo.getState());
		
//		Esperamos a q termine
		hilo.join();
		
//		Consultamos estado
		System.out.println("Estado final " + hilo.getState());
		
	}

}
