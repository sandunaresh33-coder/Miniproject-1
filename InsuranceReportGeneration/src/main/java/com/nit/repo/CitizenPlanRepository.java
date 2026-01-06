package com.nit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nit.entity.CitizenPlan;

public interface CitizenPlanRepository extends
           JpaRepository<CitizenPlan,Integer>{
	@Query("select distinct(planName) from CitizenPlan")
	public List<String> getPlanName();
	//@Query("select distinct(planStatus) from citizenPlan")
	@Query("select distinct cp.planStatus from CitizenPlan cp")
	public List<String> getPlanStatus();

}
