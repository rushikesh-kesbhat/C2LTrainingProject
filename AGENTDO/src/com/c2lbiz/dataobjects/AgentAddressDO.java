package com.c2lbiz.dataobjects;

public class AgentAddressDO {
	private String addressSeq;
	private String addressType;
	private String countryCd;
	private String stateCd;
	private String addressDetails;
	private int pinCode;
	private String primaryAddress;

	public String getAddressSeq() {
		return addressSeq;
	}

	public void setAddressSeq(String addressSeq) {
		this.addressSeq = addressSeq;
	}

	public String getAddressType() {
		return addressType;
	}

	public void setAddressType(String addressType) {
		this.addressType = addressType;
	}

	public String getCountryCd() {
		return countryCd;
	}

	public void setCountryCd(String countryCd) {
		this.countryCd = countryCd;
	}

	public String getStateCd() {
		return stateCd;
	}

	public void setStateCd(String stateCd) {
		this.stateCd = stateCd;
	}

	public String getAddressDetails() {
		return addressDetails;
	}

	public void setAddressDetails(String addressDetails) {
		this.addressDetails = addressDetails;
	}

	public int getPinCode() {
		return pinCode;
	}

	public void setPinCode(int pinCode) {
		this.pinCode = pinCode;
	}

	public String getPrimaryAddress() {
		return primaryAddress;
	}

	public void setPrimaryAddress(String primaryAddress) {
		this.primaryAddress = primaryAddress;
	}

	// public AgentAddressDO(String addressSeq, String addressType,
	// String countryCd, String stateCd, String addressDetails,
	// String pinCode, String primaryAddress) {
	// super();
	// this.addressSeq = addressSeq;
	// this.addressType = addressType;
	// this.countryCd = countryCd;
	// this.stateCd = stateCd;
	// this.addressDetails = addressDetails;
	// this.pinCode = pinCode;
	// this.primaryAddress = primaryAddress;
	// }

	public AgentAddressDO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String toString() {
		return "AgentAddressDO [addressSeq=" + addressSeq + ", addressType="
				+ addressType + ", countryCd=" + countryCd + ", stateCd="
				+ stateCd + ", addressDetails=" + addressDetails + ", pinCode="
				+ pinCode + ", primaryAddress=" + primaryAddress + "]";
	}

}
