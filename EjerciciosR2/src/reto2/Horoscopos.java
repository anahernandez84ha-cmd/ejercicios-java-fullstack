package reto2;

import java.util.Scanner;

public class Horoscopos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

			System.out.println("Dime que horosco chino soy según el año de nacimiento");
				
			Scanner sc = new Scanner(System.in);
				
			int ano = sc.nextInt();
				
				
			switch (ano) {
			case 2020:
					
				System.out.println("El "+ano+" es Rata en el horoscopo chino");
					
				break;
					
			case 2021:
					
				System.out.println("El "+ano+" es Buey en el horoscopo chino");
					
				break;
					
				case 2022:
					
					System.out.println("El "+ano+" es Tigre en el horoscopo chino");
					
					break;
					
				case 2023:
					
					System.out.println("El "+ano+" es Conejo en el horoscopo chino");
					
					break;
				case 2024:
					
					System.out.println("El "+ano+" es Dragon en el horosco chino");
					
					break;
					
				case 2025:
					
					System.out.println("El "+ano+" es Serpiente en el horoscopo chino");
					
					break;
					
				case 2026:
				
					System.out.println("El "+ano+" es Caballo en el horosco chino");
					
					break;
					
				case 2027:
					
					System.out.println("El "+ano+" es Cabra en el horoscopo chino");
					
					break;
					
				case 2028:
					
					System.out.println("El "+ano+" es Mono en el horoscopo chino");
					
					break;
					
				case 2029:
					
					System.out.println("El "+ano+" es Gallo en el horoscopo chino");
					
					break;
					
				case 2030:
					
					System.out.println("El "+ano+" es Perro en el horoscopo chino");
					
					break;
					
				case 2031:
					
					System.out.println("El "+ano+" es Cerdo en el horoscopo chino");
					
					break;

				default:
					
					System.out.println("El "+ano+" no existe en el horoscopo chino");
					
					
				}
				
		sc.close();
	}

}
