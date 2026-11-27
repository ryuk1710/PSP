package Expli3;

public class Principal {
public static void main(String[] args) throws InterruptedException {
//	Creamos los objetos de la clase tarea
	
	Tarea tarea1 = new Tarea("Lua", 5);
	Tarea tarea2 = new Tarea("Jaco",3);
	
	
//	Creamos los hilos
	
	Thread hilo1 = new Thread(tarea1,"hilo1");
	Thread hilo2 = new Thread(tarea2,"hilo2");
	
//	iniciamos hilo
	
	hilo1.start();
	hilo2.start();
//	Esperamos a q acabe la tarea
	hilo1.join();
	hilo2.join();
	System.out.println("Fin de todos los hilos");
}
}
