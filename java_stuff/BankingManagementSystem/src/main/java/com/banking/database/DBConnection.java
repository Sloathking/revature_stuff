package com.banking.database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
	private static Properties props;
	
	private DBConnection() {}

	static public Connection getConnection() throws SQLException {
		Properties p = loadProperties();
		String url = p.getProperty("url");
		String username = p.getProperty("username");
		String password = p.getProperty("password");
		
		try {
			Connection conn = DriverManager.getConnection(url, username, password);
			if (conn != null) return conn;
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return null;
	}
	
	private static synchronized Properties loadProperties() throws SQLException {
		if (props == null) {
			Properties loaded = new Properties();
			try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
				if (in == null) throw new SQLException("db.properties was not found on the classpath");
				loaded.load(in);
			} catch (IOException e) {
				throw new SQLException("Could not read db.properties", e);
			}
			props = loaded;
		}
		return props;
	}
}
