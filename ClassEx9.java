class Emp {
	private String empName;
	private String jobTitle;
	private double salary;

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public void calculateSalary() {
		if (jobTitle.equals("Manager")) {
			salary = 10000.00;
		} else if (jobTitle.equals("Sales Man")) {
			salary = 5000.00;
		} else if (jobTitle.equals("Accountant")) {
			salary = 50000.00;
		} else {
			salary = 2000.00;
		}
	}

}

public class ClassEx9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Emp e1 = new Emp();
		e1.setEmpName("Uday");
		e1.setJobTitle("Manager");
		e1.calculateSalary();
		System.out.println("Employee name = " + e1.getEmpName() + "\nJob Title = " + e1.getJobTitle() + "\nSalary = "
				+ e1.getSalary());
		e1.setSalary(e1.getSalary() + 5000);
		System.out.println("After Salary incremented....");
		System.out.println("Employee name = " + e1.getEmpName() + "\nJob Title = " + e1.getJobTitle() + "\nSalary = "
				+ e1.getSalary());
		System.out.println("-".repeat(50));

		Emp e2 = new Emp();
		e2.setEmpName("Harish");
		e2.setJobTitle("Accountant");
		e2.calculateSalary();
		e2.setSalary(e1.getSalary() + 50000);
		System.out.println("Employee name = " + e2.getEmpName() + "\nJob Title = " + e2.getJobTitle() + "\nSalary = "
				+ e2.getSalary());

	}

}
