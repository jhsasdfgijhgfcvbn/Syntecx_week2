package Week_2;

import java.util.Scanner;

public class AtmManagementSystem {
	
	private int balance;
	public AtmManagementSystem(int initialBalance) {
		this.balance = initialBalance;
	}
	public int getBalance() {
		return this.balance;
	}
	public boolean withdrawl(int amount) {
		if(amount > this.balance) {
			return false;
		}
		this.balance -= amount;
		return true;
	}
	public void deposit(int amount) {
		this.balance +=amount;
	}
	
	public static void main(String[] args) {
		
		Scanner ins = new Scanner(System.in);
		
		AtmManagementSystem atm = new AtmManagementSystem(1000);
		
		while(true) {
			System.out.println("1. View Balance");
			System.out.println("2. Withdrawl");
			System.out.println("3. Deposite");
			System.out.println("4. Exit");
			System.out.println("Enter your choice:");
			int choice = ins.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("Your Balance is: "+atm.getBalance());
				break;
			case 2:
				System.out.println("Enter the Amount to withdrawl: ");
				int wdamount = ins.nextInt();
				boolean success = atm.withdrawl(wdamount);
				if(success) {
					System.out.println("Withdrawl Successful");
				}else {
					System.out.println("Insufficient Balance...");
				}
				break;
			case 3:
				System.out.println("Enter the amount to deposite: ");
				int dpamoount = ins.nextInt();
				atm.deposit(dpamoount);
				System.out.println("Deposite Successful");
				break;
			case 4:
				System.out.println("Thanks for using ATM!");
				System.exit(0);
				break;
			default:
				System.out.println("Invalid Choice!");
			}
			
		}
	}

}
