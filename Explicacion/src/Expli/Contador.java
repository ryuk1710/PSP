package Expli;

public class Contador {
		
	private int contador = 0;

	
	public void incrementar() {
		contador++;
		
	}
public int getContador() {
	return contador;
}
public static void main(String[] args) {
	Contador cuenta = new Contador();
	
	TareaContar tarea1 = new TareaContar(cuenta);
	TareaContar tarea2 = new TareaContar(cuenta);
	
	
Thread hilo1 = new Thread (tarea1,"trabajador1");

Thread hilo2 = new Thread (tarea2,"trabajador2");

hilo1.start();
hilo2.start();

hilo1.join();
hilo2.join();

System.out.println("Resultado final: "+ cuenta.getContador());
}
}
