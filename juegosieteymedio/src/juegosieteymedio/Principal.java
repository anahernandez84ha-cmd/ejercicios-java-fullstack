package juegosieteymedio;

import java.util.Random;
import java.util.Scanner;

public class Principal {

	public static void limpiar_pantalla() {
		for(int i =0; i<300;i++) {
			System.out.println("");
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Modificación al juego del 7,5
		// Como hemos jugado solamente con el humano, lo que vamos a hacer es modificar el 
		// programa para que puedan el humano y la maquina.
		// Lo primero de todo será decidir quien empieza a jugar aleatoriamente al juego, si el 
		// humano o la maquina.
		// Sea quien sea el que juege primero tenemos que comprobar que no se pase del 7,5 y que continue
		// jugando o bien que no tenga (maquina o humano) un 7,5 exacto.
		// Una vez que se haya acabado el juego por parte del usuario y de la maquina, habra que 
		// comprobar quien de los dos ha ganado, y tendremos varias situaciones:
		// 1- O bien los dos tienen un 7,5, con lo cual han ganado los dos.
		// 2- Alguno de los dos tiene un 7,5 --- sacamos al ganador (humano o maquina)
		// 3- Se hayan pasado los dos del 7,5 --- en este caso han perdido los dos.
		// 4- Que uno de ellos no se haya pasado y el otro si --- sacamos como ganador al que no se
		// haya pasado.
		// 5- Que ni el humano ni la maquina se han pasado, con lo cual en este caso habrá que
		// mirar quien de los dos tiene la puntuacion más proxima al 7,5
		Random rand = new Random(System.currentTimeMillis());
		Scanner sc = new Scanner(System.in);
		
		//la variable jugador va decidir quien arranca el juego
		//si el usuario o la maquina
		int randomInt = 0;
		float puntMaquina = 0.0f;
		float puntJugador = 0.0f;
		String resp = "";
		String respuesta = "";
		
		limpiar_pantalla();
		System.out.println("----------------------------------");
		System.out.println("Bienvenido al juego del 7 y medio ");
		System.out.println("----------------------------------");
		System.out.println("\n\n");
		System.out.println("¿Quieres jugar al juego?(S/N)");
		respuesta = sc.nextLine();		
		
		int elJugador=rand.nextInt(2); // 0 = Usuario empieza el juego, 1 = Máquina empieza el juego
		if (elJugador==0) {
			// considero que juega el jugador humano
			System.out.println("¡Empiezas tú!");
		}else{
			System.out.println("¡Empieza la máquina!");
			// Considero que juega el jugador maquina
		}
		
		while(respuesta.charAt(0)=='s' || respuesta.charAt(0)=='S') {
			//si entro en el bucle es porque el usuario ha introducido en
			//la variable respuesta s o S
			//System.out.println("Estoy jugando");
			
			
			System.out.println("\n***TURNO DEL JUGADOR***");
			resp ="s";
			puntJugador = 0.0f;
			while(resp.charAt(0)=='s' || resp.charAt(0)=='S') {
				
			
			
			//Sacamos la carta para el usuario pero tenemos que tener en cuenta
			//que si sale un 8 o 9 no son cartas validas.
			//Además si sale un 10, 11 0 12 su valor es 0,5
			do {
			randomInt = rand.nextInt(11)+1;
			}while(randomInt ==8 || randomInt ==9);
			// Si llegamos aqui tenemos una carta
			// con un valor 1..7 o 10 11 o 12
				if(randomInt==10 || randomInt==11 || randomInt==12) {
			// Si la carta es 10,11 o 12 su valor real es 0,5
			System.out.println("Usuario has sacado la carta: 0,5");
			puntJugador+=0.5; //es lo mismo que puntuacion = puntuacion +0.5;
				}else {
			//si llegamos aqui tenemos una carta
			//con un valor 1..7 o 10 11 o 12
			System.out.println("Usuario has sacado la carta: "+randomInt);
			puntJugador+=randomInt;
		}
		System.out.println("Tu puntuación es: "+puntJugador);
		System.out.println("Usuario, ¿quieres otra carta?(s/n)");
		resp=sc.nextLine();
		if (resp.charAt(0)=='n' || resp.charAt(0)=='N') {
			// El usuario se ha plantado y no quiere seguir jugando
			respuesta="N";
			System.out.println("Usuario te has plantado con una puntuación de: "+puntJugador);
		}else if (puntJugador<7.5) {
			// El usuario quiere seguir jugando, pero tendria que comprobar que no se
			// ha pasado.
			
				//En este caso si puede jugar
				
			}else if (puntJugador==7.5) {
				// En este caso la puntuacion es o 7,5 o mayor con lo cual no puede jugar!!!!
				
					System.out.println("¡¡¡¡ENHORABUENA JUGADOR!!!! as consguido el ¡¡¡¡7.5!!!!");
					respuesta="N";
				}else {
					// Tengo claro que el usuario se ha pasado del 7,5
					System.out.println("Usuario, como te has pasado del 7,5 no puedes continuar jugando");
					respuesta="N";
		
		System.out.println("Hasta luego usuario!!!");
				}
			}
		sc.close();
		}
	}

}