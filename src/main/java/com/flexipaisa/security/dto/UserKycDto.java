package com.flexipaisa.security.dto;

import com.flexipaisa.security.model.UserInfo;

public class UserKycDto {
	private Long kycId;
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
