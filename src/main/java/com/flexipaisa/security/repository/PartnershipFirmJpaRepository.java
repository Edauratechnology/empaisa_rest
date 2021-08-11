package com.flexipaisa.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flexipaisa.security.model.PartnershipFirm;

@Repository
public interface PartnershipFirmJpaRepository extends JpaRepository<PartnershipFirm, Long> {
	

}
