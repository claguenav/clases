/**
 * Suma los primeros N números naturales (del 1 al N) asegurando que el bloque se ejecute al menos una vez.
 */
package bucles;
import java.util.Scanner;

/**
 * 
 */
public class ej08 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num1 = 0;
		int resultado = 0;
		System.out.println("Dame un numero");
		num1 = sc.nextInt();
		
		for (int i = 1 ; i <= num1; i++) {
			
			resultado += i;
			
		}
		System.out.println(resultado);
		
		
		sc.close();
	}

}
