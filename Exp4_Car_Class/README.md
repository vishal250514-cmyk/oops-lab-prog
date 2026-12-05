# Exp4 - Car Class (Start / Stop / Change Colour)

## Program

### `src/vishal1/Mainex4.java`

```java
/*
 * Name: VISHAL K
 * Register Number: 2117250020514
 */
package vishal1;
import java.util.Scanner;

class Car {
	String model, color;
	boolean running;

	Car(String m, String c) {
		model = m;
		color = c;
	}

	void start() {
		running = true;
		System.out.println(model + " (" + color + ") has started.");
	}

	void stop() {
		running = false;
		System.out.println(model + " (" + color + ") has stopped.");
	}
}

public class Mainex4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter number of cars: ");
		int n = sc.nextInt();
		sc.nextLine(); // consume leftover newline

		Car[] cars = new Car[n];

		for (int i = 0; i < n; i++) {
			System.out.println("\nCar " + (i + 1) + ":");

			System.out.print("Enter car model: ");
			String model = sc.nextLine();
			if (model.isEmpty()) {
				model = null;
			}

			System.out.print("Enter car color: ");
			String color = sc.nextLine();
			if (color.isEmpty()) {
				color = null;
			}

			cars[i] = new Car(model, color);
		}

		String choice = "";
		while (!choice.equalsIgnoreCase("exit")) {
			System.out.print("\nEnter 'start', 'stop', 'change' or 'exit': ");
			choice = sc.nextLine();

			if (choice.equalsIgnoreCase("start")) {
				for (Car car : cars) {
					car.start();
				}
			} else if (choice.equalsIgnoreCase("stop")) {
				for (Car car : cars) {
					car.stop();
				}
			} else if (choice.equalsIgnoreCase("change")) {
				System.out.print("Enter new color: ");
				String newColor = sc.nextLine();
				if (newColor.isEmpty()) {
					newColor = null;
				}
				for (Car car : cars) {
					car.color = newColor;
				}
			} else if (!choice.equalsIgnoreCase("exit")) {
				System.out.println("Invalid choice.");
			}
		}
		sc.close();
		System.out.println("------------------------------------");
		System.out.println("VISHAL.K");
		System.out.println("2117250020514");
		System.out.println("------------------------------------");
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
