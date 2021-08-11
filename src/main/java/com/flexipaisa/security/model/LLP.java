package com.flexipaisa.security.model;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class LLP {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long llpId;
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id")
	private OrganizationDetails organizationDetails;
	private String panCard;
	private String gstNumber;
	private String firmAddress;
	private Integer noOfPartner;
	private String regNumber;
	private String regURL;
	private String emailOrWebsite;
	private String landline;
	private Boolean isSigned;

	public Long getLlpId() {
		return llpId;
	}

	public void setLlpId(Long llpId) {
		this.llpId = llpId;
	}

	public OrganizationDetails getOrganizationDetails() {
		return organizationDetails;
	}

	public void setOrganizationDetails(OrganizationDetails organizationDetails) {
		this.organizationDetails = organizationDetails;
	}

	public String getPanCard() {
		return panCard;
	}

	public void setPanCard(String panCard) {
		this.panCard = panCard;
	}

	public String getGstNumber() {
		return gstNumber;
	}

	public void setGstNumber(String gstNumber) {
		this.gstNumber = gstNumber;
	}

	public String getFirmAddress() {
		return firmAddress;
	}

	public void setFirmAddress(String firmAddress) {
		this.firmAddress = firmAddress;
	}

	public Integer getNoOfPartner() {
		return noOfPartner;
	}

	public void setNoOfPartner(Integer noOfPartner) {
		this.noOfPartner = noOfPartner;
	}

	public String getRegNumber() {
		return regNumber;
	}

	public void setRegNumber(String regNumber) {
		this.regNumber = regNumber;
	}

	public String getRegURL() {
		return regURL;
	}

	public void setRegURL(String regURL) {
		this.regURL = regURL;
	}

	public String getEmailOrWebsite() {
		return emailOrWebsite;
	}

	public void setEmailOrWebsite(String emailOrWebsite) {
		this.emailOrWebsite = emailOrWebsite;
	}

	public String getLandline() {
		return landline;
	}

	public void setLandline(String landline) {
		this.landline = landline;
	}

	public Boolean getIsSigned() {
		return isSigned;
	}

	public void setIsSigned(Boolean isSigned) {
		this.isSigned = isSigned;
	}

}
