package Juegos;

import java.util.Scanner;

import Juegos.Juego1.mazmorras;
import Juegos.Juego2.circuito;

public class Principal {
	public static void main(String[] args) throws InterruptedException {
		Scanner sc = new Scanner(System.in);
		
		int opc;
		
		
		do {
			System.out.println("_______ PSP ARCADE _______" + "\n\n" + "1.Mazmorras" + "\n" + "2.Circuito de relevo" + "\n" + "0.Salir");
			opc = sc.nextInt();
			sc.nextLine();
			
			switch (opc) {
			case 1: {
				mazmorras.operacionMazmorra();
				break;
			}
			case 2:{
				circuito.caosEnElCircuito();
				break;
			}
			default:
				if (opc == 0) {
					break;
					
				}else {
					System.out.println("Tienes q seleccionar una opcion entre 0 y 2");
				}
				
			}
			
		} while (opc != 0);
		sc.close();
	}

	
	
	

}
