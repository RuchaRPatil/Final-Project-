package com.ihis.resourse;

import java.util.ArrayList;
import java.util.List;

import javax.validation.Valid;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ihis.dto.CaseworkerRequestDto;
import com.ihis.dto.CaseworkerResponseDto;
import com.ihis.dto.PlanRequestDto;
import com.ihis.dto.PlanResponseDto;
import com.ihis.login.LoginFormRequestDto;
import com.ihis.models.Caseworker;
import com.ihis.models.Plans;
import com.ihis.service.CaseworkerService;
import com.ihis.service.PlanService;




@Component
public class IhisResource {

	
	private CaseworkerService caseworkerService;
	
	private PlanService planService;

	private  ModelMapper modelMapper;
	
	
	public IhisResource(CaseworkerService caseworkerService, PlanService planService, ModelMapper modelMapper) {
		super();
		this.caseworkerService = caseworkerService;
		this.planService = planService;
		this.modelMapper = modelMapper;
	}



	public  CaseworkerResponseDto saveWorker(CaseworkerRequestDto caseworkerRequestDto) {
		Caseworker  caseworker = modelMapper.map(caseworkerRequestDto, Caseworker.class);
	
	 Caseworker savedCaseworker = caseworkerService.saveWorker(caseworker);
	 CaseworkerResponseDto cwresponseDto = modelMapper.map(savedCaseworker, CaseworkerResponseDto.class);
	 
		return cwresponseDto;
	}

	
	// Add Loggers

	Logger log = LoggerFactory.getLogger(CaseworkerService.class);

	public CaseworkerResponseDto getWorker(int id) {
		
		Caseworker workerInfo = caseworkerService.getWorker(id);
		
		CaseworkerResponseDto CWInfo = modelMapper.map(workerInfo, CaseworkerResponseDto.class);
		
		return CWInfo;
	}


	public Caseworker deleteById(int id) {
		 Caseworker deletedWorker = caseworkerService.deleteById(id);
	        Caseworker responseDto = modelMapper.map(deletedWorker, Caseworker.class);

		return responseDto;
	}



	public Caseworker updateWorkerInfo(int id, Caseworker caseworker) {
		Caseworker updateWorkerInfo = caseworkerService.updateWorkerInfo(id, caseworker);
		
		Caseworker updatedInfo = modelMapper.map(updateWorkerInfo, Caseworker.class);
		return updatedInfo;
	}



	public String softDeleteStatus(int id, String status) {
		
		String statusMsg = caseworkerService.softDeleteStatus(id, status);
		
		
		
		return statusMsg;
	}





	public PlanResponseDto addPlan(PlanRequestDto planRequestDto) {
		
	Plans plans =	modelMapper.map(planRequestDto, Plans.class);
			Plans savedPlans = planService.savePlan(plans);
		
			PlanResponseDto savedInfo = modelMapper.map(savedPlans, PlanResponseDto.class);
		return savedInfo;
	}



	public PlanResponseDto getPlanById(int id) {
		 Plans planInfoById = planService.getPlanById(id);
		 
		 PlanResponseDto planBYId = modelMapper.map(planInfoById, PlanResponseDto.class);
		 
		return planBYId;
	}



	public Plans deletePlanById(int id) {
		Plans  deletePlan =planService.deleteByID(id);
		
		if(deletePlan !=null)
		{
			Plans plansInfo = modelMapper.map(deletePlan, Plans.class);
			return plansInfo;
		}
		return null;
	}



	public Plans editPlan(int id, Plans plans) {
	Plans editedPlan	=  planService.editPlan(id, plans);
		Plans editedPlanInfo = modelMapper.map(editedPlan, Plans.class);
	
		return editedPlanInfo;
	}



	public Plans updatePlan(int id, PlanRequestDto planRequestDto) {
		 Plans updatedPlan=   planService.updatePlan(id, planRequestDto);
		 Plans updatedPlanInfo = modelMapper.map(updatedPlan, Plans.class);
		 
		return updatedPlanInfo;
	}



	public List<CaseworkerResponseDto> getAllWorkers() {
	List<Caseworker> listOfWorker =	caseworkerService.getAllCaseworkers();
	List<CaseworkerResponseDto> caseworkerResponseDtos = new ArrayList<CaseworkerResponseDto>();
	
	for(Caseworker caseworker :listOfWorker)
	{
		CaseworkerResponseDto map = modelMapper.map(caseworker, CaseworkerResponseDto.class);
		caseworkerResponseDtos.add(map);
	}
		return caseworkerResponseDtos;
	}



	public List<PlanResponseDto> getAllPlans() {
		List<Plans> allPlanList = planService.getAllPlans();
		List<PlanResponseDto> planResponseDtos = new ArrayList<PlanResponseDto>();
		
		for(Plans plans : allPlanList)
		{
			PlanResponseDto map = modelMapper.map(plans, PlanResponseDto.class);	
			planResponseDtos.add(map);
			
			
		}
		
		return planResponseDtos;
	}


//
//	public String loginPage(@Valid LoginFormRequestDto loginFormRequestDto) {
//		return  caseworkerService.loginPage(loginFormRequestDto);
//		
//	}





	



//	public Caseworker updateWorkerInfo(int id, Caseworker caseworker) {
//		Caseworker updateWorkerInfo = caseworkerService.updateWorkerInfo(id, caseworker);
//		
//		Caseworker updatedInfo = modelMapper.map(updateWorkerInfo, Caseworker.class);
//		return updatedInfo;
//	}






	


	


	

	
	

//	public List<CaseworkerResponseDto> getallWorkers() {
//		List<Caseworker> getallWorkers = caseworkerService.getallWorkers();
//		
//		return getallWorkers().stream()
//				.map(getallWorkers -> modelMapper.map(getallWorkers, CaseworkerResponseDto.class))
//				.toList();
//				
//	}
	
	



		
	
	
		

	
	
}
