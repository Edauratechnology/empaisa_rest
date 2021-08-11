package com.flexipaisa.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flexipaisa.security.model.BusinessActivity;

@Repository
public interface BusinessActivityJpaRepository extends JpaRepository<BusinessActivity, Long> {
	

}
