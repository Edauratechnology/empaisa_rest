package com.flexipaisa.security.model;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class SoleProprietor {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long soleProprietorId;
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id")
	private OrganizationDetails organizationDetails;
	private String soleProprietorGSTNumber;
	private String soleProprietorCertType;
	private String soleProprietorCertNumber;
	private String soleProprietorFirmAddress;
	private String soleProprietorOtherAddress;

	public Long getSoleProprietorId() {
		return soleProprietorId;
	}

	public void setSoleProprietorId(Long soleProprietorId) {
		this.soleProprietorId = soleProprietorId;
	}

	public OrganizationDetails getOrganizationDetails() {
		return organizationDetails;
	}

	public void setOrganizationDetails(OrganizationDetails organizationDetails) {
		this.organizationDetails = organizationDetails;
	}

	public String getSoleProprietorGSTNumber() {
		return soleProprietorGSTNumber;
	}

	public void setSoleProprietorGSTNumber(String soleProprietorGSTNumber) {
		this.soleProprietorGSTNumber = soleProprietorGSTNumber;
	}

	public String getSoleProprietorCertType() {
		return soleProprietorCertType;
	}

	public void setSoleProprietorCertType(String soleProprietorCertType) {
		this.soleProprietorCertType = soleProprietorCertType;
	}

	public String getSoleProprietorCertNumber() {
		return soleProprietorCertNumber;
	}

	public void setSoleProprietorCertNumber(String soleProprietorCertNumber) {
		this.soleProprietorCertNumber = soleProprietorCertNumber;
	}

	public String getSoleProprietorFirmAddress() {
		return soleProprietorFirmAddress;
	}

	public void setSoleProprietorFirmAddress(String soleProprietorFirmAddress) {
		this.soleProprietorFirmAddress = soleProprietorFirmAddress;
	}

	public String getSoleProprietorOtherAddress() {
		return soleProprietorOtherAddress;
	}

	public void setSoleProprietorOtherAddress(String soleProprietorOtherAddress) {
		this.soleProprietorOtherAddress = soleProprietorOtherAddress;
	}

}
