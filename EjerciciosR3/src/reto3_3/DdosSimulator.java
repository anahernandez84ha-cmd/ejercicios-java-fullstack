package reto3_3;

public class DdosSimulator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] tiempos = {200, 540, 720, 150, 950, 330, 480, 510, 870, 610};
		
		
		//Calcular la media, el maximo y el minimo
		int suma = 0;
		int maximo = tiempos[0];
		int minimo = tiempos[0];
		
		for(int i = 0; i <tiempos.length; i++) {
			suma += tiempos[i];
			
			if(tiempos[i]>maximo) {	
				maximo = tiempos[i];
			}
			if(tiempos[i]<minimo) {
				minimo = tiempos[i];
		}
		
	}	
		
		double media = (double) suma/tiempos.length;
		
		System.out.println("Media " + media + " ms");
		System.out.println("Máximo " + maximo + " ms");
		System.out.println("Mínimo " + minimo + " ms");
		
		//Verificar si mas del 60% superan los 500 ms 
		
		int contMayores500 = 0;
		for(int i = 0; i<tiempos.length; i++) {
			if(tiempos[i]>500) {
				contMayores500++;
			}
		}
		
		double porcentajeMayores500 = (double) contMayores500/tiempos.length*100;
		System.out.println("\nTiempos > 500ms: " + contMayores500+ " (" + porcentajeMayores500 + "%)");
		
		if(porcentajeMayores500>60) {
			System.out.println("Servidor saturado");
		}
		
		//Verificar si menos del 10% supera los 200ms
		
		int contMayor200 = 0;
		
		for(int i = 0; i<tiempos.length; i++) {
			if(tiempos[i]>200) {
				contMayor200++;
			}
		}
		
		double porceMayor200 = (double) contMayor200/tiempos.length*100;
		System.out.println("\nTiempos > 200ms: " + contMayor200 + " (" + porceMayor200 + " %)");
		
		if(porceMayor200<10) {
			System.out.println("Ataque fallido");
		}
	}

}
