package Juegos.Juego2;

public class Vehiculo implements Runnable{
private String nombre;
private long tiempoTotal;
private long tiempoEspera;
;
	
	public Vehiculo(String nombre){
		this.nombre = nombre;
		
	}
	
	
	@Override
	public void run() {
		
		for (int i = 0; i < 3; i++) {
			
			tiempoEspera = (int) (Math.random() * (2000 -500 + 1)) + 500;

			System.out.println(nombre + " ha comenzado la vuelta: " + (i+1));
			try {
				Thread.sleep(tiempoEspera);
				
			}catch (Exception e) {
				e.printStackTrace();
				
			}
			tiempoTotal = tiempoTotal+tiempoEspera;
			System.out.println(nombre + " ha terminado la vuelta en: " + tiempoEspera + "ms");
			
		}
		
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public long getTiempoTotal() {
		return tiempoTotal;
	}

	public void setTiempoTotal(long tiempoTotal) {
		this.tiempoTotal = tiempoTotal;
	}

}
