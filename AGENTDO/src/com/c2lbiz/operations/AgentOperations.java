package com.c2lbiz.operations;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Scanner;

import com.c2lbiz.dataobjects.AgentDO;
import com.c2lbiz.dataobjects.BasePolicyDO;
import com.c2lbiz.dataobjects.CommTransactionDO;
import com.c2lbiz.dataobjects.NoSuchRecordFoundException;

@SuppressWarnings("unused")
public class AgentOperations {

	public static LinkedHashMap<String, Object> AgentData = new LinkedHashMap<String, Object>();
	public static LinkedHashMap<String, LinkedHashMap<String, BasePolicyDO>> AgentSales = new LinkedHashMap<String, LinkedHashMap<String, BasePolicyDO>>();
	public static LinkedHashMap<String, BasePolicyDO> PolicySalesData = new LinkedHashMap<String, BasePolicyDO>();
	public static LinkedHashMap<String, ArrayList<CommTransactionDO>> commData = new LinkedHashMap<String, ArrayList<CommTransactionDO>>();

	static {
		AgentDO Director1 = new AgentDO();
		Director1.setAgentSeq(String.valueOf(1));
		Director1.setAgentName1("Bhavesh");
		Director1.setAgentLastName1("Lalan");
		Director1.setChannelCd("Bancassurance");
		Director1.setGenderCd("Male");
		Director1.setLicenseIssueDate(DateUtil.getFormattedDate("22-04-2005", "dd-MM-yyyy"));
		Director1.setTitle("Mr.");
		Director1.setValidityPeriod(2);
		Director1.setDesignationCd("DIRECTOR");
		// Director1.setReportsTo() //director doesn't report to anyone.

		AgentDO Director2 = new AgentDO();
		Director2.setAgentSeq(String.valueOf(2));
		Director2.setAgentName1("Sourabh");
		Director2.setAgentLastName1("Gosawmi");
		Director2.setChannelCd("Broker");
		Director2.setGenderCd("Male");
		Director2.setLicenseIssueDate(DateUtil.getFormattedDate("22-04-2006", "dd-MM-yyyy"));
		Director2.setTitle("Mr.");
		Director2.setValidityPeriod(3);
		Director2.setDesignationCd("AGENT MANAGER");
		Director2.setReportsTo(String.valueOf(1) );

		AgentDO AgentManager1 = new AgentDO();
		AgentManager1.setAgentSeq(String.valueOf(3));
		AgentManager1.setAgentName1("Tanishq");
		AgentManager1.setAgentLastName1("Kabir");
		AgentManager1.setChannelCd("Agency");
		AgentManager1.setGenderCd("Male");
		AgentManager1.setLicenseIssueDate(DateUtil.getFormattedDate("22-04-2007", "dd-MM-yyyy"));
		AgentManager1.setTitle("Mr.");
		AgentManager1.setValidityPeriod(4);
		AgentManager1.setDesignationCd("AGENT MANAGER");
		AgentManager1.setReportsTo(String.valueOf(1));

		AgentDO AgentManager2 = new AgentDO();
		AgentManager2.setAgentSeq(String.valueOf(4));
		AgentManager2.setAgentName1("Swara");
		AgentManager2.setAgentLastName1("Bhoir");
		AgentManager2.setChannelCd("Agency");
		AgentManager2.setGenderCd("Female");
		AgentManager2.setLicenseIssueDate(DateUtil.getFormattedDate("22-04-2008", "dd-MM-yyyy"));
		AgentManager2.setTitle("Miss.");
		AgentManager2.setValidityPeriod(4);
		AgentManager2.setDesignationCd("AGENT MANAGER");
		AgentManager2.setReportsTo(String.valueOf(1));
		
		AgentDO Agent1 = new AgentDO();
		Agent1.setAgentSeq(String.valueOf(5));
		Agent1.setAgentName1("S");
		Agent1.setAgentLastName1("B");
		Agent1.setChannelCd("Agency");
		Agent1.setGenderCd("Female");
		Agent1.setLicenseIssueDate(DateUtil.getFormattedDate("22-04-2008", "dd-MM-yyyy"));
		Agent1.setTitle("Miss.");
		Agent1.setValidityPeriod(4);
		Agent1.setDesignationCd("AGENT");
		Agent1.setReportsTo(String.valueOf(3));
		

		AgentData.put(Director1.getAgentSeq(), Director1);
		AgentData.put(Director2.getAgentSeq(), Director2);
		AgentData.put(AgentManager1.getAgentSeq(), AgentManager1);
		AgentData.put(AgentManager2.getAgentSeq(), AgentManager2);
		AgentData.put(Agent1.getAgentSeq(), Agent1);
		// System.out.println(Director1);

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
			System.out.println("1. Register Agent: "); // To register the agent.
			System.out.println("2. Edit: "); // Edit the details of an agent.
			System.out.println("3. Search: "); // Search the details of an
												// agent.
			System.out.println("4. Delete: "); // Delete the details of an
												// agent.
			System.out.println("5. Download: "); // Download the details of an
													// agent using fileutil.
			System.out.println("6. Buy Policy: ");
			System.out.println("7. Pay Premium");
			System.out.println("8. Display Commission ");
			System.out.println("9. Agent List");
			System.out.println("10. Agent Polcy Sales Count");
			System.out.println("11. Hierarchy");
			System.out.println("12. Commission Generated For Policy");
			System.out.println("0. Exit: "); // Exit the menu.
			
			

			System.out.println("Enter the required option: ");
			choice = sc.nextInt();

			switch (choice) {

			case 0:
				System.out.println("Exiting!");
				break;
			case 1:
				System.out.println("Registering agent!");
				AgentDO obj = new AgentDO();
				RegisterationOperations.registerAgent(obj);
				System.out.println(obj);
				break;

			case 2:
				RegisterationOperations.edit();
				break;
			case 3:
				 System.out.println("Searching agent!");
				try {
					RegisterationOperations.search();
				} catch (NoSuchRecordFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
			case 4:
				// System.out.println("Deleting agent!");
				RegisterationOperations.delete();
				break;
			case 5:
				// System.out.println("Downloading agent!");
				RegisterationOperations.download();
				break;
			case 6:
				System.out.println("BUYING POLICY!");
				PolicyOperations.buyPolicy();
				break;
			case 7:
				System.out.println("PAYING PREMIUM!");
				PolicyOperations.payPremium();
//				System.out.println(commData);
				break;
			case 8:
				System.out.println("DISPLAYING COMMISSIONS!");
				//it will ask agent sequence
				PolicyOperations.displayCommission();
				break;
				
			case 9:
				System.out.println("Agent Client Summary:");
				Agent_client.printAgentSalesDetails();
				Agent_client.agentClient();
				break;
				
			case 10:
				System.out.println("Policy Sales Count:");
				Agent_Sales_Count.getPolicyCount();
				break;
				
			case 11:
				
		        Agent_hierarchy.findAgentsUnderManager();
				break;
				
			case 12:
				sc = new Scanner(System.in);
				System.out.println("Enter PolicySeq To Show Commission:");
				String policySeq = sc.nextLine();
				comission_Generated.getCommissionByPolicy(policySeq);
				
				/*System.out.println("Enter Start Date dd/MM/yyyy:");
				String Start = sc.nextLine();
				System.out.println("Enter End Date dd/MM/yyyy:");
				String End = sc.nextLine();
				
				try{
					SimpleDateFormat sf = new SimpleDateFormat("dd/MM/yyyy");
					java.util.Date startDate = sf.parse(Start);
					System.out.println(startDate);
					java.util.Date endDate =  sf.parse(End);
					
					comission_Generated.commissionByDate(startDate,  endDate);
				}catch( ParseException e){
					System.out.println("Invalid Date Formet!!Please Type Again");
				}
				break;
			default:
				System.out.println("Invalid Option! Try again.");
				break;*/
			}

		} while (choice != 0);
	}

}


