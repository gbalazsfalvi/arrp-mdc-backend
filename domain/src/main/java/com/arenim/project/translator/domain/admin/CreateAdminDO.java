package com.arenim.project.translator.domain.admin;

public class CreateAdminDO {

	private String username;
	private String firstName;
	private String lastName;
	private Long role;
	private String email;
	private String password;
	private String job;
	private Boolean trainer;


	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Long getRole() {
		return role;
	}

	public void setRole(Long role) {
		this.role = role;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getJob() {
		return job;
	}

	public void setJob(String job) {
		this.job = job;
	}

	public Boolean getTrainer() {
		return trainer;
	}

	public void setTrainer(Boolean trainer) {
		this.trainer = trainer;
	}

	@Override
	public String toString() {
		return "CreateAdminDO{" +
			"username='" + username + '\'' +
			", firstName='" + firstName + '\'' +
			", lastName='" + lastName + '\'' +
			", role=" + role +
			", email='" + email + '\'' +
			", password='" + password + '\'' +
			", job='" + job + '\'' +
			", trainer=" + trainer +
			'}';
	}
}
