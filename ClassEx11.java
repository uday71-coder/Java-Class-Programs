class Student {
	private String studName, result;
	private int rn, sub1, sub2, sub3, total = 0;
	private double avg;

	public String getResult() {
		return result;
	}

	public int getTotal() {
		return total;
	}

	public double getAvg() {
		return avg;
	}

	public void setStudName(String studName) {
		this.studName = studName;
	}

	public void setRn(int rn) {
		this.rn = rn;
	}

	public void setSub1(int sub1) {
		this.sub1 = sub1;
	}

	public void setSub2(int sub2) {
		this.sub2 = sub2;
	}

	public void setSub3(int sub3) {
		this.sub3 = sub3;
	}

	public void calculateTotal() {
		total = sub1 + sub2 + sub3;
	}

	public void calculateAvg() {
		avg = total / 3.0;
	}

	public void calculateResult() {
		if (sub1 >= 35 && sub2 >= 35 && sub3 >= 35) {
			result = "PASS";
		} else {
			result = "FAIL";
		}
	}

	@Override
	public String toString() {
		return "Student [studName=" + studName + ", result=" + result + ", rn=" + rn + ", sub1=" + sub1 + ", sub2="
				+ sub2 + ", sub3=" + sub3 + ", total=" + total + ", avg=" + avg + ", getResult()=" + getResult()
				+ ", getTotal()=" + getTotal() + ", getAvg()=" + getAvg() + "]";
	}

}

public class ClassEx11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student();
		s1.setStudName("Uday");
		s1.setRn(502);
		s1.setSub1(63);
		s1.setSub2(78);
		s1.setSub3(98);
		s1.calculateTotal();
		s1.calculateAvg();
		s1.calculateResult();
		System.out.println(s1);

	}

}
