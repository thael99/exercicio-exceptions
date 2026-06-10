package model.entities;


import model.exceptions.InsufficientBalanceException;
import model.exceptions.WithdrawLimitException;

public class Account {
	private String number;
	private String holder;
	private Double balance;
	private Double withdrawLimit;

	public Account(String number, String holder, Double balance, Double withdrawLimit) {
		super();
		this.number = number;
		this.holder = holder;
		this.balance = balance;
		this.withdrawLimit = withdrawLimit;
	}

	public String getHolder() {
		return holder;
	}

	public void setHolder(String holder) {
		this.holder = holder;
	}

	public Double getWithdrawLimit() {
		return withdrawLimit;
	}

	public void setWithdrawLimit(Double withdrawLimit) {
		this.withdrawLimit = withdrawLimit;
	}

	public String getNumber() {
		return number;
	}

	public Double getBalance() {
		return balance;
	}
	
	@Override
	public String toString() {
		return "Account "+
		number +
		" of holder " +
		holder +
		" has balance of " +
		balance + 
		" and withdraw limit of " +
		withdrawLimit;
	}
	
	public void deposit (Double amount) {
		balance += amount;
	}
	
	public void withdraw (Double amount) throws WithdrawLimitException, InsufficientBalanceException{
		if (amount > withdrawLimit) {
			throw new WithdrawLimitException("Withdraw requested exceeds withdraw limit");
		}
		if (amount > balance) {
			throw new InsufficientBalanceException("Withdraw requested exceeds account\'s balance");
		}
		balance -= amount;
	}
}
