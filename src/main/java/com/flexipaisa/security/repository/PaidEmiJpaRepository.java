package com.flexipaisa.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flexipaisa.security.model.PaidEmi;

@Repository
public interface PaidEmiJpaRepository extends JpaRepository<PaidEmi, Long> {
	

}
