package com.flexipaisa.security.model;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class PartnershipFirm {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long partnershipId;
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id")
	private OrganizationDetails organizationDetails;
	private String partnershipGSTNumber;
	private String partnershipPANNumber;
	private String partnershipCertType;
	private String partnershipCertNumber;
	private String partnershipFirmAddress;
	private Integer noOfPartners;
	private String partnershipEmailAddress;
	private String partnershipWebsite;
	private String partnershipLandline;

	public Long getPartnershipId() {
		return partnershipId;
	}

	public void setPartnershipId(Long partnershipId) {
		this.partnershipId = partnershipId;
	}

	public OrganizationDetails getOrganizationDetails() {
		return organizationDetails;
	}

	public void setOrganizationDetails(OrganizationDetails organizationDetails) {
		this.organizationDetails = organizationDetails;
	}

	public String getPartnershipGSTNumber() {
		return partnershipGSTNumber;
	}

	public void setPartnershipGSTNumber(String partnershipGSTNumber) {
		this.partnershipGSTNumber = partnershipGSTNumber;
	}

	public String getPartnershipPANNumber() {
		return partnershipPANNumber;
	}

	public void setPartnershipPANNumber(String partnershipPANNumber) {
		this.partnershipPANNumber = partnershipPANNumber;
	}

	public String getPartnershipCertType() {
		return partnershipCertType;
	}

	public void setPartnershipCertType(String partnershipCertType) {
		this.partnershipCertType = partnershipCertType;
	}

	public String getPartnershipCertNumber() {
		return partnershipCertNumber;
	}

	public void setPartnershipCertNumber(String partnershipCertNumber) {
		this.partnershipCertNumber = partnershipCertNumber;
	}

	public String getPartnershipFirmAddress() {
		return partnershipFirmAddress;
	}

	public void setPartnershipFirmAddress(String partnershipFirmAddress) {
		this.partnershipFirmAddress = partnershipFirmAddress;
	}

	public Integer getNoOfPartners() {
		return noOfPartners;
	}

	public void setNoOfPartners(Integer noOfPartners) {
		this.noOfPartners = noOfPartners;
	}

	public String getPartnershipEmailAddress() {
		return partnershipEmailAddress;
	}

	public void setPartnershipEmailAddress(String partnershipEmailAddress) {
		this.partnershipEmailAddress = partnershipEmailAddress;
	}

	public String getPartnershipWebsite() {
		return partnershipWebsite;
	}

	public void setPartnershipWebsite(String partnershipWebsite) {
		this.partnershipWebsite = partnershipWebsite;
	}

	public String getPartnershipLandline() {
		return partnershipLandline;
	}

	public void setPartnershipLandline(String partnershipLandline) {
		this.partnershipLandline = partnershipLandline;
	}

}
