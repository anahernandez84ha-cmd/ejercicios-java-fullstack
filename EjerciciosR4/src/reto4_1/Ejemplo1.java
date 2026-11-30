package reto4_1;

import java.util.Scanner;

public class Ejemplo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		//crear la matriz
		int[][] espacio = {
				{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
				{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1},
				{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
				{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
				{1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
				{1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1},
				{1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1},
				{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
				{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0},
				{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
				{1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1},
				{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
				{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
				{1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
				{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
		};
		
		int senalesEncontradas = 0;
		boolean jugando = true;
		
		while(jugando) {
			System.out.println("Indica una fila 1-15 " );
			int fila = sc.nextInt();
			System.out.println("Indica una columna 1-15 ");
			int columna = sc.nextInt();
			
			//validar que esten en rango
			if(fila <1 || fila >15 || columna <1 || columna >15) {
				System.out.println("Coordenadas inválidas. tienen que estar entre 1 y 15.\n");
				continue;
			}
			
			//Convertir a índices de matriz (restar 1)
			int indiceFila = fila -1;
			int indiceColumna = columna -1;
			
			//Verificar qué hay en esa posición
			if(espacio[indiceFila][indiceColumna]== 1) {
				System.out.println("Silencio Cósmico en " + fila + ", " + columna);
				
			}else if(espacio[indiceFila][indiceColumna]== 0){
				System.out.println("¡Señal Detectada en " + fila + ", " + columna + "! ");
				senalesEncontradas++;
				
				//Marcar como encontrada, cambiar a 2 para no repetirla
				espacio[indiceFila][indiceColumna] = 2;
			}else {
				System.out.println("Has repetido posición, vuelve a intentarlo ");
			}
			//Verificar si encontro todas las señales
			if(senalesEncontradas == 7) {
				System.out.println("¡Felicidades! encontraste todas las señales extraterrestres. ");
				System.out.println("Total señales encontradas " + senalesEncontradas);
				jugando = false;
			}
		}
		
		sc.close();
	}

}
