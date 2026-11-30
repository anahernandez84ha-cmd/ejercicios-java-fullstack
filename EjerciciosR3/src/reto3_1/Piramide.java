package reto3_1;

import java.util.Scanner;

public class Piramide {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Dime que altura quieres que tenga la piramide");
		int altura = sc.nextInt();
		
		int fila = 1;
		
		// Bucle para las filas
		while(fila<=altura) {
			
			int columna = 1;
			
			// Bucle pra los asteriscos de cada fila
			while(columna<=fila) {
				System.out.print("*"); 
				columna++;
			}
			// Salto de linea al terminar la fila
			System.out.println();
			fila++;
		}
		
		sc.close();
	}

}
