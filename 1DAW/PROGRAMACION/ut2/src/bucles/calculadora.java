/**
 * 
 */
package bucles;
import java.util.Scanner;
/**
 * 
 */
public class calculadora {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int num1 = 0;
		int num2 = 0;
		int opcion = 0;
		int resultado = 0;
		
		System.out.println("==================================");
		System.out.println("///       CALCULADORA          ///");
		do {
			System.out.println("----------------------------------");
			System.out.println("  -1. Apagar");
			System.out.println("  1. Suma            2. Resta");
			System.out.println("  3. Multiplicación  4. División");
			System.out.println("  5. Resto           6. Máximo");
			System.out.println("  7. Mínimo");
			System.out.println("==================================");
			System.out.print("Elige una opción (0-5) > ");
			opcion = teclado.nextInt();
			teclado.nextLine();

			
			System.out.println("Por favor introduce el primer numero");
			num1 = teclado.nextInt();
			teclado.nextLine();
			System.out.println("Por favor introduce el segundo numero");
			num2 = teclado.nextInt();
			teclado.nextLine();

			
			switch (opcion) {
			case 1:{
				resultado = num1 + num2;
				break;
			}
			case 2:{
				resultado = num1 - num2;
				break;
				
			}
			case 3:{
				resultado = num1 * num2;
				System.out.println("El resultado es: " + resultado);
				break;
			}
			case 4:{
				if (num1 == 0 || num2 == 0) {
					System.err.println("No puedes introducir 0, por favor intenta de nuevo.");
				} else
					resultado = num1 / num2;
				
				break;
			}
			case 5:{
				resultado = num1 % num2;
				break;
			}
			case 6:{
				resultado = num1 + num2;
				System.out.println("El resultado es: " + resultado);
				break;
			}
			case 7:{
				resultado = num1 + num2;		
				break;
			}
			default: {
				System.out.println("Opcion no valida vuelve a introducir un número");
				
			}
			}
			System.out.println("El resultado es: " + resultado);			
			} while (opcion != -1);
				System.out.println("Calculadora apagada");
			
		
		
		teclado.close();
	}
	
	

}
