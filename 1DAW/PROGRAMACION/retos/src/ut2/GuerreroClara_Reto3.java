/**
 * 
 */
package ut2;

import java.util.Scanner;

/**
 * 
 */
public class GuerreroClara_Reto3 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int opcion = 0;
		double num1 = 0;
		double num2 = 0;
		double resultado = 0;
		// menu de la calculadora
		System.out.println("/// CALCULADORA ///");
		
		do {
			
		System.out.println("--------------------------");
		System.out.println("Selecione una opción (0-7)");
		System.out.println("--------------------------");
		System.out.println("0. Apagar");
		System.out.println("1. Suma");
		System.out.println("2. Resta");
		System.out.println("3. Multiplicacion");
		System.out.println("4. División");
		System.out.println("5. Raíz cuadrada del segundo número introducido");
		System.out.println("6. Numero factorial del primer número introducido");
		System.out.println("7. Máximo común divisor entre ambos");
		System.out.println("--------------------------");
		System.out.println(">");

		opcion = teclado.nextInt();
		teclado.nextLine();
		
		
		if (opcion != 0) { // If para que si el usuario introduce 0, no le pida introducir numeros para hacer calculos y asi se apaga la calculadora directamente
			
			System.out.println("Introduce el primer número: ");
			num1 = teclado.nextInt();
			teclado.nextLine();
			System.out.println("Introduce el primer número: ");
			num2 = teclado.nextInt();
			teclado.nextLine();
			
		} 

			switch (opcion) {
			case 0: { // apagar calculadora
				System.out.println("CALCULADORA APAGADA");
				break;
			}
			case 1: { // suma
				resultado = num1 + num2;
				break;
			}
			case 2: { // resta
				resultado = num1 - num2;
				break;
			}
			case 3: { // multiplicación
				resultado = num1 * num2;
				break;
			}
			case 4: { // división
				if (num1 == 0 && num2 == 0) {
					System.err.println("No se puede dividir 0 entre 0");
				} else 
					resultado = num1 / num2;
				break;
			}
			case 5: { // raíz cuadrada del segundo número introducido
				resultado = (int) Math.pow(num2,2);
				break;
			}
			case 6: { // número factorial del primer número introducido
				// DE 4 ES 1 * 2 * 3* 4
				break;
			}
			case 7: { // máximo común divisor entre ambos
				break;
			}
			default: { // linea que muestra el programa al introducir un número invalido del menú

				System.err.println("Valor introducido no valido, vuelva a intentar");

			}
			} // última llave del switch
			System.out.println("Resultado: " + resultado);
		} while (opcion != 0); // última llave del do-while
		
		
		// Para los casos 6 y 7 se que se hacen con for

		teclado.close();
	}

}
