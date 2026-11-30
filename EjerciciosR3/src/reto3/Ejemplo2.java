package reto3;

import java.util.Random;

public class Ejemplo2 {

	public static void main(String[] args) {

		//Creamos el aleatorio
		Random random = new Random();
		
		//Ponemos los contadores a 0
		int robotsFabricados = 0;
		int calidad = 0;
		
		//Se hace el bucle para sacar el robot perfecto con 100% de calidad
		while(calidad !=100) {			
			calidad = random.nextInt(101);
			robotsFabricados++;
		}
	 System.out.println("Se han fabricado " + robotsFabricados + " Hasta conseguir el robot perfecto");	
	}

}
