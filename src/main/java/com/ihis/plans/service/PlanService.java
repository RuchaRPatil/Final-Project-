package com.ihis.plans.service;

import com.ihis.plans.DTO.PlanRequestDto;
import com.ihis.plans.DTO.PlanResponseDto;
import com.ihis.plans.model.Plans;

public interface PlanService 
{

	Plans savePlan(Plans plans);

	Plans getPlanById(int id);

	Plans deleteByID(int id);

	Plans editPlan(int id, Plans plans);

	Plans updatePlan(int id, PlanRequestDto planRequestDto);

	
	

	

	

	

	
	

}
