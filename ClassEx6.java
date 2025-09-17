class Circle {
	private double radius, area, circum;

	public void setRadius(double radius1) {
		radius = radius1;
	}

	public void claculateArea() {
		area = 3.14 * radius * radius;
	}

	public void caluclateCircumference() {
		circum = 2 * 3.14 * radius;
	}

	public double getArea() {
		return area;
	}

	public double getCircumference() {
		return circum;
	}
}

public class ClassEx6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Circle c1 = new Circle();
		c1.setRadius(3.139);
		c1.claculateArea();
		c1.caluclateCircumference();
		System.out.println("Area of circle = " + c1.getArea() + "\nCircumference of circle = " + c1.getCircumference());

	}

}
