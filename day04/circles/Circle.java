package circles;

public class Circle extends CircleTemplate {

	public Circle(double radius) {
		super(radius);
	}

	public double getArea() {
		return PI * radius * radius;
	}
}
