package Expli;

public class EJ1 {
	public static void main(String[] args) throws InterruptedException {
		
	
	Runnable tarea = new Runnable() {
		
		@Override
		public void run() {
System.out.println("El hilo estga trabajando");
try {
	Thread.sleep(3000);
} catch (InterruptedException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
System.out.println("el hilo termino");

		}
	};
Thread hilo = new Thread(tarea,"hilo1");

System.out.println("Estado antes de empezar" + hilo.getState());

hilo.start();

System.out.println("Estado mientras trabaja" + hilo.getState());
 
hilo.join();

System.out.println("Estado cuando acaba" + hilo.getState());





 }
}
