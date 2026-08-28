package circles;

public abstract class CircleTemplate {
	final public static double PI = 3.14;
	protected double radius;
	
	public CircleTemplate(double radius) {
		this.radius = radius;
	}

	public double getRadius() {
		return radius;
	}

	public void setRadius(double radius) {
		this.radius = radius;
	}
	
	abstract public double getArea();
	
}
