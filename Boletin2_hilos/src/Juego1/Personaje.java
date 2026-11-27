package Juego1;

public class Personaje implements Runnable{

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
//	Setter
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}public void setTipo(String tipo) {
		this.tipo = tipo;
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
		
		
	}
		
	
	
}
