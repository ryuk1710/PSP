package Juegos.Juego1;

public class Personaje implements Runnable{
	private long tiempoTotal;
	private String nombre;
	private String tipo;
	private int[] salaRapidG = {1, 3, 5};
	private int[] salaRapidM = {2, 4};
	
	
	public Personaje(String nombre,String tipo) {
		this.nombre = nombre;
		this.tipo = tipo;
		
	}
	
//	Getter
	public String getNombre() {
		return nombre;
	}
	public String getTipo() {
		return tipo;
	}
	public long getTiempoTotal() {
		return tiempoTotal;
	}

	
//	Setter
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public void setTiempoTotal(long tiempoTotal) {
		this.tiempoTotal = tiempoTotal;
	}
	
	
	
	
	public boolean salaRapida(int sala) {
		int[] rapidas;
		
		if(tipo.equalsIgnoreCase("Guerrero")) {
			rapidas= salaRapidG;
		}else {
			rapidas= salaRapidM;
		}
		for (int i : rapidas) {
			if (i == sala) {
				return true;
			}
		}
		return false;
		
	}
	public int tiempoReaccion(boolean salaRapida) {
		int min;
		int max;
		int tiempo;
		if (salaRapida) {
		min = 500;
		max = 1000;
		}else {
		min = 1200;
		max = 1700;
		}
		tiempo = (int) (Math.random() * (max - min + 1)) + min;
		
		return tiempo;
}

	@Override
	public void run() {
		
		System.out.println("Que empiece la carrera");
		
		System.out.println(nombre + " comienza la garrera");
		System.out.println("Hilo: " + Thread.currentThread().getName());
		System.out.println("Identificador: " + Thread.currentThread().getId());
		
		tiempoTotal = 0;
		for (int i = 1; i < 5; i++) {
			System.out.println(nombre + " entra en la sala " + i);
			int tiempo = tiempoReaccion(salaRapida(i));
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			tiempoTotal = tiempoTotal + tiempo;
			System.out.println(nombre + " ha superado la sala en: " + tiempo +"ms");
		}
		System.out.println(nombre + "ha tardado: " + tiempoTotal + "ms en pasar las 5 salas");
			
	}

	
		
	
	
}
