package com.ihis.service;

import java.util.List;

import com.ihis.login.LoginFormRequestDto;
import com.ihis.models.Caseworker;


public interface CaseworkerService {

	Caseworker saveWorker(Caseworker caseworker);

	Caseworker getWorker(int id);

	

	Caseworker updateWorkerInfo(int id, Caseworker caseworker);

	//Caseworker updateCaseWorker(int id, Caseworker caseworker);

	Caseworker deleteById(int id);

	String softDeleteStatus(int id, String status);

	List<Caseworker> getAllCaseworkers();

	//String loginPage(LoginFormRequestDto loginFormRequestDto);

//	Caseworker editCaseWorker(int id, Caseworker caseworker);

	

	

	

	

}
