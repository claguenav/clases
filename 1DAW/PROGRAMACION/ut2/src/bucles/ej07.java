/**
 * Calcula el factorial de un número entero positivo
 * 
 *  N (ej. 5! = 5 x 4 x 3 x 2 x 1 = 120).
 */
package bucles;
import java.util.Scanner;

/**
 * 
 */
public class ej07 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Scanner buclefor = new Scanner(System.in);
		int num1 = 0;
		int resultado = 1;
		
		System.out.println("Dime un numero");
		num1 = buclefor.nextInt();
		
		for(int i = num1; i > 0 ; i -- ) {
			 resultado *= i;
			
		}
		
		System.out.println(resultado);
	
		
		
		
		
		
		buclefor.close();
	}

}
