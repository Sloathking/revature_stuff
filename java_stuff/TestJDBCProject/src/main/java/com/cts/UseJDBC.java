package com.cts;

//import java.sql.Connection;
//import java.util.List;

public class UseJDBC {

	public static void main(String[] args) {
		JavaUtil ju = new JavaUtil();
		
//		Connection conn = ju.getConnection();
//		System.out.println(conn);
		
//		List<UserDTO> users = ju.getAllUsers();
//		System.out.println(users);
		
		// create
//		UserDTO newUser = new UserDTO(5, "Giorno", "Giovani", "gg@email.com");
//		ju.insertUser(newUser);

		// read
//		System.out.println(ju.getUserById(5));
		
		// update
//		newUser.setEmail("gg@gmail.com");
//		ju.updateRecord(newUser);
//		System.out.println(ju.getUserById(5));
		
		// delete
//		ju.deleteRecord(newUser);
//		System.out.println(ju.getUserById(5));
		
		// function call in the DB
//		JavaUtil.addNumber(1, 2);
		
		ju.printMetaData();
	}
}
