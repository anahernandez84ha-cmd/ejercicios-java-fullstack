package reto4_1;

import java.util.Scanner;

public class Ejemplo2 {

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
		int intentosTotales = 0;
		int limiteIntentos = 30;
		int totalSenales = 7;
		boolean jugando = true;
		
		System.out.println("¡Bienvenidos al rastreador de señales extraterrestres!");
		System.out.println("Ingresa las coordenadas de fila y columna del 1 al 15");
		System.out.println("Tienes un limite de " + limiteIntentos + " intentos para encontrar " + totalSenales + " señales");
		System.out.println("¡Buena suerte!\n");
		
		while(jugando) {
			System.out.println("Indica una fila 1-15 " );
			int fila = sc.nextInt();
			System.out.println("Indica una columna 1-15 ");
			int columna = sc.nextInt();
			
			intentosTotales++;
			
			//validar que esten en rango
			if(fila <1 || fila >15 || columna <1 || columna >15) {
				System.out.println("Coordenadas inválidas. tienen que estar entre 1 y 15.\n");
				intentosTotales--;//para qque no cuete los intentos inválidos
				System.out.println("");
				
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
			
			System.out.println("Intentos usados " + intentosTotales + "/" + limiteIntentos);
			System.out.println("Señales encontradas " + senalesEncontradas + "/" + totalSenales);
			System.out.println("");
			
			//Verificar si encontro todas las señales
			if(senalesEncontradas == totalSenales) {
				System.out.println("¡Felicidades! encontraste todas las señales extraterrestres. ");
				System.out.println("En un total de  " + totalSenales + " señales");
				jugando = false;
			}
			
			//Verificar si se acabarón los intentos
			else if(intentosTotales >= limiteIntentos) {
				System.out.println("¡Mision fallida! Se acabarón los intentos\n");
				System.out.println("Señales encontradas: " + senalesEncontradas + "/" + totalSenales);		
				jugando = false;
			}
				
		}
		
		//Mostrar la matriz completa al final
		System.out.println("MAPA DEL ESPACIO");
		
		//imprimir numeros de columna		
		for(int i = 0; i < 15; i++) {
			System.out.println(i);
			for(int j = 0; j < 15; j++) {
				if(espacio[i][j] == 0) {
					System.out.print(" 0 "); //Señal no encontrada
				}else if(espacio[i][j] == 2) {
					System.out.print(" \u2713 "); //señal encontrada
				}else {
					System.out.print(" . "); //Silencio cósmico
				}
			}
		}
		
	sc.close();
		
		}
		
	}


