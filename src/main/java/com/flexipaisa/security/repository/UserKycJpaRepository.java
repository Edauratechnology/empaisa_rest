package com.flexipaisa.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flexipaisa.security.model.UserKyc;

@Repository
public interface UserKycJpaRepository extends JpaRepository<UserKyc, Long> {
	

}
