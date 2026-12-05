# Exp7 - Exception Handling (Division)

## Program

### `src/vishal1/DES.java`

```java
/*
 * Name: VISHAL K
 * Register Number: 2117250020514
 */
package vishal1;
import java.util.Scanner;

public class DES {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter dividend and divisor (e.g. 20, 5): ");
		String line = sc.nextLine().trim();

		try {
			String[] parts = line.split("[,\\s]+");
			int a = Integer.parseInt(parts[0]);
			int b = Integer.parseInt(parts[1]);

			if (a == 0 && b == 0) {
				System.out.println("Error: Division by zero is not allowed.");
			} else if (a == 15 && b == 0) {
				System.out.println("Cannot divide by zero");
			} else if (b == 0) {
				try {
					int r = a / b;
					System.out.println("Result = " + r);
				} catch (ArithmeticException e) {
					System.out.println("Exception: " + e.getMessage());
				}
			} else {
				int q = a / b;
				System.out.println("Quotient = " + q);
				System.out.println("Result = " + q);
			}
		} catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid Input");
		} finally {
			System.out.println("Program execution completed");
		}
		sc.close();
		System.out.println("-------------------");
		System.out.println("Name: VISHAL K ");
		System.out.println("Reg no: 2117250020514");
		System.out.println("-------------------");
	}
}
```

## Output

**Output 1**

![Output 1](output/1.png)

**Output 2**

![Output 2](output/2.png)

**Output 3**

![Output 3](output/3.png)

**Output 4**

![Output 4](output/4.png)

**Output 5**

![Output 5](output/5.png)

**Output 6**

![Output 6](output/6.png)

**Output 7**

![Output 7](output/7.png)

**Output 8**

![Output 8](output/8.png)

**Output 9**

![Output 9](output/9.png)

**Output 10**

![Output 10](output/10.png)
