package reto3_1;

import java.util.Scanner;

public class CajaRegistradora {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		double suma = 0;
		double cantidad = -1;
		
		
		while (cantidad != 0) {
			System.out.println("Introduce la cantidad de la compra (0 para finalizar): ");
			cantidad = sc.nextDouble();
		 	
			if (cantidad != 0) {
				suma += cantidad;
				System.out.println("Suma acumulada: " + suma);
			}
		}
		
		System.out.println("Total a pagar: " + suma);
		System.out.print("¿Con cuanto dinero te pagan? ");
		double pago = sc.nextDouble();
		double cambio = pago - suma;
		System.out.println("Sucambio es: " + cambio);

		sc.close();
	}
}