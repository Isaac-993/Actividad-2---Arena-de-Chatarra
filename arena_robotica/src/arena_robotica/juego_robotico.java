package arena_robotica;

import java.util.Scanner;
import java.util.Random;

public class juego_robotico {

	public static void main(String[] args) {
	       Random rand = new Random();
	       Scanner sc = new Scanner(System.in);
	       Scanner op = new Scanner(System.in);


	       System.out.println("Ponle un nombre a tu robot");
	       String NM = sc.nextLine().toLowerCase();
	       menu();
	       int Vida = 30;
	       int energia = 6;
	       int ataque = 8;
	       int superataque = 14;
	       int VidaOxido = 36;
	       while (Vida > 0 && VidaOxido > 0) {
	           System.out.println("Elige una opcion del menu");
	           int opcion = op.nextInt();
	           boolean valido = false;
	           while (!valido) {
	               int daño = rand.nextInt(10 - 5 + 1) + 5;
	               if (opcion == 1 && energia >=2 ) {
	                   VidaOxido=golpeBasico(VidaOxido);
	                   energia -= 2;
	               }else if (opcion == 2 && energia >=4) {
	                     VidaOxido =  potente(superataque, VidaOxido);
	                   energia -=4;
	               }else if (opcion == 3){
	                  energia = recargar(energia);


	               }else if (opcion == 4 && energia >=1){
	                  Vida = reparar(Vida);
	                   energia-=1;
	               }else {
	                   valido = true;
	                   System.out.println("Opcion no disponible");
	               }
	               Vida = accionoxido(Vida, daño);
	               menuvida(NM, Vida, energia, VidaOxido);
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
	       System.out.println("4. Reparar  "  );


	   }
	   public static void menuvida(String NM, int Vida, int energia, int  VidaOxido) {
	       System.out.println(NM + " Vida"+ Vida + "/30    Energia" + energia +"/6       Oxido: " + VidaOxido + "/36");
	       System.out.println("-----Menu Ataques--------");
	       System.out.println("Ahora te enfrentaras Óxido en un combate y tendras que decidir que movimientos usar. ");
	       System.out.println("Estos son tus movimientos: ");
	       System.out.println("1. Golpe básico");
	       System.out.println("2. Descarga potente");
	       System.out.println("3. Recargar");
	       System.out.println("4. Reparar  ");


	   }






	   public static int potente(int superataque, int VidaOxido) {
	       System.out.println("Le has dado un ataque potenete, le has quitado 14 de vida");
	       int efecto = VidaOxido - superataque;
	       VidaOxido = efecto;
	       return VidaOxido;
	   }


	   public static int reparar(int Vida) {


	           if (Vida < 30) {
	               Vida += 8;
	               System.out.println("Te has curado 8 puntos de vida");
	               if (Vida>=30){
	                   Vida = 30;
	               }
	           } else {
	               System.out.println("No puedes porque tienes la vida al maximo");
	           }


	       return Vida;


	   }


	   public static int golpeBasico(int VidaOxido) {
	       System.out.println("Le has dado un golpe básico, así que le has quitado 8 puntos de vida.");
	       VidaOxido -= 8;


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
	   public static int accionoxido(int daño, int Vida){


	Vida = Vida - daño;
	       return Vida;
	   }
}
