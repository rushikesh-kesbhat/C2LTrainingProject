package com.c2lbiz.dataobjects;

public class SingletonSequenceGenerator {
	public int addressSeq;
	public int contactSeq;
	public int agentSeq;
	public int policySeq;
	public int partySeq;
	public int riderSeq;
	public int transactionID;
	
	static SingletonSequenceGenerator obj;

	private SingletonSequenceGenerator() {
		this.addressSeq = 1;
		this.contactSeq = 1;
		this.agentSeq = 6;
							// 4 hardcoded values for directors and agent
							// managers hence 5.
		this.policySeq = 1;
		this.partySeq = 1;
		this.riderSeq = 1;
		this.transactionID = 1;
	}

	public static SingletonSequenceGenerator getInstance() {
		if (obj == null) {
			obj = new SingletonSequenceGenerator();
			return obj;
		}
		return obj;
	}
}
