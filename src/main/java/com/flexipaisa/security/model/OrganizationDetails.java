package com.flexipaisa.security.model;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

@Entity
public class OrganizationDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long orgId;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	private UserInfo userInfo;
	private String firmName;
	private String firmType;
	private Long orgAadharCardNum;
	private String orgEmail;
	@OneToOne(mappedBy = "organizationDetails", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private PvtPublicLtd pvtPublicLtd;
	@OneToOne(mappedBy = "organizationDetails", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private SoleProprietor soleProprietor;
	@OneToOne(mappedBy = "organizationDetails", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private LLP llp;
	@OneToOne(mappedBy = "organizationDetails", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private PartnershipFirm partnershipFirm;
	
	@OneToOne(mappedBy = "organizationDetails", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Order order;

	public Long getOrgId() {
		return orgId;
	}

	public void setOrgId(Long orgId) {
		this.orgId = orgId;
	}

	public UserInfo getUserInfo() {
		return userInfo;
	}

	public void setUserInfo(UserInfo userInfo) {
		this.userInfo = userInfo;
	}

	public String getFirmName() {
		return firmName;
	}

	public void setFirmName(String firmName) {
		this.firmName = firmName;
	}

	public String getFirmType() {
		return firmType;
	}

	public void setFirmType(String firmType) {
		this.firmType = firmType;
	}

	public Long getOrgAadharCardNum() {
		return orgAadharCardNum;
	}

	public void setOrgAadharCardNum(Long orgAadharCardNum) {
		this.orgAadharCardNum = orgAadharCardNum;
	}

	public String getOrgEmail() {
		return orgEmail;
	}

	public void setOrgEmail(String orgEmail) {
		this.orgEmail = orgEmail;
	}

	public PvtPublicLtd getPvtPublicLtd() {
		return pvtPublicLtd;
	}

	public void setPvtPublicLtd(PvtPublicLtd pvtPublicLtd) {
		this.pvtPublicLtd = pvtPublicLtd;
	}

	public SoleProprietor getSoleProprietor() {
		return soleProprietor;
	}

	public void setSoleProprietor(SoleProprietor soleProprietor) {
		this.soleProprietor = soleProprietor;
	}

	public LLP getLlp() {
		return llp;
	}

	public void setLlp(LLP llp) {
		this.llp = llp;
	}

	public PartnershipFirm getPartnershipFirm() {
		return partnershipFirm;
	}

	public void setPartnershipFirm(PartnershipFirm partnershipFirm) {
		this.partnershipFirm = partnershipFirm;
	}

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}
	
	

}
