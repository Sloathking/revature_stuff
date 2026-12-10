package com.banking.utility;

import java.util.UUID;

public class NumberGenerator {

	public static String generateRef() {
		String refnum = UUID.randomUUID().toString();
		return refnum;
	}
}
