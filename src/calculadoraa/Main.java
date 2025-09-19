package calculadoraa;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		//Crear scaner para leer las entradas del usuario
		Scanner scanner = new Scanner(System.in);
		
		//Mensaje bienvenida con explicaciones
		System.out.println("Bienvenido a la calculadora.\nEscribir en orden los 2 numeros a operar y el operador\n(+, -, *, /)");

		//Try catch para manejar excepciones de entradas de usuario para el primer y segundo número
		try {
			//Preguntar 2 números y operador, en orden
			float num1 = scanner.nextFloat();
			float num2 = scanner.nextFloat();
			scanner.nextLine();
			String operador = scanner.nextLine();
			
			//Hacer la operacion (Ver función calcular) e imprimir el valor devuelto
			System.out.println("Resultado: " + calcular(num1, num2, operador));
			
		//Manejar excepciones y mandar mensaje de error
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
			System.out.println("Cerrando programa");
		}
		
		//Cerrar Scanner
		scanner.close();

	}

	//FUNCION: Calcular los dos números con el operador pedidos en la función main
	public static float calcular(float num1, float num2, String operador) {
		
		//Variable del resultado, 0 por predeterminado para inicializarla
		float resultado = 0;
		
		//Calcular operación en base al operador
		switch (operador) {
		case "+": //SUMA
			resultado = num1 + num2;
			break;
		case "-": //RESTA
			resultado = num1 - num2;
			break;
		case "*": //MULTIPLICACIÓN
			resultado = num1 * num2;
			break;
		case "/": //DIVISIÓN
			resultado = num1 / num2;
			break;
		default: //Operador no apto
			System.out.println("Operador invalido, cerrando programa");
			System.exit(0);
			break;
		}
		//Devolver resultado
		return resultado;
	}
}
