class Sample {
	private int a = 10;
	public int b = 20;
	protected int c = 50;
	int d = 80; // default access or no-modifier access.
	
}

public class ClassExample1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Sample ob = new Sample();
		// System.out.println("ob.a = " + ob.a); except private public,protected and
		// default an be accessed outside the class.
		System.out.println("ob.b = " + ob.b);
		System.out.println("ob.c = " + ob.c);
		System.out.println("ob.d = " + ob.d);
	}

}
