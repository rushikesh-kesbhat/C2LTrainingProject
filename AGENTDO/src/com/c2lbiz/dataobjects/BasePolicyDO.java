package com.c2lbiz.dataobjects;

public class BasePolicyDO implements TermsAndConditionINTF {
	private String agentSeq;
	private String partySeq;
	private String partyName;
	private String paymentFrequency;

	public void disclaimerMessage() {
		System.out
				.println("1. Eligibility:"
						+

						"Exclusive offering to ICICI Bank customers who are insured members"
						+ "21 to 75 years for Adult, children from 91 days to 20 years; child will be covered under floater plan only"
						+ "2. Tenure: 1 Years"
						+ "3. Family definition: Self, Spouse, Dependent parents, Dependent siblings and max. 2 dependent children upto 20 years of Age "
						+ "4. Room rent restriction: NIL "
						+ "5. Pre-Policy Medicals:"
						+ " Tele underwriting above age 55 years and also incase of declared pre-existing disease"
						+ "Medical test for above 65 years of age and for Rs. 75 Lakhs and Rs. 1 Cr Sum Insured options"
						+ "WAITING PERIOD"
						+ "1. Cooling period: 30 days for all diseases except hospitalisation due to accident"
						+ "2. Specific exclusion: Standard list of diseases & procedures (kindly refer to 1 year exclusion list) will be covered after"
						+ "12 months of continuous coverage"
						+ "3. Pre-existing disease(s) (PED):"
						+

						"Declared & accepted PED will be covered with NIL waiting period"
						+ "PED needs to be declared by insured for all insured members in policy"
						+ "Any non-declaration of PED will lead to rejection of claims and cancellation of policy"
						+ "4. Maternity cover: This cover can be availed only if both the insured & spouse are covered under the same plan for a continuous duration of 12 months");
		System.out
				.println("Disclaimer"
						+ "Insurance is a subject matter of solicitation. The information provided in this website cannot substitute for the advice of a licensed professional. The information and data provided on this website is of a general nature and strictly for informational purposes. The Insurance Regulatory and Development Authority Of India (IRDAI) accepts no responsibility or liability for decisions based whatsoever with regard to the information on this website."
						+

						"The Insurance Regulatory and Development Authority Of India(IRDAI) maintains this website to enhance public access and awareness to information about the IRDAI and the licensed entities and their functions. Our goal is to keep this information timely and accurate. If errors are brought to our attention, we will try to correct them."
						+

						"This information is:"
						+

						"1 of a general nature only and is not intended to address the specific circumstances of any particular individual or entity;"
						+

						"2 not necessarily comprehensive, complete, accurate or up to date; not professional or legal advice (if you need specific advice, you should always consult a suitably qualified professional).");
	}

	public BasePolicyDO() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "BasePolicyDO [agentSeq=" + agentSeq + ", partySeq=" + partySeq
				+ ", partyName=" + partyName + "]";
	}

	public String getAgentSeq() {
		return agentSeq;
	}

	public void setAgentSeq(String agentSeq) {
		this.agentSeq = agentSeq;
	}

	public String getPartySeq() {
		return partySeq;
	}

	public void setPartySeq(String partySeq) {
		this.partySeq = partySeq;
	}

	public String getPartyName() {
		return partyName;
	}

	public void setPartyName(String partyName) {
		this.partyName = partyName;
	}
	public void setPaymentFrequency(String paymentFrequency) {
		this.paymentFrequency = paymentFrequency;
	}
	public String getPaymentFrequency() {
		return paymentFrequency;
	}
	
	
	public BasePolicyDO(String agentSeq, String partySeq, String partyName,String paymentFrequency) {
	    this.agentSeq = agentSeq;
	    this.partySeq = partySeq;
	    this.partyName = partyName;
	    this.paymentFrequency=paymentFrequency;
	    
	}


}
