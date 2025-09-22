package com.c2lbiz.dataobjects;

import java.util.ArrayList;
import java.util.List;

public class TermInsuranceDO extends BasePolicyDO {
	private String policySeq;
	private double premiumAmt;
	private double sumAssured;
	
	List<RiderDO> riders = new ArrayList<RiderDO>();


	public String getPolicySeq() {
		return policySeq;
	}


	public void setPolicySeq(String policySeq) {
		this.policySeq = policySeq;
	}


	public double getPremiumAmt() {
		return premiumAmt;
	}


	public void setPremiumAmt(double premiumAmt) {
		this.premiumAmt = premiumAmt;
	}


	public double getSumAssured() {
		return sumAssured;
	}


	public void setSumAssured(double sumAssured) {
		this.sumAssured = sumAssured;
	}


	public List<RiderDO> getRiders() {
		return riders;
	}


	public void setRiders(List<RiderDO> riders) {
		this.riders = riders;
	}


	public TermInsuranceDO() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
	public String toString() {
		return "TermInsuranceDO [policySeq=" + policySeq + ", premiumAmt="
				+ premiumAmt + ", sumAssured=" + sumAssured + ", riders="
				+ riders + "]";
	}
	
	
}
