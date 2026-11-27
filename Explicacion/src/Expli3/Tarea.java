package Expli3;

public class Tarea implements Runnable{

//	Atributos
	
	private String nombre;
	private int repeticiones;
	
//	constructor
	public Tarea(String nombre, int repeticiones) {
		this.nombre=nombre;
		this.repeticiones=repeticiones;
		
	}
	
	public String getNombre() {
		return nombre;
	}
	public int getRepeticiones() {
		return repeticiones;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setRepeticiones(int repeticiones) {
		this.repeticiones = repeticiones;
	}
	
	@Override
	public void run() {
		for (int i = 0; i < repeticiones; i++) {
			System.out.println(nombre + "ha terminado");
		}
	}

}
