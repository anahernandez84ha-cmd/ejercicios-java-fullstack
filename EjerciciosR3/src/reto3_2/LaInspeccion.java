package reto3_2;

import java.util.Random;

public class LaInspeccion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Random random = new Random();
		
		int pastillasBuenas = 0;
		int pastillasMalas = 0;
		int totalPastillas = 0;
		
		//Generar pastillas hasta obtener 500 buenas
		while(pastillasBuenas<500) {
			
			//Generar un pastilla (0 = mala, 1 = buena)
			int pastilla = random.nextInt(2);
			
			if(pastilla == 1) {
				pastillasBuenas++;
				totalPastillas++;
			}else {
				pastillasMalas++;
				totalPastillas++;
				
				//cada 50 malas, muestra mensaje
				if(pastillasMalas % 50==0) {
					System.out.println("\uD83D\uDD25 Gus Fring sospecha del laboratorio...");
				}
			}
		}
		//Mostrar el resultado
		System.out.println("\n---Resumen de producción---");
		System.out.println("Total pastillas producidas: "+totalPastillas);
		System.out.println("Pastillas Buenas: "+ pastillasBuenas);
		System.out.println("Pastillas malas: "+ pastillasMalas);
		
	}

}
