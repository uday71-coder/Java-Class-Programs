class Employe {
	private String name, jobtitle;
	private double salary;

	public void setName(String name1) {
		name = name1;
	}

	public void setJobtitle(String jobtitle1) {
		jobtitle = jobtitle1;
	}

	public void calculateSalary() {
		if (jobtitle.equals("Manager")) {
			salary = 10000.00;
		} else if (jobtitle.equals("Sales Man")) {
			salary = 5000.00;
		} else if (jobtitle.equals("Accountant")) {
			salary = 50000.00;
		} else {
			salary = 2000.00;
		}
	}

	public void updateSalary(double salary1) {
		salary = salary1;
	}

	public void printNameJobtitle() {
		System.out.println("Employee name = " + name + "\nJob title = " + jobtitle);
	}

	public double getSalary() {
		return salary;
	}
}

public class ClassEx8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employe e1 = new Employe();
		e1.setName("Uday Sai");
		e1.setJobtitle("Accountant");
		e1.calculateSalary();
		e1.printNameJobtitle();
		System.out.println("Salary of the Employee is " + e1.getSalary());
		
		
		System.out.println("-".repeat(50));
		e1.setName("Mukesh");
		e1.setJobtitle("Pune");
		e1.calculateSalary();
		e1.printNameJobtitle();
		System.out.println("Salary of the Employee is " + e1.getSalary());
		System.out.println("-".repeat(50));
		
		
		e1.setName("Harish");
		e1.setJobtitle("Manager");
		e1.calculateSalary();
		e1.printNameJobtitle();
		System.out.println("Salary of the Employee is " + e1.getSalary());
		System.out.println("-".repeat(50));
		
		
		e1.setName("Uday");
		e1.setJobtitle("Manager");
		e1.printNameJobtitle();
		e1.updateSalary(550000);
		System.out.println("Salary of the Employee is " + e1.getSalary());

	}

}
