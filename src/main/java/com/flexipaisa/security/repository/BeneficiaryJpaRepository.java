package com.flexipaisa.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flexipaisa.security.model.Beneficiary;

@Repository
public interface BeneficiaryJpaRepository extends JpaRepository<Beneficiary, Long> {
	

}
