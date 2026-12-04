package com.cts;

/**
 * Data Transfer Object for the Users table:
 * Users(id, email, firstname, lastname)
 * Carries user data between the database layer (JavaUtil) and callers.
 */
public class UserDTO {

	private long id;
	private String firstName;
	private String lastName;
	private String email;

	public UserDTO() {
	}

	public UserDTO(long id, String firstname, String lastname, String email) {
		this.id = id;
		this.firstName = firstname;
		this.lastName = lastname;
		this.email = email;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstname) {
		this.firstName = firstname;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastname) {
		this.lastName = lastname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "UserDTO [id=" + id + ", firstname=" + firstName + ", lastname=" + lastName + ", email=" + email + "]";
	}
}

