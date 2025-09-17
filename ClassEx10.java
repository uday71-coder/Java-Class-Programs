import java.util.Scanner;

class Account {
	Scanner sc = new Scanner(System.in);
	private String custName;
	private int accNumber;
	private double balance;

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public int getAccNumber() {
		return accNumber;
	}

	public void setAccNumber(int accNumber) {
		this.accNumber = accNumber;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public void printAccount() {
		System.out.println("Account Details.");
		System.out.println("-".repeat(40));
		System.out.println(
				"Customer Name = " + custName + "\nAccount Number = " + accNumber + "\nAccount Balance = " + balance);
	}

	public void deposit() {
		double amount;
		System.out.println("Enter Amount :");
		amount = sc.nextDouble();

		balance += amount;
		System.out.println("Amount Deposited = " + amount);
	}

	public void withdraw() {
		double amount;
		System.out.println("Enter Amount :");
		amount = sc.nextDouble();
		if (amount > balance) {
			System.out.println("Insufficient Balance..");
		} else {
			balance -= amount;
		}
		System.out.println("Amount Withdrawn.." + amount);
		System.out.println("Remaining Balance = " + balance);
	}
}

public class ClassEx10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account a1 = new Account();
		Scanner sc = new Scanner(System.in);
		int choice;
		a1.setBalance(50000.00);
		System.out.println("1.Deposit\n2.Withdrawl");
		System.out.println("Enter Choice : ");
		choice = sc.nextInt();
		if(choice==1) {
			a1.deposit();
		}else {
			a1.withdraw();
		}
		System.out.println("-".repeat(40));

		a1.setCustName("Uday Sai");
		a1.setAccNumber(214120356);
		
		a1.printAccount();
		System.out.println("-".repeat(40));
		sc.close();
		
	}

}
