# Exp6 - Banking System (Interface + BigDecimal)

## Program

### `src/p7/BankingSystem.java`

```java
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
```

## Output

**Output 1**

![Output 1](output/1.png)

**Output 2**

![Output 2](output/2.png)

**Output 3**

![Output 3](output/3.png)

**Output 4**

![Output 4](output/4.png)

**Output 5**

![Output 5](output/5.png)

**Output 6**

![Output 6](output/6.png)

**Output 7**

![Output 7](output/7.png)

**Output 8**

![Output 8](output/8.png)

**Output 9**

![Output 9](output/9.png)

**Output 10**

![Output 10](output/10.png)
