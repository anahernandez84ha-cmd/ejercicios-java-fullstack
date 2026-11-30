package reto3_2;

public class PromedioCalidad {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Número de pastillas
		int numPastillas = 1000;
		
		//Array para almacenar las calidades
		double[] calidades = new double[numPastillas];
		
		//Generar 1000 valores de calidad aleatorios (0-100)
		for(int i = 0; i <numPastillas; i++) {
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
