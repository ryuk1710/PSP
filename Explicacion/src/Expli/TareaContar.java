package Expli;

public class TareaContar implements Runnable()
{
	private Contador cuenta;

	public TareaContador (Contador cuenta) {
		this.cuenta = cuenta;
		}

	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.println("Hilo: " + Thread.currentThread() + "\n" + "cuenta:" + i);
			cuenta.incrementar();
		}
	}

}
