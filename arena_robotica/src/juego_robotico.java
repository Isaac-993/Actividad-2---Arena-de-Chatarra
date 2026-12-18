package arena_robotica;

import java.util.Scanner;
import java.util.Random;

public class juego_robotico {

	public static void main(String[] args) {
		Random rand = new Random();
		Scanner sc = new Scanner(System.in);

		System.out.println("Ponle un nombre a tu robot:");
		String NM = sc.nextLine().toLowerCase();

		int Vida = 30;
		int energia = 6;
		int ataque = 8;
		int superataque = 14;
		int VidaOxido = 36;

		menu();

		while (Vida > 0 && VidaOxido > 0) {
			boolean valido = false;

			while (!valido) {
				System.out.println("Elige una opcion del menu:");
				int opcion = sc.nextInt();

				if (opcion == 1 && energia >= 2) {
					VidaOxido = golpeBasico(ataque, VidaOxido);
					energia -= 2;
					valido = true;
				} else if (opcion == 2 && energia >= 4) {
					VidaOxido = potente(superataque, VidaOxido);
					energia -= 4;
					valido = true;
				} else if (opcion == 3) {
					energia = recargar(energia);
					valido = true;
				} else if (opcion == 4 && energia >= 1) {
					if (Vida < 30) {
						Vida = reparar(Vida);
						energia -= 1;
						valido = true;
					} else {
						System.out.println("No puedes reparar porque tienes la vida al maximo.");
					}
				} else {
					System.out.println("Opcion no disponible o energia insuficiente. Intenta de nuevo.");
				}
			}

			// Óxido solo ataca si sigue con vida
			if (VidaOxido > 0) {
				int daño = rand.nextInt(10 - 5 + 1) + 5;
				Vida = accionoxido(Vida, daño);
				System.out.println("Óxido te ha atacado y te ha quitado " + daño + " de vida.");
			}

			menuvida(NM, Vida, energia, VidaOxido);
		}

		// Mensaje final de la partida
		if (VidaOxido <= 0) {
			System.out.println("¡Felicidades, " + NM + "! Has derrotado a Óxido.");
		} else {
			System.out.println("Has sido derrotado por Óxido...");
		}

		sc.close();
	}

	public static void menu() {
		System.out.println("MENU PRINCIPAL");
		System.out.println("--------------------------");
		System.out.println("Ahora te enfrentaras a Óxido en un combate y tendras que decidir que movimientos usar.");
		System.out.println("Estos son tus movimientos:");
		System.out.println("1. Golpe básico (2 energia)");
		System.out.println("2. Descarga potente (4 energia)");
		System.out.println("3. Recargar (+3 energia)");
		System.out.println("4. Reparar (1 energia)");
	}

	public static void menuvida(String NM, int Vida, int energia, int VidaOxido) {
		System.out.println("\n" + NM + " | Vida: " + Vida + "/30 | Energia: " + energia + "/6 | Oxido: " + VidaOxido + "/36");
		System.out.println("----- Menu Ataques --------");
		System.out.println("1. Golpe básico (2 energia)");
		System.out.println("2. Descarga potente (4 energia)");
		System.out.println("3. Recargar (+3 energia)");
		System.out.println("4. Reparar (1 energia)");
	}

	public static int potente(int superataque, int VidaOxido) {
		System.out.println("Le has dado un ataque potente, le has quitado " + superataque + " de vida.");
		VidaOxido -= superataque;
		return VidaOxido;
	}

	public static int reparar(int Vida) {
		Vida += 8;
		if (Vida > 30) {
			Vida = 30;
		}
		System.out.println("Te has curado. Vida actual: " + Vida + "/30");
		return Vida;
	}

	public static int golpeBasico(int ataque, int VidaOxido) {
		System.out.println("Le has dado un golpe básico, así que le has quitado " + ataque + " puntos de vida.");
		VidaOxido -= ataque;
		return VidaOxido;
	}

	public static int recargar(int energia) {
		energia += 3;
		if (energia > 6) {
			energia = 6;
		}
		System.out.println("Has recargado 3 puntos de energia. Energía actual: " + energia);
		return energia;
	}

	public static int accionoxido(int Vida, int daño) {
		Vida -= daño;
		return Vida;
	}
}