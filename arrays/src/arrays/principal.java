package arrays;

import java.util.Scanner;

public class principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lector = new Scanner(System.in);
		
		int [] numeros = new int[10]; 
		String [] nombres = new String[3];
		float [] altura = new float[3]; // Casilla 0, Casilla 1, Casilla 2
		
		// Almacenar información en el array.
		numeros[0]=100;   // numero=1000;
		numeros[1]=200;
		numeros[2]=300;
		numeros[3]=400;
		numeros[4]=500;
		numeros[5]=600;
		numeros[6]=700;
		numeros[7]=800;
		numeros[8]=900;
		numeros[9]=1000;
		//numeros[10]=2000; //Esta casilla no es valida.
		
		System.out.println("Casilla 0: "+numeros[0]);
		System.out.println("Casilla 1: "+numeros[1]);
		System.out.println("Casilla 2: "+numeros[2]);
		System.out.println("Casilla 3: "+numeros[3]);
		System.out.println("Casilla 4: "+numeros[4]);
		System.out.println("Casilla 5: "+numeros[5]);
		System.out.println("Casilla 6: "+numeros[6]);
		System.out.println("Casilla 7: "+numeros[7]);
		System.out.println("Casilla 8: "+numeros[8]);
		System.out.println("Casilla 9: "+numeros[9]);
		
		nombres[0]="Carlos";
		nombres[1]="Lucia";
		nombres[2]="Mario";
		//nombres[3]="Carmen";
		
		System.out.println("Nombre 0: "+nombres[0]);
		System.out.println("Nombre 1: "+nombres[1]);
		System.out.println("Nombre 2: "+nombres[2]);
		//System.out.println("Nombre 3: "+nombres[3]);
		
		altura[0]=1.80f;
		altura[1]=1.85f;
		altura[2]=2.00f;
		
		System.out.println("Altura 0: "+altura[0]);
		System.out.println("Altura 1: "+altura[1]);
		System.out.println("Altura 2: "+altura[2]);
	
		// Voy a usar un bucle for para sacar informacion
		// de un array
		System.out.println("Saco el array con un for: ");
		for (int i=0;i<10;i++) {
			System.out.println("Casilla "+(i+1)+": "+numeros[i]);
		}
		
		System.out.println("Saco el array con un do_while: ");
		int indice=0;
		do {
			System.out.println("Casilla "+(indice+1)+": "+numeros[indice]);
			indice++;
		}while(indice<10);
		
		System.out.println("Saco el array con un while: ");
		int ind=0;
		while (ind<10) {
			System.out.println("Casilla "+(ind+1)+": "+numeros[ind]);
			ind++;
		}
		
		System.out.println("Usuario dame el dato a buscar: ");
		int buscar = lector.nextInt();
		// Como voy a buscar uso o dowhile o while nunca el for
		/*numeros[0]=100;   // numero=1000;
		numeros[1]=200;
		numeros[2]=300;
		numeros[3]=400;
		numeros[4]=500;
		numeros[5]=600;
		numeros[6]=700;
		numeros[7]=800;
		numeros[8]=900;
		numeros[9]=1000;*/
		indice=0;
		boolean encontrado = false;
		do {
			if (numeros[indice]==buscar) {
				// encuentro lo que busco
				encontrado=true;
			}else {
				indice++;
			}
			
		}while(indice<10 && !encontrado);  // !encontrado => encontrado==false
		if (encontrado) {  // encontrado ==> encontrado==true
			System.out.println("He encontrado el dato en la casilla "+(indice+1));
		}else {
			// !encontrado
			System.out.println("El valor "+buscar+" no se encuentra almacenado en el array");
		}
		System.out.println("Mi programa termina");	
	}

}
