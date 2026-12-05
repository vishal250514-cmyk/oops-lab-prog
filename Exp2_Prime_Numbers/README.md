# Exp2 - Prime Number Check and Prime Range

## Program

### `src/Mainex2.java`

```java
/*
 * Name: VISHAL K
 * Register Number: 2117250020514
 */
import java.util.Scanner;

public class Mainex2 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("1. Check Prime");
		System.out.println("2. Range of Prime Numbers");
		System.out.print("Enter your choice: ");
		int choice = sc.nextInt();

		switch (choice) {
		case 1:
			System.out.print("Enter a number: ");
			if (sc.hasNextInt()) {
				int n = sc.nextInt();
				if (n > 1) {
					int d = 0;
					for (int i = 2; i < n; i++) {
						if (n % i == 0) {
							d = i;
							break;
						}
					}
					if (d == 0)
						System.out.println(n + " is Prime");
					else
						System.out.println(n + " is Not Prime");
				} else {
					System.out.println(n + " not a prime number");
				}
			} else {
				System.out.println("Invalid input");
			}
			break;

		case 2:
			System.out.print("Enter start and end: ");
			if (sc.hasNextInt()) {
				int start = sc.nextInt();
				if (sc.hasNextInt()) {
					int end = sc.nextInt();
					System.out.println("Prime numbers:");
					for (int n = start; n <= end; n++) {
						int count = 0;
						for (int i = 1; i <= n; i++) {
							if (n % i == 0)
								count++;
						}
						if (count == 2)
							System.out.println(n + " ");
					}
				} else {
					System.out.println("Invalid input");
				}
			} else {
				System.out.println("Invalid input");
			}
			break;

		default:
			System.out.println("Invalid choice");
		}
		System.out.println("==========================");
		System.out.println("Name : Vishal K ");
		System.out.println("Register number:2117250020514");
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
