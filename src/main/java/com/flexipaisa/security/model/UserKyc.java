package com.flexipaisa.security.model;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class UserKyc {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long kycId;
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id")
	private UserInfo userInfo;
	private String kycName;
	private String panCardNumber;
	private Long aadharCardNumber;
	private String kycEmail;
	private String imgURL;

	public Long getKycId() {
		return kycId;
	}

	public void setKycId(Long kycId) {
		this.kycId = kycId;
	}

	public UserInfo getUserInfo() {
		return userInfo;
	}

	public void setUserInfo(UserInfo userInfo) {
		this.userInfo = userInfo;
	}

	public String getKycName() {
		return kycName;
	}

	public void setKycName(String kycName) {
		this.kycName = kycName;
	}

	public String getPanCardNumber() {
		return panCardNumber;
	}

	public void setPanCardNumber(String panCardNumber) {
		this.panCardNumber = panCardNumber;
	}

	public Long getAadharCardNumber() {
		return aadharCardNumber;
	}

	public void setAadharCardNumber(Long aadharCardNumber) {
		this.aadharCardNumber = aadharCardNumber;
	}

	public String getKycEmail() {
		return kycEmail;
	}

	public void setKycEmail(String kycEmail) {
		this.kycEmail = kycEmail;
	}

	public String getImgURL() {
		return imgURL;
	}

	public void setImgURL(String imgURL) {
		this.imgURL = imgURL;
	}

}
