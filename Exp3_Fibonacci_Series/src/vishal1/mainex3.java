/*
 * Name: VISHAL K
 * Register Number: 2117250020514
 */
package vishal1;
import java.util.Scanner;

public class mainex3 {

	// Recursive method to calculate Fibonacci number
	static int fibonacci(int num) {
		if (num <= 1)
			return num;
		return fibonacci(num - 1) + fibonacci(num - 2);
	}

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Enter N: ");
		int terms = input.nextInt();

		if (terms <= 0) {
			System.out.println("Invalid input");
		} else {
			System.out.println("Fibonacci Sequence:");
			for (int count = 0; count < terms; count++) {
				System.out.print(fibonacci(count) + " ");
			}
			System.out.println();
		}
		input.close();

		System.out.println("================================");
		System.out.println("Name : Vishal K");
		System.out.println("Reg no: 2117250020514");
		System.out.println("================================");
	}
}
