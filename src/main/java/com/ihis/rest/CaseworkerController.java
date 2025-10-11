package com.ihis.rest;





import java.util.List;

import javax.validation.Valid;

import org.modelmapper.ModelMapper;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ihis.dto.CaseworkerRequestDto;
import com.ihis.dto.CaseworkerResponseDto;
import com.ihis.login.LoginFormRequestDto;
import com.ihis.models.Caseworker;
import com.ihis.resourse.IhisResource;

import lombok.extern.slf4j.Slf4j;


@Slf4j

@RestController
@RequestMapping("/admin/caseworkers")
public class CaseworkerController 
{
//	@Autowired
//	
//	private CaseworkerService caseworkerService;
	
	Logger log = LoggerFactory.getLogger(Caseworker.class);
	
	@Autowired
	private IhisResource ihisresourse;
	
	@Autowired
	private  ModelMapper modelMapper;
	
	
	
	@PostMapping
	public ResponseEntity<CaseworkerResponseDto> addWorker(@RequestBody CaseworkerRequestDto caseworkerRequestDto)
	{
		log.info("Post or add  a caseworker detail ");
		CaseworkerResponseDto savedWorker = ihisresourse.saveWorker(caseworkerRequestDto);
		
		return new ResponseEntity<CaseworkerResponseDto>( HttpStatus.CREATED);
	}
	
	//Get All Workers List
	@GetMapping
	public ResponseEntity<List<CaseworkerResponseDto>> getAllWorkers()
	{
		List<CaseworkerResponseDto> workersInfo = ihisresourse.getAllWorkers();
		if(workersInfo != null)
		{
			return new ResponseEntity<List<CaseworkerResponseDto>>(workersInfo, HttpStatus.OK);
		}
		
		return new ResponseEntity<List<CaseworkerResponseDto>>(HttpStatus.NO_CONTENT);

	}
	
	//Get Worker by Id
	@GetMapping ( "/{id}")
	public ResponseEntity<CaseworkerResponseDto> getWorker(@PathVariable int id)
	{
		log.info("Get  a caseworker detail ");
		CaseworkerResponseDto workerInfo = ihisresourse.getWorker(id);
		if(workerInfo != null)
		{
			return new ResponseEntity<CaseworkerResponseDto>(workerInfo, HttpStatus.OK);
		}
		
		return new ResponseEntity<CaseworkerResponseDto>(HttpStatus.NO_CONTENT);
	}
	
	
	
	//Put
	@PutMapping("/{id}")
	public ResponseEntity<CaseworkerResponseDto> updateWorker(@PathVariable int id, @RequestBody Caseworker caseworker )
	{
		log.info("Edit caseworker detail ");
		Caseworker workerInfo=  ihisresourse.updateWorkerInfo(id, caseworker);
		if(workerInfo != null)
		{
			return  new ResponseEntity<CaseworkerResponseDto>( HttpStatus.OK);
		}
		return new ResponseEntity<CaseworkerResponseDto> (HttpStatus.NO_CONTENT);
		
	}
	
	//PATCH
	
	@PatchMapping("/{id}")
	public ResponseEntity<String> softDeleteStatus(@PathVariable int id,@RequestParam String status)
	{
		log.info("Soft delete of a caseworker using Active/Deactive Status");
		String msg =  ihisresourse.softDeleteStatus(id, status);
		if(msg != null)
		{
			return new ResponseEntity<String> (msg, HttpStatus.OK);
		}
		return new ResponseEntity<String> (msg, HttpStatus.NO_CONTENT);
		
	}
	
	
	
	
	
	    
//Delete By ID
	@DeleteMapping("/{id}")
	public ResponseEntity<Caseworker> deleteCaseworker(@PathVariable int id)
		{
		log.info("Deleting a Caseworker by id");
		  Caseworker deletedCaseworker =	ihisresourse.deleteById(id);
		  
		  if(deletedCaseworker != null)
		  {
			  return new ResponseEntity<Caseworker>( deletedCaseworker, HttpStatus.OK);
		  }
		  log.info("Deleted a Caseworker by id");

			return new ResponseEntity<Caseworker>(HttpStatus.OK);
			
		}
	
//	@PostMapping("/login")
//	public ResponseEntity<String> loginpage(@Valid @RequestBody LoginFormRequestDto loginFormRequestDto)
//	{
//		log.info("Login Process in caseController layer...");
//		String loginPage =  ihisresourse.loginPage(loginFormRequestDto);
//		log.info("LOgin Done...");
//		return new ResponseEntity<String>(loginPage, HttpStatus.OK);
//	}

}
