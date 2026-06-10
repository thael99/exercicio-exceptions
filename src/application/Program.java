package application;

import java.util.Scanner;

import model.entities.Account;
import model.exceptions.InsufficientBalanceException;
import model.exceptions.WithdrawException;
import model.exceptions.WithdrawLimitException;

public class Program {
	public static void main (String args[]) {
		Scanner sc = new Scanner (System.in);
		System.out.print("type account's number: ");
		String accountNumber = sc.nextLine();
		System.out.print("type account's holder: ");
		String accountHolder = sc.nextLine();
		//sc.nextLine();
		System.out.print("type account's balance: ");
		double accountBalance = sc.nextDouble();
		System.out.print("type account's withdraw limit: ");
		double accountWithdrawLimit = sc.nextDouble();
		Account account1 = new Account(accountNumber, accountHolder, accountBalance, accountWithdrawLimit);
		System.out.println(account1);
		System.out.println("Type the withdraw's value: ");
		double withdrawValue = sc.nextDouble();
		try {
			account1.withdraw(withdrawValue);
		}catch (WithdrawException e) {
			System.out.println("Exception no saque: " + e.getMessage());
			e.printStackTrace();
		}
		System.out.println(account1);
		
		/*catch (WithdrawLimitException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InsufficientBalanceException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		
	}
}
