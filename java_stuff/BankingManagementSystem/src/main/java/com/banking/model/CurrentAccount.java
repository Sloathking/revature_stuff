package com.banking.model;

import java.math.BigDecimal;

public class CurrentAccount extends Account {

	public CurrentAccount(long accId, int custId, String accType, BigDecimal bal) {
		super(accId, custId, accType, bal);
	}

}
