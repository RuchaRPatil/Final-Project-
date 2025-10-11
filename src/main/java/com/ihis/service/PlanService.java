package com.ihis.service;

import java.util.List;

import com.ihis.dto.PlanRequestDto;
import com.ihis.dto.PlanResponseDto;
import com.ihis.models.Plans;


public interface PlanService 
{

	Plans savePlan(Plans plans);

	Plans getPlanById(int id);

	Plans deleteByID(int id);

	Plans editPlan(int id, Plans plans);

	Plans updatePlan(int id, PlanRequestDto planRequestDto);

	List<Plans> getAllPlans();

	
	

	

	

	

	
	

}
