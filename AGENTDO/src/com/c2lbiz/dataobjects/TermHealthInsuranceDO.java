package com.c2lbiz.dataobjects;

import java.util.ArrayList;
import java.util.List;

public class TermHealthInsuranceDO extends BasePolicyDO {
	private String policySeq;
	private Double premiumAmt;
	private Double sumAssured;
	private Double healthCover;
	
	List<RiderDO> riders = new ArrayList<RiderDO>();

	public List<RiderDO> getRiders() {
		return riders;
	}

	public void setRiders(List<RiderDO> riders) {
		this.riders = riders;
	}

	
	
	public String toString() {
		return "TermHealthInsuranceDO [policySeq=" + policySeq
				+ ", premiumAmt=" + premiumAmt + ", sumAssured=" + sumAssured
				+ ", healthCover=" + healthCover + ", riders=" + riders + "]";
	}

	public String getPolicySeq() {
		return policySeq;
	}

	
	
	public void setPolicySeq(String policySeq) {
		this.policySeq = policySeq;
	}

	public Double getPremiumAmt() {
		return premiumAmt;
	}

	public void setPremiumAmt(Double premiumAmt) {
		this.premiumAmt = premiumAmt;
	}

	public Double getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(Double sumAssured) {
		this.sumAssured = sumAssured;
	}

	public Double getHealthCover() {
		return healthCover;
	}

	public void setHealthCover(Double healthCover) {
		this.healthCover = healthCover;
	}

	public TermHealthInsuranceDO() {
		super();
		// TODO Auto-generated constructor stub
	}
}
