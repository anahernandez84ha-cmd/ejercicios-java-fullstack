package reto3;

import java.util.Random;

public class Ejemplo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int totalRobots = 1000;
		int calidadMinima = 85;
		int robotsAceptados = 0;
		
		Random random = new Random();
		
		//Simular la fabricación de 1000 robots
		for(int i = 0; i<=totalRobots; i++) {
			//Generar calidad aleatoria entre 0 y 100
			int calidad = random.nextInt(101);
			
			//Verificar si el robot cumple la calidad minima
			if(calidad >= calidadMinima) {
				robotsAceptados++;
			}
		}
		 
		System.out.println("De 1000 robots fabricados han salido " + robotsAceptados + " robots con una calidad superior al 85%");
		
	}

}
