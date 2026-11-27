package Juego1;

import java.util.Scanner;

public class Principal implements Runnable {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int opc;
		
		
		do {
			System.out.println("      PSP ARCADE      " + "\n\n" + "1.Mazmorras" + "\n" + "2.Circuito de relevo" + "\n" + "0.Salir");
			opc = sc.nextInt();
			
			switch (opc) {
			case 1: {
				mazmorras.operacionMazmorra();
			}
			case 2:{
				circuito.caosEnElCircuito();
				
			}
			default:
				if (opc == 0) {
					break;
					
				}else {
					System.out.println("Tienes q seleccionar una opcion entre 0 y 2");
				}
				
			}
			
		} while (opc != 0);
	}

	@Override
	public void run() {
			
	}
	
	
	

}
