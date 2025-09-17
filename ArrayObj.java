class Employee3 {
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
		return "Employee3 [ename=" + ename + ", empno=" + empno + "]";
	}

}

public class ArrayObj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee3 e[] = new Employee3[3];
		// e[0]=new Employee3();
		// e[1]=new Employee3();
		// e[2]=new Employee3();

		for (int i = 0; i < e.length; i++) {
			e[i] = new Employee3();
		}

		e[0].setEname("A");
		e[0].setEmpno(236);

		e[1].setEname("B");
		e[1].setEmpno(237);

		e[2].setEname("D");
		e[2].setEmpno(240);

		int sumOfEmpno = 0;

		for (int i = 0; i < e.length; i++) {
			System.out.println(e[i]);
			sumOfEmpno += e[i].getEmpno();

		}
		System.out.println("Sum of Employee Numbers :" + sumOfEmpno);

	}

}
