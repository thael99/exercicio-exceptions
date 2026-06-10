package model.exceptions;

public class InsufficientBalanceException extends WithdrawException{
	private static final long serialVersionUID = 1L;
	public InsufficientBalanceException (String msg) {
		super (msg);
	}
}
