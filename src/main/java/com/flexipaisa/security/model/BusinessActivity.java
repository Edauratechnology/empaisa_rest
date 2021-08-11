package com.flexipaisa.security.model;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class BusinessActivity {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	private UserInfo userInfo;
	private Integer businessYears;
	private String description;
	private Integer annualTurnover;
	private String electricityBillNumber;
	private String electricityBillUrl;
	private String purposeOfLoan;
	private Integer tenure;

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

	public Integer getBusinessYears() {
		return businessYears;
	}

	public void setBusinessYears(Integer businessYears) {
		this.businessYears = businessYears;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getAnnualTurnover() {
		return annualTurnover;
	}

	public void setAnnualTurnover(Integer annualTurnover) {
		this.annualTurnover = annualTurnover;
	}

	public String getElectricityBillNumber() {
		return electricityBillNumber;
	}

	public void setElectricityBillNumber(String electricityBillNumber) {
		this.electricityBillNumber = electricityBillNumber;
	}

	public String getElectricityBillUrl() {
		return electricityBillUrl;
	}

	public void setElectricityBillUrl(String electricityBillUrl) {
		this.electricityBillUrl = electricityBillUrl;
	}

	public String getPurposeOfLoan() {
		return purposeOfLoan;
	}

	public void setPurposeOfLoan(String purposeOfLoan) {
		this.purposeOfLoan = purposeOfLoan;
	}

	public Integer getTenure() {
		return tenure;
	}

	public void setTenure(Integer tenure) {
		this.tenure = tenure;
	}

}
