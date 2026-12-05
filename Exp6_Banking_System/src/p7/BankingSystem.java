/*
 * Name: VISHAL K
 * Register Number: 2117250020514
 */
package p7;

import java.math.BigDecimal;
import java.util.Scanner;

interface BankAccount {
	boolean deposit(BigDecimal amount);
	boolean withdraw(BigDecimal amount);
	BigDecimal getBalance();
}

class SavingsAccount implements BankAccount {
	private BigDecimal balance;

	SavingsAccount(BigDecimal initialBalance) {
		this.balance = initialBalance;
	}

	@Override
	public boolean deposit(BigDecimal amount) {
		if (amount.signum() <= 0) {
			System.out.println("Invalid deposit amount");
			return false;
		}
		balance = balance.add(amount);
		System.out.println("Balance = " + balance.toPlainString());
		return true;
	}

	@Override
	public boolean withdraw(BigDecimal amount) {
		if (amount.signum() <= 0) {
			System.out.println("Invalid withdrawal amount");
			return false;
		}
		if (amount.compareTo(balance) > 0) {
			System.out.println("Insufficient balance");
			return false;
		}
		balance = balance.subtract(amount);
		if (balance.signum() == 0) {
			System.out.println("Withdrawal successful, Balance = 0");
		} else {
			System.out.println("Final Balance = " + balance.toPlainString());
		}
		return true;
	}

	@Override
	public BigDecimal getBalance() {
		return balance;
	}
}

public class BankingSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter initial balance: ");
		BankAccount account = new SavingsAccount(sc.nextBigDecimal());
		boolean lastSucceeded = true;
		boolean running = true;

		while (running) {
			System.out.println("\n1. Deposit  2. Withdraw  3. Check Balance  4. Exit");
			System.out.print("Menu Choice = ");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.print("Deposit = ");
				lastSucceeded = account.deposit(sc.nextBigDecimal());
				break;
			case 2:
				System.out.print("Withdraw = ");
				lastSucceeded = account.withdraw(sc.nextBigDecimal());
				break;
			case 3:
				System.out.println("Balance = " + account.getBalance().toPlainString());
				break;
			case 4:
				running = false;
				break;
			default:
				System.out.println("Invalid choice");
			}
		}

		if (lastSucceeded) {
			System.out.println("Final Balance = " + account.getBalance().toPlainString());
		} else {
			System.out.println("Balance remains " + account.getBalance().toPlainString());
		}
		sc.close();
		System.out.println("-------------------");
		System.out.println("Name: VISHAL K");
		System.out.println("Reg no: 2117250020514");
		System.out.println("-------------------");
	}
}
