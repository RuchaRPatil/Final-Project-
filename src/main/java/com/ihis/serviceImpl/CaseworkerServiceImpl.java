package com.ihis.serviceImpl;

import java.util.List;
import java.util.Optional;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ihis.login.LoginFormRequestDto;
import com.ihis.models.Caseworker;
import com.ihis.repository.CaseworkerRepository;
import com.ihis.service.CaseworkerService;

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
	public List<Caseworker> getAllCaseworkers() 
	{
	 return	caseworkerRepository.findAll();
		
		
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

//	@Override
//	public String loginPage(LoginFormRequestDto loginFormRequestDto) {
//		
//		Optional<Caseworker> findByEmail = caseworkerRepository.findByEmail(loginFormRequestDto.getEmail());
//        if (findByEmail.isPresent()) {
//        	Caseworker caseworker = findByEmail.get();
//        	if(caseworker.getPassword().equals(loginFormRequestDto.getPassword()))
//        	{
//        		return "Login Successful";
//        	}
//        	         
//        }else
//        {
//            return "Login Failed";
//        }
//        return "Invalid credentials";
//    }
//	
	
}
	
	
