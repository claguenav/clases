/**
 * Suma todos los números pares comprendidos entre el 1 y el 10 mediante un bucle.
 */
package bucles;
import java.util.Scanner;

/**
 * 
 */
public class ej09 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num1 = 0;
		int resultado = 0;
		
		System.out.println("Dame un numero:");
		num1 = sc.nextInt();
		
		for (int i = 0 ; i <= num1 ; i +=2) {
			System.out.println(i);
			resultado += i;
			
		}
		// par = dividir entre 2 el resto es 0 num1%2==0
		
		System.out.println(resultado);
		
		sc.close();
	}

}
