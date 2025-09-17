class Dog {
	private String name, breed;

	public void setName(String name1) {
		name = name1;
	}

	public void setBreed(String breed1) {
		breed = breed1;
	}

	public String getName() {
		return name;
	}

	public String getBreed() {
		return breed;
	}
}

public class ClassEx4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d1 = new Dog();
		d1.setName("Tommy");
		d1.setBreed("Golden retreiver");
		System.out.println("Name = " + d1.getName() + "\nDog Breed = " + d1.getBreed());
		System.out.println("-".repeat(35));
		d1.setName("Daisy");
		d1.setBreed("The Beagle");
		System.out.println("Name = " + d1.getName() + "\nDog Breed = " + d1.getBreed());

	}

}
