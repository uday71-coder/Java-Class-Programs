class Person {
	private String name;
	private int age;

	public void setName(String name1) {
		name = name1;
	}

	public void setAge(int age1) {
		age = age1;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}
}

public class ClassEx3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person p1 = new Person();
		p1.setName("King");
		p1.setAge(25);
		System.out.println("Name = " + p1.getName() + "--Age = " + p1.getAge());
		p1.setAge(30);
		System.out.println("Name = " + p1.getName() + "--Age = " + p1.getAge());
		p1.setAge(p1.getAge() + 2);
		System.out.println("Name = " + p1.getName() + "--Age = " + p1.getAge());
		p1.setAge(p1.getAge() + 4);
		System.out.println("Name = " + p1.getName() + "--3Age = " + p1.getAge());

	}

}
