package reto2;

import java.util.Scanner;

public class Reto2Primero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner sc = new Scanner(System.in);
		int edad;
		
		System.out.println("Dime una edad entre 0 y 100 ");
		edad = sc.nextInt();
		
		//Validad que la edad este dentro del rango 0-100
		if(edad >=0 && edad <=100) {
			//Verificar si es menor de edad
			if(edad <18) {
				int diferencia =18-edad;
				System.out.println("Eres menor de edad, te faltan " + diferencia + " para los 18.");
				//verificar si es mayor de edad
			}else if(edad>18){
				int diferencia2 = 100-edad;
				System.out.println("Eres mayor de edad,\nte faltan "+ diferencia2 + " para el siglo.");
		}else {
			//Salida Edad erronea
			System.out.println("Esa edad esta fuera del rango 0-100");
			}
		}
		
		sc.close();
	}

}
