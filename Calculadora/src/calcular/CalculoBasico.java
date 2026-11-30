package calcular;

import java.util.Scanner;

public class CalculoBasico {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	Scanner sc = new Scanner(System.in);
	
		System.out.println("Teclea un número");
		
		int num1 = sc.nextInt();
		
		System.out.println("introduce el siguente número");
		
		int num2 = sc.nextInt();
		
		int suma = num1 + num2;
		
		System.out.println("la suma de los dos números es " + suma);
		
		sc.close();
		
	}

}
