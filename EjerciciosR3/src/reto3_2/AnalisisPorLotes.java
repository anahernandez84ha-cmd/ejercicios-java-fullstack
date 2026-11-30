package reto3_2;

import java.util.Random;

public class AnalisisPorLotes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int totalLotes = 10;
		int pastillasLote = 100;
		
		Random random = new Random();
		
		//bucle que recorre los 10 lotes
		for(int i = 0; i<totalLotes; i++) {
			int pastillasBuenas = 0;
			
			//bucle que para hacer el aleatorio de calidad
			for(int j = 0; j<pastillasLote; j++) {
				int calidad = random.nextInt(101);
					
				//separa las pastillas buenas
				if(calidad>=90) {
					pastillasBuenas ++;
			}
		}
		//muestra el resultado
		System.out.println("lote " + (i+1) + "-> " + pastillasBuenas + " pastillas buenas");
		}
	
	}

}
