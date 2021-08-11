package com.flexipaisa.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.flexipaisa.security.model.UserInfo;

@Repository
public interface UserInfoJpaRepository extends JpaRepository<UserInfo, Long> {

	@Query("SELECT u FROM UserInfo u where CAST(u.mobileNumber as string)= :userName or u.email = :userName ")
	UserInfo findByMobileNumberOrEmail(@Param("userName") String userName);
	
	UserInfo findByMobileNumber( Long mobileNumber);
	
	UserInfo findByEmail( String email);
}
