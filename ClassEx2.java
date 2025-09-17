class Traingle {
	double base, height, area;
}

public class ClassEx2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Traingle t1 = new Traingle();
		Traingle t2 = new Traingle();

		t1.base = 8.4;
		t1.height = 3.1147;
		t1.area = 0.5 * t1.base * t1.height;
		System.out.println("Triangle1:" + t1.base + " ," + t1.height + " , " + t1.area);

		t2.base = 2.4;
		t2.height = 4.7;
		t2.area = 0.5 * t2.base * t2.height;
		System.out.println("Triangle1:" + t2.base + " ," + t2.height + " ," + t2.area);

	}

}
