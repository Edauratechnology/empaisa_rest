package com.flexipaisa.security.dto;

import java.util.Set;

public class UserInfoDto {
	private Long id;
	private String name;
	private Long mobileNumber;
	private String profileURL;
	private String password;
	private UserKycDto userKyc;
	private String email;
	private Boolean isActive;
	private Set<OrganizationDetailDto> organizationDetails;
	private Set<BusinessActivityDto> businessActivity;
	private Set<BankAccountDto> bankAccounts;

	private String orderId;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(Long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getProfileURL() {
		return profileURL;
	}

	public void setProfileURL(String profileURL) {
		this.profileURL = profileURL;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public UserKycDto getUserKyc() {
		return userKyc;
	}

	public void setUserKyc(UserKycDto userKyc) {
		this.userKyc = userKyc;
	}

	public Set<OrganizationDetailDto> getOrganizationDetails() {
		return organizationDetails;
	}

	public void setOrganizationDetails(Set<OrganizationDetailDto> organizationDetails) {
		this.organizationDetails = organizationDetails;
	}

	public Set<BusinessActivityDto> getBusinessActivity() {
		return businessActivity;
	}

	public void setBusinessActivity(Set<BusinessActivityDto> businessActivity) {
		this.businessActivity = businessActivity;
	}

	public Set<BankAccountDto> getBankAccounts() {
		return bankAccounts;
	}

	public void setBankAccounts(Set<BankAccountDto> bankAccounts) {
		this.bankAccounts = bankAccounts;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	

}
