package com.ihis.rest;




import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ihis.dto.PlanRequestDto;
import com.ihis.dto.PlanResponseDto;
import com.ihis.models.Plans;
import com.ihis.resourse.IhisResource;

@RestController

@RequestMapping("/admin/plans")
public class PlanController
{
	@Autowired
	private IhisResource ihisResource;

	
	// Add Loggers

		Logger log = LoggerFactory.getLogger(PlanController.class);
	
	
	
	//Post
	@PostMapping
	public ResponseEntity<PlanResponseDto> addPlan(@RequestBody PlanRequestDto planRequestDto)
	{
		log.info("Post Mapping adding a plan details in Palns");
		 PlanResponseDto savedplan = ihisResource.addPlan(planRequestDto);
		 
		 return new ResponseEntity<PlanResponseDto>(savedplan, HttpStatus.CREATED);
	}
	
	//Get all Plans
	@GetMapping
	public ResponseEntity<List<PlanResponseDto>> getAllPlans()
	{
		 List<PlanResponseDto> planList = ihisResource.getAllPlans();
		 if(planList != null)
		 {
			 return new ResponseEntity<List<PlanResponseDto>>(planList, HttpStatus.OK);
		 }
		 return new ResponseEntity<List<PlanResponseDto>>(HttpStatus.NO_CONTENT);
	}
	
	
	
	//GET by Id
	@GetMapping("/{id}")
	public ResponseEntity<PlanResponseDto> getPlanByID(@PathVariable int id)
	{
		log.info("Get a plan detail ");
		PlanResponseDto planInfo=   ihisResource.getPlanById(id);
		
		if(planInfo != null)
		{
			 return new ResponseEntity<PlanResponseDto>(planInfo, HttpStatus.OK);
		}
		
		return new ResponseEntity<PlanResponseDto>(planInfo, HttpStatus.NO_CONTENT);
		
	}
	
	
	//Delete by Id
		@DeleteMapping("/{id}")
		public ResponseEntity<Plans> deletePlanByID(@PathVariable int id)
		{
			log.info("Deleting a plan from all   plan details ");
			Plans planInfo=   ihisResource.deletePlanById(id);
			
			if(planInfo != null)
			{
				 return new ResponseEntity<Plans>(planInfo, HttpStatus.OK);
			}
			
			return new ResponseEntity<Plans>(HttpStatus.NO_CONTENT);
		}
		
		//Put
		
		@PutMapping("/{id}")
		public ResponseEntity<PlanResponseDto> editPlan(@PathVariable int id, @RequestBody Plans plans)
		{
			log.info("Edit a plan detail ");
			 Plans editedPlan = ihisResource.editPlan(id, plans);
			 
			 if(editedPlan  != null)
			 {
				 return new ResponseEntity<PlanResponseDto>(HttpStatus.OK);
			 }
			 return new ResponseEntity<PlanResponseDto>(HttpStatus.NO_CONTENT);
		}
	
	//Patch
		@PatchMapping("/{id}")
		
		public ResponseEntity<PlanResponseDto> updatedPlan(@PathVariable int id, @RequestBody PlanRequestDto planRequestDto)
		{
			log.info("Update a plan detail ");
			 com.ihis.models.Plans updatedPlan =  ihisResource.updatePlan(id, planRequestDto);
			 
			 if(updatedPlan != null)
			 {
				 return new ResponseEntity<PlanResponseDto> (HttpStatus.OK);
			 }
			 
			 return new ResponseEntity<PlanResponseDto> (HttpStatus.OK);
		}
	
	
	
}
