package reto3;

public class Ejemplo5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Número de pastillas
				int numRobots = 1000;
				
				//Array para almacenar las calidades
				double[] calidades = new double[numRobots];
				
				//Generar 1000 valores de calidad aleatorios (0-100)
				for(int i = 0; i <numRobots; i++) {
					calidades[i] = Math.random()*100;
				}
				//Calcular el promedio
				double suma = 0;
				
				for(int j = 0; j<calidades.length; j++) {
					suma += calidades[j];
				}
				
				double promedio = suma/calidades.length;
				
				//Mostrar el resultado
				System.out.println("Promedio de calidad general: " + promedio);
		
		
	}

}
