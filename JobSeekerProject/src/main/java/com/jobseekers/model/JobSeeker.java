package com.jobseekers.model;

import jakarta.persistence.*;

@Entity
@Table(name = "job_seeker_profile")
public class JobSeeker {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userAccountId;
	
	private String firstName;   
    private String lastName;    
    private String email;       
    private String phone;       
    private String country;     
    private String state;       
    private String city;        
    private String employmentType;
	
	
	public JobSeeker() {}


	public Long getUserAccountId() {
		return userAccountId;
	}


	public void setUserAccountId(Long userAccountId) {
		this.userAccountId = userAccountId;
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


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPhone() {
		return phone;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}


	public String getCountry() {
		return country;
	}


	public void setCountry(String country) {
		this.country = country;
	}


	public String getState() {
		return state;
	}


	public void setState(String state) {
		this.state = state;
	}


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
	}


	public String getEmploymentType() {
		return employmentType;
	}


	public void setEmploymentType(String employmentType) {
		this.employmentType = employmentType;
	}


	public JobSeeker(Long userAccountId, String firstName, String lastName, String email, String phone, String country,
			String state, String city, String employmentType) {
		this.userAccountId = userAccountId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.phone = phone;
		this.country = country;
		this.state = state;
		this.city = city;
		this.employmentType = employmentType;
	}


	@Override
	public String toString() {
		return "JobSeeker [userAccountId=" + userAccountId + ", firstName=" + firstName + ", lastName=" + lastName
				+ ", email=" + email + ", phone=" + phone + ", country=" + country + ", state=" + state + ", city="
				+ city + ", employmentType=" + employmentType + "]";
	}
	
	
}
