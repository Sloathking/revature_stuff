package com.banking.model;

import java.math.BigDecimal;

public class SavingsAccount extends Account {

	public SavingsAccount(long accId, int custId, String accType, BigDecimal bal) {
		super(accId,custId, accType, bal);
	}

}
