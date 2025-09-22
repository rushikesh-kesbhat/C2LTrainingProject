package com.c2lbiz.dataobjects;

public class AgentContactDO {
	private String contactSeq;
	private String contactType;
	private String contactNum;

	public String getContactSeq() {
		return contactSeq;
	}

	public void setContactSeq(String contactSeq) {
		this.contactSeq = contactSeq;
	}

	public String getContactType() {
		return contactType;
	}

	public void setContactType(String contactType) {
		this.contactType = contactType;
	}

	public String getContactNum() {
		return contactNum;
	}

	public void setContactNum(String contactNum) {
		this.contactNum = contactNum;
	}

	// public AgentContactDO(String contactSeq, String contactType,
	// String contactNum) {
	// super();
	// this.contactSeq = contactSeq;
	// this.contactType = contactType;
	// this.contactNum = contactNum;
	// }
	public AgentContactDO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String toString() {
		return "AgentContactDO [contactSeq=" + contactSeq + ", contactType="
				+ contactType + ", contactNum=" + contactNum + "]";
	}

}
