package reto3_3;


public class ElliotVsEvilCorp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Array de balances de Evil Corp
		int[] balances = {12000, -50, 5000, 15000, 0, -300, 800, 22000, 9999, 10};
		
		int cuentasNegativas = 0;
		int cuentasSuperior10000 = 0;
		int sumaTotal = 0;
		
		//Recorre el array con un bucle
		for(int i = 0; i<balances.length; i++) {
			
			//Contar cuentas con saldo negativo
			if(balances[i]<0) {
				cuentasNegativas++;
			}
			
			//Contar cuentas con saldo superior a 10000
			if(balances[i]>=10000) {
				cuentasSuperior10000++;	
			}
			
			//Sumar para calcular el promedio
			sumaTotal += balances[i];
		}
		
		//calcular el saldo medio
		double saldoMedio = (double) sumaTotal/balances.length;
		
		//Mostrar el resultado
		System.out.println("Cuántas cuentas tienen saldo negativo. " + cuentasNegativas);
		System.out.println("Cuántas cuentas tienen saldo superior a 10000€: " + cuentasSuperior10000);
		System.out.println("El saldo medio es: " + saldoMedio);
	}

}
