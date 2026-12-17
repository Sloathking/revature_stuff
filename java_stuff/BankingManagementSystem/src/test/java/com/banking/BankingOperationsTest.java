package com.banking;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.MockedStatic;

import com.banking.database.DBConnection;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.Account;
import com.banking.model.Customer;
import com.banking.model.Transaction;
import com.banking.operations.BankingOperations;

/**
 * Unit tests for BankingOperations. No real database is used:
 * DBConnection.getConnection() is mocked (static mocking needs mockito-inline),
 * and the JDBC objects (Connection, PreparedStatement, ResultSet) are mocks.
 */
class BankingOperationsTest {

	private MockedStatic<DBConnection> dbMock;
	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;
	private BankOperations bank;

	@BeforeEach
	void setUp() throws Exception {
		conn = mock(Connection.class);
		ps = mock(PreparedStatement.class);
		rs = mock(ResultSet.class);

		dbMock = mockStatic(DBConnection.class);
		dbMock.when(DBConnection::getConnection).thenReturn(conn);

		when(conn.prepareStatement(anyString())).thenReturn(ps);
		when(conn.prepareStatement(anyString(), anyInt())).thenReturn(ps);
		when(ps.executeQuery()).thenReturn(rs);
		when(ps.executeUpdate()).thenReturn(1);
		when(ps.getGeneratedKeys()).thenReturn(rs);

		bank = new BankingOperations();
	}

	@AfterEach
	void tearDown() {
		// static mocks are thread-local and MUST be closed
		dbMock.close();
	}

	// ---------- helpers ----------

	/** Makes the ResultSet look like one row of the accounts table. */
	private void stubAccountColumns(String balance) throws SQLException {
		when(rs.getLong("account_number")).thenReturn(1001L);
		when(rs.getInt("customer_id")).thenReturn(1);
		when(rs.getString("account_type")).thenReturn("Savings");
		when(rs.getBigDecimal("balance")).thenReturn(new BigDecimal(balance));
		when(rs.getDate("created_date")).thenReturn(Date.valueOf("2026-12-01"));
	}

	/** Makes the ResultSet look like one row of the transactions table. */
	private void stubTransactionColumns(String type, String amount, String ref) throws SQLException {
		when(rs.getInt("transaction_id")).thenReturn(7);
		when(rs.getString("transaction_type")).thenReturn(type);
		when(rs.getBigDecimal("amount")).thenReturn(new BigDecimal(amount));
		when(rs.getString("transaction_ref")).thenReturn(ref);
		when(rs.getTimestamp("transaction_date")).thenReturn(Timestamp.valueOf("2026-12-02 10:30:00"));
	}

	// ---------- createCustomer ----------

	@Test
	void createCustomer_returnsGeneratedId() throws Exception {
		when(rs.next()).thenReturn(true);
		when(rs.getInt(1)).thenReturn(42);

		Integer id = bank.createCustomer("Ada", "ada@example.com", "5551234");

		assertEquals(42, id.intValue());
		verify(ps).setString(1, "Ada");
		verify(ps).setString(2, "ada@example.com");
		verify(ps).setString(3, "5551234");
	}

	@Test
	void createCustomer_throwsWhenNoKeyGenerated() throws Exception {
		when(rs.next()).thenReturn(false);

		assertThrows(SQLException.class, () -> bank.createCustomer("Ada", "ada@example.com", "5551234"));
	}

	@Test
	void createCustomer_duplicateEmailPropagatesSqlException() throws Exception {
		// MySQL error 1062 = duplicate entry (unique email rule)
		when(ps.executeUpdate()).thenThrow(new SQLException("Duplicate entry", "23000", 1062));

		SQLException e = assertThrows(SQLException.class,
				() -> bank.createCustomer("Ada", "ada@example.com", "5551234"));
		assertEquals(1062, e.getErrorCode());
	}

	// ---------- getCustomer ----------

