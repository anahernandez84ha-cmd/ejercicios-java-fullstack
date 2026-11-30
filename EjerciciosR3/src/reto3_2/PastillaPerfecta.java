package reto3_2;

import java.util.Random;

public class PastillaPerfecta {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//crear el aleatorio
		Random random = new Random();
		
		int calidad = 0;
		int intentos = 0;
		
		//repetir la cocción hasta conseguir calidad 100
		while (calidad != 100);{
			calidad = random.nextInt(101);//generar números de 0 a 100
			intentos++;
		}
		
		//Mostrar resultado
		System.out.println("¡Perfecta! Calidad 100 obtenidad tras "+ intentos +" intentos.");
	}

}
