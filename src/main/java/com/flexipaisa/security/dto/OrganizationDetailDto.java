package com.flexipaisa.security.dto;

public class OrganizationDetailDto {
	private Long orgId;
	private Long userId;
	private String firmName;
	private String firmType;
	private Long orgAadharCardNum;
	private Long amount;
	private String orgEmail;
	private PvtPublicLtdDto pvtPublicLtd;
	private SoleProprietorDto soleProprietor;
	private LLPDto llp;
	private PartnershipFirmDto partnershipFirm;
	private OrderDtoResponse orderDto;

	public Long getOrgId() {
		return orgId;
	}

	public void setOrgId(Long orgId) {
		this.orgId = orgId;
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

	public PvtPublicLtdDto getPvtPublicLtd() {
		return pvtPublicLtd;
	}

	public void setPvtPublicLtd(PvtPublicLtdDto pvtPublicLtd) {
		this.pvtPublicLtd = pvtPublicLtd;
	}

	public SoleProprietorDto getSoleProprietor() {
		return soleProprietor;
	}

	public void setSoleProprietor(SoleProprietorDto soleProprietor) {
		this.soleProprietor = soleProprietor;
	}

	public LLPDto getLlp() {
		return llp;
	}

	public void setLlp(LLPDto llp) {
		this.llp = llp;
	}

	public PartnershipFirmDto getPartnershipFirm() {
		return partnershipFirm;
	}

	public void setPartnershipFirm(PartnershipFirmDto partnershipFirm) {
		this.partnershipFirm = partnershipFirm;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public OrderDtoResponse getOrderDto() {
		return orderDto;
	}

	public void setOrderDto(OrderDtoResponse orderDto) {
		this.orderDto = orderDto;
	}

	public Long getAmount() {
		return amount;
	}

	public void setAmount(Long amount) {
		this.amount = amount;
	}

}
