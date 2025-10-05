package com.ihis.plans.model;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Data
@Table(name = "PLAN_DETAILS")
public class Plans {
	
	@Id
	//@SequenceGenerator(name="plans_sequence", sequenceName = "plans_no", initialValue = 1001, allocationSize = 1)
	//@GeneratedValue(strategy = GenerationType.IDENTITY, generator = "plans_sequence")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pid ;
	
	@Column(name="plan_name")
	private String pname;
	
	@Column(name="start_date")
	private LocalDate startDate;
	
	@Column(name="end_date")
	private LocalDate endDate;
	
	@Column(name="category_name")
	private String category;
	

}
