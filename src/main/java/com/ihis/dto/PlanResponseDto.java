package com.ihis.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class PlanResponseDto {
	private String pname;

	private LocalDate startDate;

	private LocalDate endDate;

	private String category;

}
