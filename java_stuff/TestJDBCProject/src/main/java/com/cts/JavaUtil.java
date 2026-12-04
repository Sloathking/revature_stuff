package com.cts;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class JavaUtil {

	static public Connection getConnection() throws SQLException {
		String dbURL = "jdbc:mysql://localhost:3306/cognizant?useSSL=false";
		String dbUsername = "sloath";
		String dbPassword = "62377";
		
		try {
			Connection conn = DriverManager.getConnection(dbURL, dbUsername, dbPassword);
			if (conn != null) return conn;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	public List<UserDTO> getAllUsers() {
		String sql = "select id, firstName, lastName, email from users";
		
		List<UserDTO> users = new ArrayList<>();
		
		try(Connection conn = getConnection(); Statement st = conn.createStatement(); ResultSet res = st.executeQuery(sql);) {
			while (res.next()) {
				User user = mapRow(res);
				
				System.out.println(user);
				
				UserDTO udto = toDTO(user);
				users.add(udto);
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return users;
	}
	
	public UserDTO getUserById(long id) {
		String sql = "select id, email, firstName, lastName from users where id = ?";
		
		try (Connection conn = getConnection(); PreparedStatement st =  conn.prepareStatement(sql)) {
			st.setLong(1, id);
			try (ResultSet res = st.executeQuery();) {
				if (res.next()) {
					User user = mapRow(res);
					return toDTO(user);
				}
			}
			catch (SQLException e) {
				e.printStackTrace();
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public void updateRecord(UserDTO udto) {
		String sql = "update users set firstName=?, lastName=?, email=? WHERE id=?";
		
		try (Connection conn = getConnection(); PreparedStatement st = conn.prepareStatement(sql)) {
			st.setString(1, udto.getFirstName());
			st.setString(2, udto.getLastName());
			st.setString(3, udto.getEmail());
			st.setLong(4, udto.getId());
			
			int rowsAffected = st.executeUpdate();
			if (rowsAffected != 1)
				System.out.println("Failed to update correct number of rows");
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void deleteRecord(UserDTO dto) {
		String sql = "delete from users where id = ?";
		
		try (Connection conn = getConnection(); PreparedStatement st = conn.prepareStatement(sql)) {
			st.setLong(1, dto.getId());
			
			int rowsAffected = st.executeUpdate();
			if (rowsAffected != 1)
				System.out.println("Failed to delete correct number of rows");
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void insertUser(UserDTO dto) {
		String sql = "insert into users (id, firstName, lastName, email) values (?, ?, ?, ?)";
		try (Connection conn = getConnection(); PreparedStatement st = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			st.setLong(1, dto.getId());
			st.setString(2, dto.getFirstName());
			st.setString(3, dto.getLastName());
			st.setString(4, dto.getEmail());
			
			int rowsAffected = st.executeUpdate();
			if (rowsAffected != 1) System.out.println("Failed to insert correct number of rows");
			
			try (ResultSet keys = st.getGeneratedKeys()) {
				if (keys.next())
					dto.setId(keys.getLong(1));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	static public void addNumber(int num1, int num2) {
		String sql = "{? = call add_numbers(?, ?)}";
		
		try (Connection conn = getConnection(); CallableStatement st = conn.prepareCall(sql)) {
			st.registerOutParameter(1, Types.INTEGER);
			st.setInt(2, num1);
			st.setInt(3, num2);
			st.execute();
			
			int res = st.getInt(1);
			System.out.println(res);
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void printMetaData() {
		String sql = "select id, email, firstName, lastName from users where id = 1";
		try (Connection conn = getConnection(); PreparedStatement st = conn.prepareStatement(sql)) {
			try (ResultSet res = st.executeQuery()) {
				ResultSetMetaData meta = res.getMetaData();
				int n = meta.getColumnCount();
				for (int i = 1; i <= n; ++i) {
					System.out.print("Column Label: " + meta.getColumnLabel(i));
					System.out.print("\tColumn Name: " + meta.getColumnName(i));
					System.out.print("\tColumn Label: " + meta.getColumnTypeName(i));
					System.out.println();
				}
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Converts the current ResultSet row into a User ENTITY (DB row -> entity)
	private User mapRow(ResultSet result) throws SQLException {
		User user = new User();
		user.setId(result.getLong("id"));
		user.setEmail(result.getString("email"));
		user.setFirstName(result.getString("firstname"));
		user.setLastName(result.getString("lastname"));
		return user;
	}

	// Entity -> DTO : used when sending data OUT of the DAO to callers
	private UserDTO toDTO(User user) {
		if (user == null) return null;
		return new UserDTO(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail());
	}
	
	// DTO -> Entity : used when data comes IN from callers to be saved
	private User toEntity(UserDTO dto) {
		if (dto == null) return null;
		return new User(dto.getId(), dto.getFirstName(), dto.getLastName(), dto.getEmail());
	}
}
