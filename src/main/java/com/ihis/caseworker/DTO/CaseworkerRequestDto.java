package com.ihis.caseworker.DTO;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Table;
import javax.validation.constraints.Email;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data

public class CaseworkerRequestDto 
{
	@NotBlank(message = "Full name is required")
	@Size(min = 2, max = 30, message = "Full name must be between 2 and 30 characters")
	@Column(name="Full_Name")
		private String fname;
	
	@Column(unique = true, name="Mobile_No")
	@Size(min = 10, max = 10, message = "Mobile number must be exactly 10 digits")
	@Pattern(regexp = "^[7-9]\\d{9}$", message = "Invalid mobile number")

	private Long mobNo;
	
	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
	@Column(unique = true, name="Email_Id") // Ensures the email is unique in the database
	private  String email;
	
	@NotBlank(message = "Address cannot be blank")
	@Size(min = 2, max = 30, message = "Address must be between 2 and 30 characters")
	@Column(name="Address")
	private String  address;
	
	@Past(message="DOB must be in Past")
	@JsonFormat(pattern = "yyyy-MM-dd")
	@Column(name="DOB")
	private LocalDate  dob;

	@NotNull(message = "Age is required")
	@Min(value = 18, message = "Age must be at least 18")
	@Max(value = 100, message = "Age must be less than or equal to 100")
	@Column(name="Age")
	private Integer age;
	
	@NotBlank(message = "Gender is required")
    @Pattern(regexp = "^(Male|Female|Other)$", message = "Gender must be MALE, FEMALE, or OTHER")
	@Column(name="Gender")
	private String gender;
	
	@Column(name="Social_Security_Number")
	private String ssn;
	
	@NotBlank(message = "Username is required")
	@Column(name="Username")
	private String username;
	
	@Column(name="Password")
	@NotBlank(message = "Password is required")
	private String password;
	
	@NotBlank(message="Status is required")
	@Pattern(regexp = "^(Active|Deactive)$",message = "Status must be either ACTIVE or DEACTIVE")
	@Column(name="Status")
	private String status;
	
	

	
	
}
