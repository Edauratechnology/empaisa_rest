package com.flexipaisa.security.model;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class BankAccount {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	private UserInfo userInfo;
	private String bankName;
	private String accountNumber;
	private String branch;
	private String ifscCode;
	private Integer noOfSignatorries;
	private Boolean anyOtherBank;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public UserInfo getUserInfo() {
		return userInfo;
	}

	public void setUserInfo(UserInfo userInfo) {
		this.userInfo = userInfo;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public Integer getNoOfSignatorries() {
		return noOfSignatorries;
	}

	public void setNoOfSignatorries(Integer noOfSignatorries) {
		this.noOfSignatorries = noOfSignatorries;
	}

	public Boolean getAnyOtherBank() {
		return anyOtherBank;
	}

	public void setAnyOtherBank(Boolean anyOtherBank) {
		this.anyOtherBank = anyOtherBank;
	}

	@Override
	public int hashCode() {
		return id.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		BankAccount b = (BankAccount) obj;
		return b.id.equals(this.id);
	}
}
