package com.ihis.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ihis.dto.PlanRequestDto;
import com.ihis.dto.PlanResponseDto;
import com.ihis.models.Plans;
import com.ihis.repository.PlanRepository;
import com.ihis.service.PlanService;


@Service
public class PlanServiceImpl implements PlanService
{
	
	@Autowired
	private PlanRepository planRepository;
	
	@Override
	public Plans savePlan(Plans plans) {
		Plans savedPlan = planRepository.save(plans);
		return savedPlan;
	}
	
	
	@Override
	public Plans getPlanById(int id) {
		Plans planBYId = planRepository.findById(id).get();
		return planBYId;
	}

	@Override
	public Plans deleteByID(int id)
	{
		if(planRepository.existsById(id))
				{
					planRepository.deleteById(id);
				}
		
		return null;
	}
	@Override
	public Plans editPlan(int id, Plans plans) {
		boolean flag = planRepository.existsById(id);
		if(flag)
		{
			plans.setPid(id);
			Plans savedPlan = planRepository.save(plans);
			return savedPlan;
		}
		return null;		
	}
	
	@Override
	public Plans updatePlan(int id, PlanRequestDto planRequestDto) {
		if(planRepository.existsById(id))
		{
			Plans savedPlans = planRepository.findById(id).get();
			
			if(planRequestDto.getPname() !=null)
			{
				savedPlans.setPname(planRequestDto.getPname());
			}
			
			if (planRequestDto.getStartDate() != null)
			{
				savedPlans.setStartDate(planRequestDto.getStartDate());
			}
			
			if(planRequestDto.getEndDate() != null)
			{
				savedPlans.setCategory(planRequestDto.getCategory());
			}
			return planRepository.save(savedPlans);
		}
		return null;
	}


	@Override
	public List<Plans> getAllPlans() {
		return planRepository.findAll();
	}
	
}
