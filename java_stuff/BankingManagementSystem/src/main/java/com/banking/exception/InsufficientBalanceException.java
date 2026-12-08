package com.banking.exception;

public class InsufficientBalanceException extends Throwable {

	private static final long serialVersionUID = 1L;
	public InsufficientBalanceException(String msg) {
		super(msg);
	}
}
