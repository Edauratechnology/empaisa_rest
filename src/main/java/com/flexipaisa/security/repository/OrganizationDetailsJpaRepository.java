package com.flexipaisa.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flexipaisa.security.model.OrganizationDetails;

@Repository
public interface OrganizationDetailsJpaRepository extends JpaRepository<OrganizationDetails, Long> {
	

}
