package reto4;

import java.util.Scanner;

public class RetoMatriz {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Rapresentar la matriz
		String[][] matriz ={ {"","","","","","","","DAW","",""},
				   			 {"","","","DAW","","","DAW","","",""},
				   			 {"","DAM","","","DAM","","","","DAM",""},
				   			 {"DAW","","","","","","DAM","","",""},
				   			 {"","DAM","","","DAW","","","","",""},
				   			 {"","","DAW","DAW","","","DAM","","","DAW"},
				   			 {"","","DAW","","","","","","",""},
				   			 {"","","","DAM","","DAM","","DAM","",""},
				   			 {"","DAM","","","","","","","DAW",""},
		};
		
		//Cuantos DAW y DAM hay
		int conDAM = 0;
		int conDAW = 0;
		
		for(int i = 0; i<matriz.length; i++) {
			for(int j = 0; j<matriz[i].length; j++) {
				if(matriz[i][j].equals("DAM")) {
					conDAM++;
				}else if(matriz[i][j].equals("DAW")) {
					conDAW++;
				}
			}
		}
		
		//Mostrar el resultado
		System.out.println("Hay "+ conDAM +" elementos DAM, y "+ conDAW +" elementos DAW. ");
		
		//Imprimir la matriz
		for(int i = 0; i<matriz.length; i++) {
			for(int j = 0; j<matriz[i].length; j++) {
				if(matriz[i][j].equals("")) {
					System.out.print("---, ");
				}else {
				System.out.print(matriz[i][j] +", ");
				}
		}
			System.out.println("");
	}
		System.out.println("");
		
		//Remplazar los DAM por "Multiplataforma" y los DAW por "WEB"
		for(int i = 0; i<matriz.length; i++) {
			for(int j = 0; j<matriz[i].length; j++) {
				if(matriz[i][j].equals("DAM")) {
					matriz[i][j] = "Multiplataforma";
				}else if(matriz[i][j].equals("DAW")) {
					matriz[i][j] = "WEB";
				}
			}
		}
		
		//Volvemos a imprimir la matriz actualizada
		System.out.println("MATRIZ ACTUALIZADA");
		for(int i = 0; i<matriz.length; i++) {
			for(int j = 0; j<matriz[i].length; j++) {
				if(matriz[i][j].equals("")) {
					System.out.print("---, ");
				}else {
				System.out.print(matriz[i][j] +", ");
				}
		}
			System.out.println("");
	}
		System.out.println("");
		
		//Pedir al usuario un número de fila y columna y que cambie el texto en la matriz
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Escribe 'salir' para terminar");
		
		boolean salir = false;
		
		
		
		System.out.println("Dime un númeron de fila");
			int fila = sc.nextInt();
		System.out.println("Dime un numero de columna");
			int colum = sc.nextInt();
			
			for(int i = 0; i<matriz.length; i++) {
				for(int j = 0; j<matriz.length; j++) {
					if(matriz[i][j].equals("DAW")) {
						System.out.print("X, ");
					}else if(matriz[i][j].equals("DAM")){
						System.out.print("Y, ");
					}else {
						System.out.print("Z, ");
					}
				}
				System.out.println("");
			}
		
		sc.close();
	}
}
