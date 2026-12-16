package arena_robotica;

import java.util.Scanner;
import java.util.Random;
public class juego_robotico {

	public static void main(String[] args) {
		int min = 5, max = 10;
		Random daño = new Random(max - min + 1);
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
		System.out.println("MENU PRINCIPAL");
		System.out.println("--------------------------");
		System.out.println("Ahora te enfrentaras Óxido en un combate y tendras que decidir que movimientos usar. ");
		System.out.println("Estos son tus movimientos: ");
		System.out.println("1. Golpe básico");
		System.out.println("2. Descarga potente");
		System.out.println("3. Recargar");
		System.out.println("4. Reparar 	");

	}
	public static int potente(int superataque, int VidaOxido) {
		int efecto = VidaOxido - superataque;
		VidaOxido = efecto;
		return VidaOxido;
	}
	public static int reparar(int Vida) {
		while (Vida > 0) {
			if (Vida <30) {
				Vida+=8;
			}else {
				System.out.println("No puedes porque tienes la vida al maximo");
			}
		}
		return Vida;
		
	}
	


public static int golpeBasico(int vidaOxido) {
    System.out.println("Le has dado un golpe básico, así que le has quitado 8 puntos de vida.");
    vidaOxido -= 8;
   
    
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
public static void menuvida(String vida, int Vida, int energia, int  VidaOxido) {
	 System.out.println(nombre + " Vida"+ vida + "/30    Energia" + energia "/6       Oxido: " + VidaOxido + "/36");
		System.out.println("-----Menu Ataques--------");
		System.out.println("Ahora te enfrentaras Óxido en un combate y tendras que decidir que movimientos usar. ");
		System.out.println("Estos son tus movimientos: ");
		System.out.println("1. Golpe básico");
		System.out.println("2. Descarga potente");
		System.out.println("3. Recargar");
		System.out.println("4. Reparar 	");
	
	}
}

