package day03;

public class Circle {
	final double PI = 3.14;
	double radius;
	public Circle(double radius){
		this.radius = radius;
	}
	
	double getArea() {
		return PI * radius * radius;
	}
}
