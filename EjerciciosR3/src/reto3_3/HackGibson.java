package reto3_3;

public class HackGibson {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Array de intentos de ataque Elliot
		int[] intentos = {82, 13, 45, 79, 90, 5, 33, 72, 18, 65, 40, 100, 29, 10, 67, 55, 88, 60, 14, 3};
		
		//Muestra el valor maximo y el minimo
		int maximo = intentos[0];
		int minimo = intentos[0];
		
		for(int i = 0; i < intentos.length; i++) {
			if(intentos[i]>maximo) {
				maximo = intentos[i];
			}
			if(intentos[i]< minimo) {
				minimo = intentos[i];
			}
		}
		
		System.out.println("El valor maximo es: "+ maximo);
		System.out.println("El valor minimo es: "+ minimo);
		
		//Muestra cuantos intentos fueron exitosos (mas 70)
		
		int exitosos = 0;
		
		for(int i = 0;i<intentos.length; i++) {
			if(intentos[i]>70) {
				exitosos++;
			}
		}
		
		System.out.println("Intentos exitosos: " + exitosos);
		
		//Muestra si todos son menores de 30 "Mr Robot sospecha que estas desconectado"
		
		boolean todosMenoresDe30 = true;
		
		for(int i = 0; i <intentos.length; i++) {
			if(intentos[i]>=30) {
				todosMenoresDe30 = false;
			}
		}
		
		if(todosMenoresDe30) {
			System.out.println("Mr Robot sospecha que estas desconectado");
		}else {
			System.out.println("Conexión activa");
		}
	}

}
