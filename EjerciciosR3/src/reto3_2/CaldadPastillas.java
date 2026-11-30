package reto3_2;

import java.util.Random;

public class CaldadPastillas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Simular 1000 pastillas con calidad de 0 a 100.
		int pastillasTotales = 1000;
		int contadorBuenas = 0;
		
		Random random = new Random();
		
		for(int i = 0; i<pastillasTotales;i++) {
			int calidad = random.nextInt(101);
			
			//Contar las que tienen calidad mayor o igual que 90.
			if(calidad>= 90) {
				contadorBuenas++;
			}
			
		}
		
		
		//Mostrar el resultado
		System.out.println("Pastillas Totales: "+ pastillasTotales);
		System.out.println("De calidad superior: "+ contadorBuenas);
		
		
		
	}

}