	@Test
	void getCustomer_returnsMappedCustomer() throws Exception {
		when(rs.next()).thenReturn(true);
		when(rs.getInt("customer_id")).thenReturn(5);
		when(rs.getString("customer_name")).thenReturn("Ada");
		when(rs.getString("email")).thenReturn("ada@example.com");
		when(rs.getString("phone")).thenReturn("5551234");

		Customer c = bank.getCustomer(5);

		assertEquals(5, c.getId());
		assertEquals("Ada", c.getName());
		assertEquals("ada@example.com", c.getEmail());
		assertEquals("5551234", c.getPhoneNumber());
		verify(ps).setInt(1, 5);
	}

	@Test
	void getCustomer_throwsWhenNotFound() throws Exception {
		when(rs.next()).thenReturn(false);

		assertThrows(SQLException.class, () -> bank.getCustomer(999));
	}

	// ---------- createAccount / getAccount / getAccounts ----------

	@Test
	void createAccount_returnsGeneratedAccountNumber() throws Exception {
		when(rs.next()).thenReturn(true);
		when(rs.getLong(1)).thenReturn(1001L);

		Long accNo = bank.createAccount(1, "Savings");

		assertEquals(1001L, accNo.longValue());
		verify(ps, times(2)).setInt(1, 1);
		verify(ps).setString(2, "Savings");
	}

	@Test
	void getAccount_returnsMappedAccount() throws Exception, InvalidAccountException {
		when(rs.next()).thenReturn(true);
		stubAccountColumns("500.00");

		Account acc = bank.getAccount(1001L);

		assertEquals(1001L, acc.getAccId());
		assertEquals(1, acc.getCustomerId());
		assertEquals("Savings", acc.getAccountType());
		assertEquals(new BigDecimal("500.00"), acc.getBalance());
		assertEquals(LocalDate.of(2026, 12, 1), acc.getCreatedDate());
	}

	@Test
	void getAccount_throwsInvalidAccountWhenMissing() throws Exception {
		when(rs.next()).thenReturn(false);

		assertThrows(InvalidAccountException.class, () -> bank.getAccount(1234L));
	}

	@Test
	void getAccounts_returnsAllRows() throws Exception, InvalidAccountException {
		Statement st = mock(Statement.class);
		when(conn.createStatement()).thenReturn(st);
		when(st.executeQuery(anyString())).thenReturn(rs);
		when(rs.next()).thenReturn(true, true, false);
		stubAccountColumns("500.00");

		List<Account> accounts = bank.getAccounts();

		assertEquals(2, accounts.size());
	}
	
	// ---------- getAccountsForCustomer ----------

	@Test
	void getAccountsForCustomer_returnsAllRowsForThatCustomer() throws Exception {
		when(rs.next()).thenReturn(true, true, false);
		stubAccountColumns("500.00");

		List<Account> accounts = bank.getAccountsForCustomer(1);

		assertEquals(2, accounts.size());
		verify(ps).setInt(1, 1);                       // customer ID is bound as the parameter
	}

	@Test
	void getAccountsForCustomer_mapsColumnsCorrectly() throws Exception {
		when(rs.next()).thenReturn(true, false);
		stubAccountColumns("500.00");

		Account acc = bank.getAccountsForCustomer(1).get(0);

		assertEquals(1001L, acc.getAccId());
		assertEquals(1, acc.getCustomerId());
		assertEquals("Savings", acc.getAccountType());
		assertEquals(new BigDecimal("500.00"), acc.getBalance());
		assertEquals(LocalDate.of(2026, 12, 1), acc.getCreatedDate());
	}

	@Test
	void getAccountsForCustomer_returnsEmptyListWhenCustomerHasNoAccounts() throws Exception {
		when(rs.next()).thenReturn(false);

		List<Account> accounts = bank.getAccountsForCustomer(99);

		assertNotNull(accounts);
		assertTrue(accounts.isEmpty());
	}

	@Test
	void getAccountsForCustomer_filtersByCustomerIdInQuery() throws Exception {
		when(rs.next()).thenReturn(false);

		bank.getAccountsForCustomer(1);

		verify(conn).prepareStatement(contains("where customer_id = ?"));
	}

