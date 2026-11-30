package reto3_3;

public class BackdoorScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Array de vulnerabilidades de los servidores de Evil Corp
		
		boolean[] vulnerables = {false, true, false, false, true, false, true, false};
		
		int contadorVulnerables = 0;
		
		//Recorre el array con un bucle
		for(int i = 0; i<vulnerables.length;i++) {
			if(vulnerables[i]==true) {
				contadorVulnerables++;
				System.out.println("Servidor vulnerable en posición: " + i);
			}
			
		}
		
		//Mostrar el resultado
		System.out.println("\nCuántos servidores son vulnerables (true): " + contadorVulnerables);
		
	}

}
