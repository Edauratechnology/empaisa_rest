package com.flexipaisa.security.dto;

public class BusinessActivityDto {
	private Long id;
	private Integer businessYears;
	private Long userId;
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

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

}
