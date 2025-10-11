package com.ihis.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ihis.models.Plans;


@Repository
public interface PlanRepository  extends JpaRepository<Plans, Integer>{

}
