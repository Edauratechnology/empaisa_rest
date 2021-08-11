package com.flexipaisa.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flexipaisa.security.model.InterestCalculator;

@Repository
public interface InterestCalculateJpaRepository extends JpaRepository<InterestCalculator, Long> {
	

}
