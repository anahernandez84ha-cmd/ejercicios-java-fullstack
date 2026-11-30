package reto3_3;

public class TemperaturaServidor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] temperaturas = {45, 49, 52, 57, 60, 59, 55, 48, 46, 50};
		
		//Calcular la temperatura media
		
		double suma = 0;
		
		for(int i = 0; i <temperaturas.length; i++) {
			suma += temperaturas[i];
		}
		
		double media = suma/temperaturas.length;
		System.out.println("Temperatura media " + media + " ºC");
		
		//Contar cuantas mediciones superan los 55ºC
		
		int contSuperan55 = 0;
		
		for(int i = 0; i <temperaturas.length; i++) {
			if(temperaturas[i]>55) {
				contSuperan55++;
			}
		}
		
		System.out.println("Mediciones que superan los 55ºC: " + contSuperan55);
		
		//Verificar si todas estan por debajon de 60ºC
		
		boolean todasDebajoDe60 = true;
		boolean hayMayorIgual60 = false;
		
		for(int i = 0; i<temperaturas.length; i++) {
			if(temperaturas[i]>=60) {
				todasDebajoDe60 = false;
				hayMayorIgual60 = true;
			}
		}
		if(todasDebajoDe60) {
			System.out.println("Sistema estable");
		}else {
			System.out.println("¡Sobrecalentamiento detectado!");
		}
	}

}
