package com.flexipaisa.security.dto;

public class BankAccountDto {
	private Long id;
	private Long userId;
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

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}
	
	

}
