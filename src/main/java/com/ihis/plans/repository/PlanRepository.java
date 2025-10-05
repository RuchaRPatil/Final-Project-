package com.ihis.plans.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ihis.plans.model.Plans;
@Repository
public interface PlanRepository  extends JpaRepository<Plans, Integer>{

}
