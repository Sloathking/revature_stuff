package com.banking.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	static public Connection getConnection() {
		String url = "jdbc:mysql://localhost:3306/banking_db?useSSL=false";
		String username = "sloath";
		String password = "62377";
		
		try {
			Connection conn = DriverManager.getConnection(url, username, password);
			if (conn != null) return conn;
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return null;
	}
}
