package tabladel5;

import java.util.Scanner;

public class TablaDel5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//* crear la variable
		int numero = 5;
		
		System.out.println("Tabla de multiplicar del " + numero);
		System.out.println("----------------------------");
		//bucle que rrecorre los diez números
		for (int i = 1; i <=10; i++) {
			int resultado = numero * i;
			System.out.println(numero + " X " + i + " = " + resultado);
		}
		
		System.out.println("\n--- Versión con cualquier número ---\n");
		
		//Version flexible: tabla de cualquier numero
		int numerousuario = 4;
		
		System.out.println("Tabla de multiplicar de " + numerousuario);
		System.out.println("---------------------------");
		
		for (int i = 1; i <=10; i++) {
			System.out.println(numerousuario + " X " + i + " = " + (numerousuario * i));
		
		}
		   
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("dime que tabla de multiplicar quieres saber: ");
		
		int numero1 = sc.nextInt();
		
			for(int i = 1; i <=10; i ++) {
			int resultado = numero1 * i;
			
			System.out.println(numero1 + " X " + i + " = " + resultado);
			
		}
		
			sc.close();
	}

}
