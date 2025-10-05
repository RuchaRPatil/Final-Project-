package com.ihis.caseworker.service;

import java.util.List;

import com.ihis.caseworker.DTO.CaseworkerRequestDto;
import com.ihis.caseworker.DTO.CaseworkerResponseDto;
import com.ihis.caseworker.model.Caseworker;

public interface CaseworkerService {

	Caseworker saveWorker(Caseworker caseworker);

	Caseworker getWorker(int id);

	List<Caseworker> getallWorkers();

	Caseworker updateWorkerInfo(int id, Caseworker caseworker);

	//Caseworker updateCaseWorker(int id, Caseworker caseworker);

	Caseworker deleteById(int id);

	String softDeleteStatus(int id, String status);

//	Caseworker editCaseWorker(int id, Caseworker caseworker);

	

	

	

	

}
