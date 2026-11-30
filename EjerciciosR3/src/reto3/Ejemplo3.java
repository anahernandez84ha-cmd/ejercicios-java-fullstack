package reto3;

import java.util.Random;

public class Ejemplo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//crear el aleatorio
		Random random = new Random();
		
		
		//Contadores a 0
		int robotsFabricados = 0;
		int robotsMalos = 0;
		int robotsBuenos = 0;
		
		//El bucle con un if-else anidado para sacar los 500 robots de calidad superior al 85%
		while(robotsBuenos<500) {
			int calidad = random.nextInt(101);
			robotsFabricados++;
			
			if(calidad >=85) {
				robotsBuenos++;
			}else {
				robotsMalos++;
			}
		}
		
		System.out.println("Para conseguir 500 robots buenos se ha fabricado " + robotsFabricados + " en total,\nde los cuales malos son: " + robotsMalos);
	}

}
