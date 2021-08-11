package com.flexipaisa.security.model;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class PvtPublicLtd {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long pvtId;

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id")
	private OrganizationDetails organizationDetails;

	private String panCard;
	private String gstNumber;
	private String firmAddress;
	private Integer noOfDirectors;
	private String aoaNumber;
	private String aoaURL;
	private String uinROCNumber;
	private String uinROCURL;
	private String emailOrWebsite;
	private String landline;
	private Boolean isSigned;

	public Long getPvtId() {
		return pvtId;
	}

	public void setPvtId(Long pvtId) {
		this.pvtId = pvtId;
	}

	public OrganizationDetails getOrganizationDetails() {
		return this.organizationDetails;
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

	public Integer getNoOfDirectors() {
		return noOfDirectors;
	}

	public void setNoOfDirectors(Integer noOfDirectors) {
		this.noOfDirectors = noOfDirectors;
	}

	public String getAoaNumber() {
		return aoaNumber;
	}

	public void setAoaNumber(String aoaNumber) {
		this.aoaNumber = aoaNumber;
	}

	public String getAoaURL() {
		return aoaURL;
	}

	public void setAoaURL(String aoaURL) {
		this.aoaURL = aoaURL;
	}

	public String getUinROCNumber() {
		return uinROCNumber;
	}

	public void setUinROCNumber(String uinROCNumber) {
		this.uinROCNumber = uinROCNumber;
	}

	public String getUinROCURL() {
		return uinROCURL;
	}

	public void setUinROCURL(String uinROCURL) {
		this.uinROCURL = uinROCURL;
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
