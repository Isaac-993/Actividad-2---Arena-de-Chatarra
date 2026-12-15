package arena_robotica;

import java.util.Scanner;

public class juego_robotico {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Ponle un nombre a tu robot");
		String NM = sc.nextLine().toLowerCase();
		int Vida = 30;
		int energia = 6;
		int VidaOxido = 36;
		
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

		

	}
	

}
