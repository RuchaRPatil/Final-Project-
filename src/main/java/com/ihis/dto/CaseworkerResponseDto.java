package com.ihis.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class CaseworkerResponseDto 

{
	
	private String fullName;

	private Long mobNo;

	private String email;

	private String address;

	private LocalDate dob;

	private Integer age;

	private String gender;

	private String ssn;

	private String status;
	
	private String password;
}
