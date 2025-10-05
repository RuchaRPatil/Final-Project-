package com.ihis.caseworker.service;

import java.util.List;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.common.base.Optional;
import com.ihis.caseworker.DTO.CaseworkerRequestDto;
import com.ihis.caseworker.DTO.CaseworkerResponseDto;
import com.ihis.caseworker.model.Caseworker;
import com.ihis.caseworker.repository.CaseworkerRepository;

@Service
public class CaseworkerServiceImpl implements CaseworkerService{

	@Autowired
	private CaseworkerRepository caseworkerRepository;
	
	@Override
	public Caseworker saveWorker(Caseworker caseworker) {
		Caseworker savedWorker = caseworkerRepository.save(caseworker);
		return savedWorker;
	
	}

	@Override
	public Caseworker getWorker(int id) {
		Caseworker workerInfo= caseworkerRepository.findById(id).get();
		
		
		return workerInfo;
	}
	
	@Override
	public List<Caseworker> getallWorkers() {
		return 	caseworkerRepository.findAll();
		
	}
	
	@Override
	public Caseworker updateWorkerInfo(int id, Caseworker caseworker) {
		return	caseworkerRepository.save(caseworker);
		
	}

	@Override
	public String softDeleteStatus(int id, String status) {
		
	if( caseworkerRepository.existsById(id))
	{
		Caseworker savedCaseworker = caseworkerRepository.findById(id).get();
		
		if(savedCaseworker.getStatus().equals(status))
		{
			return "Already available..  "+status;
			
//			savedCaseworker.setStatus("Active");
//			Caseworker save = caseworkerRepository.save(savedCaseworker);
			
		}
		savedCaseworker.setStatus(status);
		savedCaseworker.setCid(id);
		
		caseworkerRepository.save(savedCaseworker);
		return "Stastus successfully set ..";
	}
	return "Record is not found";
			
			//boolean flag = case_worker_repo.existsById(id);
//			
//			CaseWorker savedCaseWorker = case_worker_repo.findById(id).get();
//			
//			if(flag) {
//				
//				savedCaseWorker.setActive("Deactive");
//				case_worker_repo.save(savedCaseWorker);
//			
		
//		if(caseworkerRepository.existsById(id))
//		{
//			Caseworker savedCaseworker = caseworkerRepository.findById(id).get();
//		
//			if(caseworkerRequestDto.getFname() != null)
//			{
//				savedCaseworker.setFname(caseworkerRequestDto.getFname());
//			}
//			
//			if(caseworkerRequestDto.getMobNo() != null)
//			{
//				savedCaseworker.setMobNo(caseworkerRequestDto.getMobNo());
//			}
//			if(caseworkerRequestDto.getEmail() != null)
//			{
//				savedCaseworker.setEmail(caseworkerRequestDto.getEmail());
//			}
//			if(caseworkerRequestDto.getAddress() != null)
//			{
//				savedCaseworker.setAddress(caseworkerRequestDto.getAddress());
//			}
//			if(caseworkerRequestDto.getDob() != null)
//			{
//				savedCaseworker.setDob(caseworkerRequestDto.getDob());
//			}
//			if(caseworkerRequestDto.getAge() !=  null)
//			{
//				savedCaseworker.setAge(caseworkerRequestDto.getAge());
//			}
//			if(caseworkerRequestDto.getGender() != null)
//			{
//				savedCaseworker.setGender(caseworkerRequestDto.getGender());
//			}
//			if(caseworkerRequestDto.getSsn() != null)
//			{
//				savedCaseworker.setSsn(caseworkerRequestDto.getSsn());
//			}
//			if(caseworkerRequestDto.getUsername() !=  null)
//			{
//				savedCaseworker.setUsername(caseworkerRequestDto.getUsername());
//			}
//			if(caseworkerRequestDto.getPassword() != null)
//			{
//				savedCaseworker.setPassword(caseworkerRequestDto.getPassword());
//			}
//			if(caseworkerRequestDto.getStatus() != null)
//			{
//				savedCaseworker.setStatus(caseworkerRequestDto.getStatus());
//			}			
			

			
			
			
		
		
	}

	
	@Override
	public Caseworker deleteById(int id) {
		 
		
		if( caseworkerRepository.existsById(id))
		{
			caseworkerRepository.deleteById(id);
		}
		return null;
		
		
	}
	
}
	
	
