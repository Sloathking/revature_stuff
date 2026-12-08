package com.banking.utility;

import java.util.UUID;

public class NumberGenerator {

	public static String generateTransactionRef() {
		String refnum = UUID.randomUUID().toString();
		return "TRF-" + refnum;
	}
}
