package arena_robotica;

import java.util.Scanner;

public class juego_robotico {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Ponle un nombre a tu robot");
		String NM = sc.nextLine().toLowerCase();
		int Vida = 30;
		int energia = 6;
		int ataque =8;
		int superataque=14;
		int VidaOxido = 36;
		while (Vida>0 && VidaOxido>0) {
			System.out.println("Elige una opcion");
			boolean valido = false;
			while (!valido) {
				
			}
		}
		}
			
			
	
	
	public static void menu() {
		System.out.println("INICIACION");
		System.out.println("--------------------------");
		System.out.println("Ahora te enfrentaras Óxido en un combate y tendras que decidir que movimientos usar. ");
		System.out.println("Estos son tus movimientos: ");
		System.out.println("1. Golpe básico");
		System.out.println("2. Descarga potente");
		System.out.println("3. Recargar");
		System.out.println("4. Reparar 	");
		System.out.println("--------------------------");

	}
	public static int golpeBasico(int vidaOxido) {
	    System.out.println("Le has dado un golpe básico, así que le has quitado 8 puntos de vida.");
	    vidaOxido -= 8;
	    if (vidaOxido < 0) {
	        vidaOxido = 0;
	    }
	    
	    return vidaOxido;
	}
	public static int recargar(int energia) {
	    energia += 3;

	    if (energia > 6) {
	        energia = 6;
	    }
	    
	    System.out.println("Has recargado 3 puntos de energia. Energía actual: " + energia);
	    return energia;
	}
