package util;

import java.util.Scanner;

public class Util {
	public static int pedirNumeroEntero(Scanner sc, String mensaje) {
		String numero;
		boolean seguir = false;
		
		do {
			System.out.println(mensaje);
			numero = sc.nextLine();
			if(numero != null && numero.matches("\\d+")) {
				seguir = true;
			} else {
				System.out.println("Entrada inválida, pruebe otra vez");
			}
		} while(!seguir);
		
		return Integer.parseInt(numero);
	}
	//creamos un metodo bastante sencillo para pedir una cadena de caracteres y poniendo un mensaje(sobre todo para que todo se vea mas ""lindo"" al pedir datos
	public static String pedirString(Scanner sc, String mensaje) {
		System.out.println(mensaje);
		return sc.nextLine();
	}
}
	
	
