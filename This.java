class Employee2{
	private String ename;
	private int empno;
	
	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public int getEmpno() {
		return empno;
	}

	public void setEmpno(int empno) {
		this.empno = empno;
	}

	@Override
	public String toString() {
		return "Employee2 [ename=" + ename + ", empno=" + empno + "]";
	}
	
}

public class This {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee2 e = new Employee2();
		e.setEname("King");
		e.setEmpno(105);
		
		System.out.println("e: " + e);
		
		Employee2 e2 = new Employee2();
		e2.setEmpno(700);
		e2.setEname("Queen");
		System.out.println("e2=" + e2);
		


	}

}
