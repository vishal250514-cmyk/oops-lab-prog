# Exp3 - Fibonacci Series (Recursion)

## Program

### `src/vishal1/mainex3.java`

```java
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
