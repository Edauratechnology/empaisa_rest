package com.flexipaisa.security.service;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.flexipaisa.security.exception.BadRequestException;
import com.flexipaisa.security.model.UserInfo;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
	@Autowired
	private UserInfoService userInfoDAO;

	@Autowired
	BCryptPasswordEncoder bCryptPasswordEncoder;

	@Override
	public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
		UserInfo userInfo = userInfoDAO.getUserInfoByUserName(userName);
		if(!userInfo.getIsActive())
			throw new BadRequestException("User is not activated");
		GrantedAuthority authority = new SimpleGrantedAuthority("USER");
		User user;
		if (userInfo.getMobileNumber() == null) {
			user = new User(userInfo.getEmail(), userInfo.getPassword(), Arrays.asList(authority));
		} else {
			user = new User(userInfo.getMobileNumber().toString(), bCryptPasswordEncoder.encode("empaisa@123$"),
					Arrays.asList(authority));
		}
		return user;
	}
}