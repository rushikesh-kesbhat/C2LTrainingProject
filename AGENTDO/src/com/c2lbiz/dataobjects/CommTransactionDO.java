package com.c2lbiz.dataobjects;

import java.util.Date;

public class CommTransactionDO {
	private String transactionID;
	private String policySeq;
	private double commissionAmount;
	private Date dateTime;
	
	private static int counter = 0;

	public CommTransactionDO() {
		super();
		 this.transactionID = generateTransactionID();
		// TODO Auto-generated constructor stub
	}

    private synchronized String generateTransactionID() {
        counter++;
        return String.valueOf(counter);
    }

	@Override
	public String toString() {
		return "CommTransactionDO [tranasactionID=" + transactionID
				+ ", policySeq=" + policySeq + ", commissionAmount="
				+ commissionAmount + ", dateTime=" + dateTime + "]";
	}

	public String getTransactionID() {
		return transactionID;
	}

	public void setTransactionID(String tranasactionID) {
		this.transactionID = tranasactionID;
	}

	public String getPolicySeq() {
		return policySeq;
	}

	public void setPolicySeq(String policySeq) {
		this.policySeq = policySeq;
	}

	public double getCommissionAmount() {
		return commissionAmount;
	}

	public void setCommissionAmount(double commissionAmount) {
		this.commissionAmount = commissionAmount;
	}

	public Date getDateTime() {
		return dateTime;
	}

	public void setDateTime(Date dateTime) {
		this.dateTime = dateTime;
	}

}
