package reto3_3;

public class PasswordAudit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Array de contraseñas antiguas
		String[] passwords = {"admin123", "e@mpl3", "supersecure99", "pass", "root@2020"};
		
		int contieneArroba = 0;
		int masDe8Caracteres = 0;
		int terminanEnNumero = 0;
		String masLarga = "";
		int longitudMasLarga = 0;
		
		//Recorre el array de contraseñas
		for(int i = 0; i<passwords.length;i++) {
			String password =  passwords[i];
			
			//Verificar si contiene el carácter @
			for(int j = 0; j<password.length();j++) {
				if(password.charAt(j)== '@') {
					contieneArroba++;
				}
			}
			
			//Verificar si tiene mas de 8 caracteres
			if(password.length()>8) {
				masDe8Caracteres++;
			}
			
			//Verificar si termina en un número
			char ultimoCaracter = password.charAt(password.length()-1);
			if(ultimoCaracter >= '0' && ultimoCaracter <= '9') {
				terminanEnNumero++;
			}
			
			//Verificar cuál es la más larga
			if(password.length()>longitudMasLarga) {
				longitudMasLarga = password.length();
				masLarga = password;
			}
		}
		
		//Mostrar el resultados
		System.out.println("Cuántas contienen el carácter @: " + contieneArroba);
		System.out.println("Cuántas tienen más de 8 caracteres: " + masDe8Caracteres);
		System.out.println("Cuántas terminan en un  número: " + terminanEnNumero);
		System.out.println("Cuál es la más larga: " + masLarga);
	}

}
