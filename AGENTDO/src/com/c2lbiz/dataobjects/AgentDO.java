package com.c2lbiz.dataobjects;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class AgentDO {
	private String agentSeq;
	private String designationCd;
	private String reportsTo; // will store the agent sequence of the boss not the actual designation
	private String genderCd;
	private String title;
	private String agentName1;
	private String agentLastName1;
	private Date licenseIssueDate;
	private int validityPeriod;
	private String channelCd;
	
	List<AgentContactDO> contactsList = new ArrayList<AgentContactDO>();
	List<AgentAddressDO>  addressesList = new ArrayList<AgentAddressDO>();
	
	
//	public AgentDO(String agentSeq, String designationCd, String reportsTo,
//			String genderCd, String title, String agentName1,
//			String agentLastName1, Date licenseIssueDate, int validityPeriod,
//			String channelCd) 
//	{
//		super();
//		this.agentSeq = agentSeq;
//		this.designationCd = designationCd;
//		this.reportsTo = reportsTo;
//		this.genderCd = genderCd;
//		this.title = title;
//		this.agentName1 = agentName1;
//		this.agentLastName1 = agentLastName1;
//		this.licenseIssueDate = licenseIssueDate;
//		this.validityPeriod = validityPeriod;
//		this.channelCd = channelCd;
//	}

	public List<AgentContactDO> getContactsList() {
		return contactsList;
	}

	public void setContactsList(List<AgentContactDO> contactsList) {
		this.contactsList = contactsList;
	}


	public List<AgentAddressDO> getAddressesList() {
		return addressesList;
	}


	public void setAddressesList(List<AgentAddressDO> addressesList) {
		this.addressesList = addressesList;
	}


	public String getAgentSeq() {
		return agentSeq;
	}


	public void setAgentSeq(String agentSeq) {
		this.agentSeq = agentSeq;
	}


	public String getDesignationCd() {
		return designationCd;
	}

	public void setDesignationCd(String designationCd) {
		this.designationCd = designationCd;
	}

	public String getReportsTo() {
		return reportsTo;
	}

	public void setReportsTo(String reportsTo) {
		this.reportsTo = reportsTo;
	}

	public String getGenderCd() {
		return genderCd;
	}

	public void setGenderCd(String genderCd) {
		this.genderCd = genderCd;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAgentName1() {
		return agentName1;
	}

	public void setAgentName1(String agentName1) {
		this.agentName1 = agentName1;
	}

	public String getAgentLastName1() {
		return agentLastName1;
	}

	public void setAgentLastName1(String agentLastName1) {
		this.agentLastName1 = agentLastName1;
	}

	public Date getLicenseIssueDate() {
		return licenseIssueDate;
	}

	public void setLicenseIssueDate(Date licenseIssueDate) {
		this.licenseIssueDate = licenseIssueDate;
	}

	public int getValidityPeriod() {
		return validityPeriod;
	}

	public void setValidityPeriod(int validityPeriod) {
		this.validityPeriod = validityPeriod;
	}

	public String getChannelCd() {
		return channelCd;
	}

	public void setChannelCd(String channelCd) {
		this.channelCd = channelCd;
	}

	public AgentDO() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "AgentDO [agentSeq=" + agentSeq + ", designationCd="
				+ designationCd + ", reportsTo=" + reportsTo + ", genderCd="
				+ genderCd + ", title=" + title + ", agentName1=" + agentName1
				+ ", agentLastName1=" + agentLastName1 + ", licenseIssueDate="
				+ licenseIssueDate + ", validityPeriod=" + validityPeriod
				+ ", channelCd=" + channelCd + ", contactsList=" + contactsList
				+ ", addressesList=" + addressesList + "]";
	}

	
	
	
	
	
	
	
	
	

}
