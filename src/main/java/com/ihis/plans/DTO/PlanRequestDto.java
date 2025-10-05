package com.ihis.plans.DTO;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Past;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
//@Table(name = "Plan_Details")
@Data
public class PlanRequestDto
{
	private Integer pid;
	
	@NotBlank(message = "Category_Name is required")
	@Size(min = 2, max = 30, message = "Category_Name must be between 2 and 30 characters")
	@Column(name="Plan_Name")
	private String pname;
	
	
	@JsonFormat(pattern = "yyyy-MM-dd")
	@Column(name="Start_Date")
	private LocalDate startDate;
	
	
	
	@JsonFormat(pattern = "yyyy-MM-dd")
	@Column(name="End_Date")
	private LocalDate endDate;
	
	
	@NotBlank(message = "Category_Name is required")
	@Size(min = 2, max = 30, message = "Category_Name must be between 2 and 30 characters")
	@Column(name="Category_Name")
	private String category;

}
