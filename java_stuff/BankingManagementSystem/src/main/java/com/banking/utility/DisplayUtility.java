package com.banking.utility;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.banking.model.Account;
import com.banking.model.Customer;
import com.banking.model.Transaction;

/**
 * Formats model objects for console output. Every method RETURNS a String
 * (nothing is printed here), so Main decides how to show it and the formatting
 * is easy to unit test.
 */
public final class DisplayUtility {

	private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	private static final DateTimeFormatter DATE_TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	private static final String BLANK = "-";

	private DisplayUtility() { }   // static helper, no instances

	// Single-record views
	public static String customerDetails(Customer c) {
		if (c == null) return "No customer to display.";
		return details("Customer Details",
				new String[] { "Customer ID", "Name", "Email", "Phone" },
				new String[] { String.valueOf(c.getId()), text(c.getName()), text(c.getEmail()), text(c.getPhoneNumber()) });
	}
 
	public static String accountDetails(Account a) {
		if (a == null) return "No account to display.";
		return details("Account Details",
				new String[] { "Account Number", "Customer ID", "Type", "Balance", "Created" },
				new String[] { String.valueOf(a.getAccId()), String.valueOf(a.getCustomerId()),
						text(a.getAccountType()), money(a.getBalance()), date(a.getCreatedDate()) });
	}
 
	public static String transactionDetails(Transaction t) {
		if (t == null) return "No transaction to display.";
		return details("Transaction Details",
				new String[] { "Transaction ID", "Account Number", "Type", "Amount", "Reference", "Date" },
				new String[] { String.valueOf(t.getTransactionId()), String.valueOf(t.getAccountNumber()),
						text(t.getTransactionType()), signedMoney(t.getAmount()),
						text(t.getTransactionRef()), dateTime(t.getTransactionDate()) });
	}

	// Lists as tables
	public static String customerTable(List<Customer> customers) {
		if (customers == null || customers.isEmpty()) return "No customers found.";
		List<String[]> rows = new ArrayList<>();
		for (Customer c : customers) {
			rows.add(new String[] { String.valueOf(c.getId()), text(c.getName()), text(c.getEmail()), text(c.getPhoneNumber()) });
		}
		return table(new String[] { "ID", "Name", "Email", "Phone" },
				new boolean[] { true, false, false, false }, rows);
	}

	public static String accountTable(List<Account> accounts) {
		if (accounts == null || accounts.isEmpty()) return "No accounts found.";
		List<String[]> rows = new ArrayList<>();
		for (Account a : accounts) {
			rows.add(new String[] { String.valueOf(a.getAccId()), String.valueOf(a.getCustomerId()),
					text(a.getAccountType()), money(a.getBalance()), date(a.getCreatedDate()) });
		}
		return table(new String[] { "Account No", "Customer ID", "Type", "Balance", "Created" },
				new boolean[] { true, true, false, true, false }, rows);
	}

	public static String transactionTable(List<Transaction> transactions) {
		if (transactions == null || transactions.isEmpty()) return "No transactions found.";
		List<String[]> rows = new ArrayList<>();
		for (Transaction t : transactions) {
			rows.add(new String[] { String.valueOf(t.getTransactionId()), dateTime(t.getTransactionDate()),
					text(t.getTransactionType()), signedMoney(t.getAmount()), text(t.getTransactionRef()) });
		}
		return table(new String[] { "ID", "Date", "Type", "Amount", "Reference" },
				new boolean[] { true, false, false, true, false }, rows);
	}

	// Value formatters (public so Main can reuse them in messages) 
	/** 1250 -> $1,250.00   and   -80.5 -> -$80.50 */
	public static String money(BigDecimal amount) {
		if (amount == null) return BLANK;
		String sign = amount.signum() < 0 ? "-" : "";
		return sign + "$" + String.format("%,.2f", amount.abs());
	}
 
	/** Like money() but always shows the sign: +$100.00 / -$100.00 (for transaction amounts). */
	public static String signedMoney(BigDecimal amount) {
		if (amount == null) return BLANK;
		return (amount.signum() < 0 ? "" : "+") + money(amount);
	}
 
	public static String date(LocalDate d) {
		return d == null ? BLANK : d.format(DATE);
	}
 
	public static String dateTime(LocalDateTime dt) {
		return dt == null ? BLANK : dt.format(DATE_TIME);
	}

	// Layout helpers
	private static String text(String s) {
		return (s == null || s.trim().isEmpty()) ? BLANK : s;
	}
 
	/** Title, rule, then aligned "Label : value" lines. */
	private static String details(String title, String[] labels, String[] values) {
		int labelWidth = 0;
		for (String l : labels) labelWidth = Math.max(labelWidth, l.length());
 
		List<String> lines = new ArrayList<>();
		int width = title.length() + 2;
		for (int i = 0; i < labels.length; i++) {
			String line = " " + pad(labels[i], labelWidth, false) + " : " + values[i];
			lines.add(line);
			width = Math.max(width, line.length());
		}
 
		String rule = repeat('=', width);
		StringBuilder sb = new StringBuilder();
		sb.append(rule).append('\n');
		sb.append(' ').append(title).append('\n');
		sb.append(rule).append('\n');
		for (String line : lines) sb.append(line).append('\n');
		sb.append(rule);
		return sb.toString();
	}
 
	/** Builds a bordered table; column widths adapt to the longest cell. */
	private static String table(String[] headers, boolean[] rightAlign, List<String[]> rows) {
		int cols = headers.length;
		int[] widths = new int[cols];
		for (int i = 0; i < cols; i++) widths[i] = headers[i].length();
		for (String[] row : rows) {
			for (int i = 0; i < cols; i++) widths[i] = Math.max(widths[i], row[i].length());
		}
 
		String border = border(widths);
		StringBuilder sb = new StringBuilder();
		sb.append(border).append('\n');
		sb.append(row(headers, widths, new boolean[cols])).append('\n');   // headers are left-aligned
		sb.append(border).append('\n');
		for (String[] r : rows) sb.append(row(r, widths, rightAlign)).append('\n');
		sb.append(border).append('\n');
		sb.append(rows.size()).append(rows.size() == 1 ? " record" : " records");
		return sb.toString();
	}
 
	private static String border(int[] widths) {
		StringBuilder sb = new StringBuilder("+");
		for (int w : widths) sb.append(repeat('-', w + 2)).append('+');
		return sb.toString();
	}
 
	private static String row(String[] cells, int[] widths, boolean[] rightAlign) {
		StringBuilder sb = new StringBuilder("|");
		for (int i = 0; i < cells.length; i++) {
			sb.append(' ').append(pad(cells[i], widths[i], rightAlign[i])).append(" |");
		}
		return sb.toString();
	}
 
	private static String pad(String s, int width, boolean rightAlign) {
		return String.format("%" + (rightAlign ? "" : "-") + width + "s", s);
	}
 
	// String.repeat() only exists in Java 11+, so build it by hand for Java 8
	private static String repeat(char c, int count) {
		char[] chars = new char[count];
		Arrays.fill(chars, c);
		return new String(chars);
	}
}
 