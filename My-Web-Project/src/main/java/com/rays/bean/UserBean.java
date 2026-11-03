package com.rays.bean;

import java.util.Date;

public class UserBean {
	private int Id;
	private String FirstName;
	private String LastName;
	private String Loginid;
	private String Password;
	private Date Dob;

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		this.Id = id;
	}

	public String getFirstname() {
		return FirstName;
	}

	public void setFirstname(String firstname) {
		FirstName = firstname;
	}

	public String getLastname() {
		return LastName;
	}

	public void setLastname(String lastname) {
		this.LastName = lastname;
	}

	public String getLoginid() {
		return Loginid;
	}

	public void setLoginid(String loginid) {
		this.Loginid = loginid;
	}

	public String getPassword() {
		return Password;
	}

	public void setPassword(String password) {
		this.Password = password;
	}

	public Date getDob() {
		return Dob;
	}

	public void setDob(Date dob) {
		this.Dob = dob;
	}

}
