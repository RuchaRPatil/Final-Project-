package com.ihis.caseworker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ihis.caseworker.model.Caseworker;

@Repository
public interface CaseworkerRepository extends JpaRepository<Caseworker, Integer>{

}
