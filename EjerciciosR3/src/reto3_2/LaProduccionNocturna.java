package reto3_2;

import java.util.Random;

public class LaProduccionNocturna {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//aleatorio para ver cuantas pastillas tiene que producir para hacer 1000 buenas con 90 o superior de calidad
		
		Random random = new Random();
		int pastillasBuenas = 0;
		int pastillasMalas = 0;
		int totalProducidas = 0;
		
		while(pastillasBuenas < 1000) {
			int calidad = random.nextInt(101);
			totalProducidas++;
			
			if(calidad >= 90) {
				
				pastillasBuenas++;//contador de pastillas benas
			}else {
				pastillasMalas++;//contador de pastillas malas
			}
		}
		
		//Mostrar resultado
		System.out.println("Para obtener 1000 pastillas buenas, se han tenido que fabricar "+ totalProducidas + " pastillas en total.");
		System.out.println("De las cuales buenas son "+ pastillasBuenas);
		System.out.println("Y quedan un total "+pastillasMalas+" de pastillas malas");
	}

}
