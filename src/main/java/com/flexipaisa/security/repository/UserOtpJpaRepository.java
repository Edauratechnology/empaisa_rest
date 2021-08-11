package com.flexipaisa.security.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.flexipaisa.security.model.UserInfo;
import com.flexipaisa.security.model.UserOtp;

@Repository
public interface UserOtpJpaRepository extends JpaRepository<UserOtp, Long> {

	@Query("select uo from UserOtp uo where uo.otp = :otp and uo.userInfo = :userInfo and uo.validTo > now() ORDER BY uo.id DESC")
	List<UserOtp> findByOtpAndUserByOrderByValidFrom(@Param("otp") String otp, @Param("userInfo") UserInfo userInfo);
}
