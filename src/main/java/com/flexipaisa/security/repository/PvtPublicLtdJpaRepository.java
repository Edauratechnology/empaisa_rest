package com.flexipaisa.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flexipaisa.security.model.PvtPublicLtd;

@Repository
public interface PvtPublicLtdJpaRepository extends JpaRepository<PvtPublicLtd, Long> {
	

}
