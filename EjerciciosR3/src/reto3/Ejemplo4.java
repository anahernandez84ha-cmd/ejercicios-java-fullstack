package reto3;

import java.util.Random;

public class Ejemplo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//crear aleatorio
		Random random = new Random();
		
		//Se preparan los contadores
		int lotes = 10;
		int cantidadPorLote = 100;
		int calidad = 0;
		int robotsBuenos = 0;
		
		//Bucle que recorre los 10 lotes
		for(int i = 0; i <lotes; i++) {
			robotsBuenos = 0;
			
			//Bucle que crea un aleatorio de calidad
			for(int j = 0; j <cantidadPorLote; j++) {
				calidad = random.nextInt(101);
				if(calidad >= 85) {
					robotsBuenos++;
				}
				
			}
			//Mostrar el resultado
			System.out.println("lote " + (i+1) + "-> " + robotsBuenos + " robots buenos");
		}
		
		
		
		
	}

}