	@Test
	void getAccountsForCustomer_propagatesSqlException() throws Exception {
		when(ps.executeQuery()).thenThrow(new SQLException("boom"));

		assertThrows(SQLException.class, () -> bank.getAccountsForCustomer(1));
	}

	// ---------- getTransactions ----------

	@Test
	void getTransactions_returnsMappedRows() throws Exception, InvalidAccountException {
		// 1st next() -> getAccount finds the account, then the loop: one row, then end
		when(rs.next()).thenReturn(true, true, false);
		stubAccountColumns("500.00");
		stubTransactionColumns("DEPOSIT", "100.00", "DEP-1001");

		List<Transaction> list = bank.getTransactions(1001L);

		assertEquals(1, list.size());
		Transaction t = list.get(0);
		assertEquals("DEPOSIT", t.getTransactionType());
		assertEquals(new BigDecimal("100.00"), t.getAmount());
		assertEquals("DEP-1001", t.getTransactionRef());
		verify(ps, times(2)).setLong(1, 1001L);
	}

	@Test
	void getTransactions_emptyHistoryReturnsEmptyList() throws Exception, InvalidAccountException {
		when(rs.next()).thenReturn(true, false);
		stubAccountColumns("0.00");

		assertTrue(bank.getTransactions(1001L).isEmpty());
	}

	@Test
	void getTransactions_throwsInvalidAccountWhenMissing() throws Exception {
		when(rs.next()).thenReturn(false);

		assertThrows(InvalidAccountException.class, () -> bank.getTransactions(1234L));
	}

	// ---------- deposit ----------

	@Test
	void deposit_updatesBalanceRecordsTransactionAndCommits() throws Exception, InvalidAccountException {
		when(rs.next()).thenReturn(true);
		stubAccountColumns("500.00");
		BigDecimal amount = new BigDecimal("100.00");

		bank.deposit(1001L, amount);

		verify(conn).setAutoCommit(false);
		verify(ps).setBigDecimal(1, amount);          // balance = balance + ?
		verify(ps).setString(2, "DEPOSIT");           // transaction type
		verify(conn).commit();
		verify(conn, never()).rollback();
	}

	@Test
	void deposit_rollsBackWhenTransactionInsertFails() throws Exception {
		when(rs.next()).thenReturn(true);
		stubAccountColumns("500.00");
		// 1st executeUpdate (balance) succeeds, 2nd (transaction insert) fails
		when(ps.executeUpdate()).thenReturn(1).thenThrow(new SQLException("boom"));

		assertThrows(SQLException.class, () -> bank.deposit(1001L, new BigDecimal("100.00")));

		verify(conn).rollback();
		verify(conn, never()).commit();
	}

	@Test
	void deposit_throwsInvalidAccountAndTouchesNothing() throws Exception {
		when(rs.next()).thenReturn(false);

		assertThrows(InvalidAccountException.class, () -> bank.deposit(1234L, new BigDecimal("100.00")));

		verify(conn, never()).setAutoCommit(anyBoolean());
		verify(conn, never()).commit();
	}

	@Test
	void deposit_rejectsNonPositiveAmount() throws Exception {
		when(rs.next()).thenReturn(true);
		stubAccountColumns("500.00");

		assertThrows(IllegalArgumentException.class, () -> bank.deposit(1001L, BigDecimal.ZERO));
		assertThrows(IllegalArgumentException.class, () -> bank.deposit(1001L, new BigDecimal("-5")));
	}

	// ---------- withdraw ----------

	@Test
	void withdraw_deductsBalanceStoresNegativeTransactionAndCommits() throws Exception, InvalidAccountException, InsufficientBalanceException {
		when(rs.next()).thenReturn(true);
		stubAccountColumns("500.00");
		BigDecimal amount = new BigDecimal("100.00");

		bank.withdraw(1001L, amount);

		// once for the balance update (index 1) and once for the transaction row (index 3)
		verify(ps, times(2)).setBigDecimal(anyInt(), eq(amount.negate()));
		verify(ps).setString(2, "WITHDRAWAL");          // must match the CHECK constraint in bank_proj.sql
		verify(conn).commit();
		verify(conn, never()).rollback();
	}

