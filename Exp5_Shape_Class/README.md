# Exp5 - Shape, Circle and Rectangle Classes

## Program

### `src/vishal1/Mainex5.java`

```java
/*
 * Name: VISHAL K
 * Register Number: 2117250020514
 */
package vishal1;
import java.util.Scanner;

class Shape {
}

class Circle extends Shape {
	static void area(double r) {
		System.out.println("Area of Circle = " + (3.14 * r * r));
	}
}

class Rectangle extends Shape {
	static void area(double l, double w) {
		System.out.println("Area of Rectangle = " + (l * w));
	}
}

public class Mainex5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Circle c = new Circle();
		Rectangle r = new Rectangle();

		System.out.print("Enter Radius: ");
		double x = sc.nextDouble();

		System.out.print("Enter Length: ");
		double l = sc.nextDouble();

		System.out.print("Enter Width: ");
		double w = sc.nextDouble();

		c.area(x);
		r.area(l, w);

		System.out.println("------------------------- ");
		System.out.println(" VISHAL K ");
		System.out.println("2117250020514 ");
		System.out.println("------------------------- ");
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
