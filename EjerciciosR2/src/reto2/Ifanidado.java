package reto2;

import java.util.Scanner;

public class Ifanidado {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Dime cuantos bits tiene tu consola.");
		
		Scanner sc = new Scanner(System.in);
		
		int bits = sc.nextInt();
		
		
		if (bits == 1) {
			System.out.println("Es de Primera generación del año 1972 al 1983");
			
		} else if (bits == 4) {
			System.out.println("Es de Segunda generación del año 1976 al 1992");
			
		} else if (bits == 8) {
			System.out.println("Es de Tercera generación del año 1983 al 1988");
			
		} else if (bits == 16) {
			System.out.println("Es de Cuarta generación del año 1987 al 2003");
			
		} else if (bits == 32) {
			System.out.println("Es de Qinta generación del año 1993 al 2006");
			
		} else if (bits == 64) {
			System.out.println("Es de Qinta generación del año 1993 al 2006");
			
		} else if (bits == 128) {
			System.out.println("son de Sexta, Septima, Octava y Novena generción del año 1998 hasta la actualidad");
			
		} else {
			System.out.println("No hay videoconsolas con esos " + bits + " bits");
		}
		sc.close();
	}	
}