	@Test
	void withdraw_throwsInsufficientBalanceAndRollsBack() throws Exception {
		when(rs.next()).thenReturn(true);
		stubAccountColumns("50.00");

		assertThrows(InsufficientBalanceException.class, () -> bank.withdraw(1001L, new BigDecimal("100.00")));

		verify(conn).rollback();
		verify(conn, never()).commit();
		verify(ps, never()).executeUpdate();          // no balance change, no transaction row
	}

	@Test
	void withdraw_allowsWithdrawingExactBalance() throws Exception, InvalidAccountException, InsufficientBalanceException {
		when(rs.next()).thenReturn(true);
		stubAccountColumns("100.00");

		bank.withdraw(1001L, new BigDecimal("100.00"));

		verify(conn).commit();
	}

	@Test
	void withdraw_throwsInvalidAccountWhenMissing() throws Exception {
		when(rs.next()).thenReturn(false);

		assertThrows(InvalidAccountException.class, () -> bank.withdraw(1234L, new BigDecimal("10.00")));
	}

	// ---------- transfer ----------

	@Test
	void transfer_sameAccountIsRejectedBeforeConnecting() {
		assertThrows(InvalidAccountException.class,
				() -> bank.transfer(1001L, 1001L, new BigDecimal("10.00")));

		dbMock.verify(DBConnection::getConnection, never());
	}

	@Test
	void transfer_movesMoneyWritesTwoRowsWithSameReferenceAndCommits() throws Exception, InvalidAccountException, InsufficientBalanceException {
		when(rs.next()).thenReturn(true);
		when(rs.getBigDecimal("balance")).thenReturn(new BigDecimal("500.00"));
		BigDecimal amount = new BigDecimal("200.00");

		String ref = bank.transfer(1001L, 1002L, amount);

		assertNotNull(ref);
		verify(conn).setAutoCommit(false);

		// balance updates: sender is debited, receiver is credited
		verify(ps).setBigDecimal(1, amount.negate());
		verify(ps).setBigDecimal(1, amount);

		// both transaction rows carry the same reference
		ArgumentCaptor<String> refCaptor = ArgumentCaptor.forClass(String.class);
		verify(ps, times(2)).setString(eq(4), refCaptor.capture());
		assertEquals(ref, refCaptor.getAllValues().get(0));
		assertEquals(ref, refCaptor.getAllValues().get(1));

		verify(conn).commit();
		verify(conn, never()).rollback();
	}

	@Test
	void transfer_insufficientBalanceRollsBackWithoutChangingAnything() throws Exception {
		when(rs.next()).thenReturn(true);
		when(rs.getBigDecimal("balance")).thenReturn(new BigDecimal("50.00"));

		assertThrows(InsufficientBalanceException.class,
				() -> bank.transfer(1001L, 1002L, new BigDecimal("200.00")));

		verify(conn).rollback();
		verify(conn, never()).commit();
		verify(ps, never()).executeUpdate();
	}

	@Test
	void transfer_missingReceiverRollsBack() throws Exception {
		// sender row found, receiver row not found
		when(rs.next()).thenReturn(true, false);
		when(rs.getBigDecimal("balance")).thenReturn(new BigDecimal("500.00"));

		assertThrows(InvalidAccountException.class,
				() -> bank.transfer(1001L, 9999L, new BigDecimal("10.00")));

		verify(conn).rollback();
		verify(conn, never()).commit();
		verify(ps, never()).executeUpdate();
	}

	@Test
	void transfer_failureHalfwayRollsBackEverything() throws Exception {
		when(rs.next()).thenReturn(true);
		when(rs.getBigDecimal("balance")).thenReturn(new BigDecimal("500.00"));
		// sender debit succeeds, receiver credit fails
		when(ps.executeUpdate()).thenReturn(1).thenThrow(new SQLException("boom"));

		assertThrows(SQLException.class, () -> bank.transfer(1001L, 1002L, new BigDecimal("10.00")));

		verify(conn).rollback();
		verify(conn, never()).commit();
	}
}