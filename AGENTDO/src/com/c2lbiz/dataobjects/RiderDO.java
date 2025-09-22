package com.c2lbiz.dataobjects;

public class RiderDO {
	private String riderSeq;
	private String riderName;
	private double coverAmount;
	private String riderDescription;

	@Override
	public String toString() {
		return "RiderDO [riderSeq=" + riderSeq + ", riderName=" + riderName
				+ ", coverAmount=" + coverAmount + ", riderDescription="
				+ riderDescription + "]";
	}

	public String getRiderSeq() {
		return riderSeq;
	}

	public void setRiderSeq(String riderSeq) {
		this.riderSeq = riderSeq;
	}

	public String getRiderName() {
		return riderName;
	}

	public void setRiderName(String riderName) {
		this.riderName = riderName;
	}

	public double getCoverAmount() {
		return coverAmount;
	}

	public void setCoverAmount(double coverAmount) {
		this.coverAmount = coverAmount;
	}

	public String getRiderDescription() {
		return riderDescription;
	}

	public void setRiderDescription(String riderDescription) {
		this.riderDescription = riderDescription;
	}

	public RiderDO() {
		super();
		// TODO Auto-generated constructor stub
	}

}
