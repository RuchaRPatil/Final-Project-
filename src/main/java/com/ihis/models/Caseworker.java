package com.ihis.models;

import java.math.BigInteger;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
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

@Entity
@Data
@Table(name="CASEWORKER_DETAILS")
public class Caseworker 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="Caseworker_Id")
	private Integer cid;
	@Column(name="Full_Name")
	private String fullName;
	
	@Column(unique = true, name="Mobile_No")
	private Long mobNo;
	
	@Column(name="Email_Id")
	private  String email;
	
	
	@Column(name="Address")
	private String  address;
	
	@Column(name="DOB")
	private  LocalDate dob;
	
	@Column(name="Age")
	private Integer age;
	
	@Column(name="Gender")
	private String gender;
	
	@Column(name="Social_Security_Number")
	private String ssn;
	
	@Column(name="Username")
	private String username;
	
	@Column(name="Password")
	private String password;
	
	@Column(name="Status")
	private String status;
	
	

}
