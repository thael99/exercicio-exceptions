package model.exceptions;

public class WithdrawLimitException extends WithdrawException {
	private static final long serialVersionUID = 1L;
	public WithdrawLimitException(String msg) {
		super(msg);
	}
}
