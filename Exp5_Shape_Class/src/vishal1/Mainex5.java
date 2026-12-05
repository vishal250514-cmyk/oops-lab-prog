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
