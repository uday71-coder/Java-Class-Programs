class Rectangle {
	private double height, width, area, perimeter;

	public void setHeightWidth(double height1, double width1) {
		height = height1;
		width = width1;
	}

	public void calculateArea() {
		area = width * height;
	}

	public void calculatePerimeter() {
		perimeter = 2 * (width + height);
	}

	public double getArea() {
		return area;
	}

	public double getPerimeter() {
		return perimeter;
	}

}

public class ClassEx5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rectangle r1 = new Rectangle();
		r1.setHeightWidth(22.639, 21.9638);
		r1.calculateArea();
		r1.calculatePerimeter();
		System.out.println("Area = " + r1.getArea() + "\nPerimeter = " + r1.getPerimeter());

	}

}
