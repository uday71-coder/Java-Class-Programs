class Triangle1 {
	private double base, height, area;

	public void setBase(double base1) {
		base = base1;
	}

	public void setHeight(double height1) {
		height = height1;

	}

	public void calculateArea() {
		area = 0.5 * base * height;
	}

	public void printArea() {
		System.out.println("area = " + area);
	}
}

public class ClassPrg3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Triangle1 t1 = new Triangle1();
		Triangle1 t2 = new Triangle1();
		
		t1.setBase(2.43);
		t1.setHeight(6.453);
		t1.calculateArea();
		t1.printArea();

		t2.setBase(3.147);
		t2.setHeight(3.147);
		t2.calculateArea();
		t2.printArea();

	}

}
