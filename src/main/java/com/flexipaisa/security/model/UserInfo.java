package com.flexipaisa.security.model;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "user_info")
public class UserInfo implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	private String name;
	private Long mobileNumber;
	private String profileURL;
	@OneToOne(mappedBy = "userInfo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private UserKyc userKyc;
	private String email;
	private String password;
	private Boolean isActive;
	@OneToMany(mappedBy = "userInfo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Set<OrganizationDetails> organizationDetails;
	@OneToMany(mappedBy = "userInfo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Set<BusinessActivity> businessActivity;
	@OneToMany(mappedBy = "userInfo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Set<BankAccount> bankAccounts;
	@OneToMany(mappedBy = "userInfo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Set<UserOtp> userOtps;
	
	@OneToMany(mappedBy = "userInfo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Set<Order> orders;
	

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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public Set<BusinessActivity> getBusinessActivity() {
		return businessActivity;
	}

	public void setBusinessActivity(Set<BusinessActivity> businessActivity) {
		this.businessActivity = businessActivity;
	}

	public Set<BankAccount> getBankAccounts() {
		return bankAccounts;
	}

	public void setBankAccounts(Set<BankAccount> bankAccounts) {
		this.bankAccounts = bankAccounts;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}


	public UserKyc getUserKyc() {
		return userKyc;
	}

	public void setUserKyc(UserKyc userKyc) {
		this.userKyc = userKyc;
	}

	public Set<OrganizationDetails> getOrganizationDetails() {
		return organizationDetails;
	}

	public void setOrganizationDetails(Set<OrganizationDetails> organizationDetails) {
		this.organizationDetails = organizationDetails;
	}

	public Set<UserOtp> getUserOtps() {
		return userOtps;
	}

	public void setUserOtps(Set<UserOtp> userOtps) {
		this.userOtps = userOtps;
	}

	public Set<Order> getOrders() {
		return orders;
	}

	public void setOrders(Set<Order> orders) {
		this.orders = orders;
	}

}
