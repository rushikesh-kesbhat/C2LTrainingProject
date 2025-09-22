package com.c2lbiz.util;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

import org.joda.time.LocalDate;

import com.c2lbiz.dataobjects.AgentDO;
import com.c2lbiz.dataobjects.BasePolicyDO;
import com.c2lbiz.dataobjects.CommTransactionDO;
import com.c2lbiz.dataobjects.DataSource;
import com.c2lbiz.dataobjects.TermHealthInsuranceDO;
import com.c2lbiz.dataobjects.TermInsuranceDO;
import com.c2lbiz.operations.AgentOperations;

public class PremiumUtil {
	
	public static String getPartySeqfromConsole() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Party Sequence from the registered users: ");
		for (Map.Entry<String, String> var : DataSource.partyData.entrySet()) {
			System.out.println(var.getKey() + "." + var.getValue());
		}

		String partySeq = sc.next();
		return partySeq;
	}
	
	public static Boolean validatePartySeq(String partSeq) {
		boolean validChoice = false;
		for (Map.Entry<String, String> var : DataSource.partyData.entrySet()) {
			if (partSeq.equals(var.getKey())) {
				validChoice = true;
		}
	}
		return validChoice;
	}
	
	public static String getPolicyByPartySeq(String partySeq) {
		
		Scanner sc = new Scanner(System.in);
		int termInsurance = 0;
		int termHealthInsurance = 0;


		while (true) {
		    termInsurance = 0;
		    termHealthInsurance = 0;

		    Set<String> validPolicySeqs = new HashSet<String>();
		    
		    System.out.println("Enter policySeq to select: ");
		    for (Entry<String, LinkedHashMap<String, BasePolicyDO>> var : AgentOperations.AgentSales.entrySet()) {
		        LinkedHashMap<String, BasePolicyDO> policyMap = var.getValue();

		        for (Entry<String, BasePolicyDO> innerEntry : policyMap.entrySet()) {
		            BasePolicyDO policy = innerEntry.getValue();

		            if (policy instanceof TermInsuranceDO) {
		                System.out.println(((TermInsuranceDO) policy).getPolicySeq()+". Term Insurance");
		                termInsurance++;
		                validPolicySeqs.add(((TermInsuranceDO) policy).getPolicySeq());
		            }

		            if (policy instanceof TermHealthInsuranceDO) {
		                System.out.println(((TermHealthInsuranceDO) policy).getPolicySeq()+". Term Health Insurance");
		                termHealthInsurance++;
		                validPolicySeqs.add(((TermHealthInsuranceDO) policy).getPolicySeq());
		            }
		        }
		    }

	
		    String policySeq = sc.next();

		    if (validPolicySeqs.contains(policySeq)) {
		        System.out.println("Valid policy selected: " + policySeq);
		        return policySeq;
		    } else {
		        System.out.println(" Invalid policySeq. Please enter a valid one.");
		    }
		}
		
	}
	
	public static Integer getPayPremium() {
		System.out.println("Do you want to Pay Premium ?");
		System.out.println("1. Yes");
		System.out.println("2. No");
		
		Scanner sc = new Scanner(System.in);
		
		return sc.nextInt();
	}
	
	public static void getAgentAndHirerechyByPolicy(String policySeq) {
		
		String topRole = null;
		int maxValue = Integer.MIN_VALUE;

		for (Map.Entry<String, Integer> entry : DataSource.hierarchy.entrySet()) {
		    if (entry.getValue() > maxValue) {
		        maxValue = entry.getValue();
		        topRole = entry.getKey();
		    }
		}
		
		
        List<Map.Entry<String, Integer>> sortedHierarchy = new ArrayList<Map.Entry<String, Integer>>(DataSource.hierarchy.entrySet());

        Collections.sort(sortedHierarchy, new Comparator<Map.Entry<String, Integer>>() {
            public int compare(Map.Entry<String, Integer> e1, Map.Entry<String, Integer> e2) {
                return e2.getValue().compareTo(e1.getValue()); // descending order
            }
        });

        
        List<Double> sortedIncentives = new ArrayList<Double>();
        for (int i = 1; i <= DataSource.Incentive.size(); i++) {
            sortedIncentives.add(DataSource.Incentive.get(i));
        }
        Collections.reverse(sortedIncentives);

        
        Map<String, Double> designationIncentive = new LinkedHashMap<String, Double>();
        for (int i = 0; i < sortedHierarchy.size(); i++) {
            String role = sortedHierarchy.get(i).getKey();
            Double inc = sortedIncentives.get(i);
            designationIncentive.put(role, inc);
        }

//        // Output
//        for (Map.Entry<String, Double> entry : designationIncentive.entrySet()) {
//            System.out.println(entry.getKey() + " => " + entry.getValue());
//        }
	        
		for (Entry<String, LinkedHashMap<String, BasePolicyDO>> var : AgentOperations.AgentSales.entrySet()) {
		    LinkedHashMap<String, BasePolicyDO> policyMap = var.getValue();

	        for (Entry<String, BasePolicyDO> innerEntry : policyMap.entrySet()) {
	        	if(innerEntry.getKey().equals(policySeq)) {
	        		
	        		List<String> result = new ArrayList<String>();
	        		
	        		for(Entry<String, Object> agent: AgentOperations.AgentData.entrySet()) {
	        			if(innerEntry.getValue().getAgentSeq().equals(agent.getKey())) {
	        				AgentDO agentEntry=(AgentDO)agent.getValue();
	        				getManagerChain(agentEntry.getAgentSeq(),result);
	        				
	        			}
	        		}
	
	        		commisionDestributionToAgent(innerEntry.getValue(),result,designationIncentive);
	        	
	        	}
	        }
		}
		
	}
	public static boolean premiumPayment(BasePolicyDO basePolicyDO) {
		
		boolean isPremiumPending= true;
		for(Entry<String, ArrayList<CommTransactionDO>> transactionList:AgentOperations.commData.entrySet()) {
			for(CommTransactionDO txn : transactionList.getValue()) {
				
				if(basePolicyDO instanceof TermInsuranceDO) {
					if(txn.getPolicySeq().equals(((TermInsuranceDO)   basePolicyDO).getPolicySeq())) {
						Date currentDate = new Date();
						Date commissionDate = txn.getDateTime(); 
						java.time.LocalDate commissionLocalDate = commissionDate.toInstant()
						        .atZone(ZoneId.systemDefault())
						        .toLocalDate();

						// Get current date as LocalDate
						java.time.LocalDate currentLocalDate = currentDate.toInstant()
						        .atZone(ZoneId.systemDefault())
						        .toLocalDate();

						switch (basePolicyDO.getPaymentFrequency()) {
					    case "Monthly":
					        java.time.LocalDate oneMonthAfterCommission = commissionLocalDate.plusMonths(1);
					        isPremiumPending = currentLocalDate.isAfter(oneMonthAfterCommission);
					        break;

					    case "Quarterly":
					        java.time.LocalDate threeMonthsAfterCommission = commissionLocalDate.plusMonths(3);
					        isPremiumPending = currentLocalDate.isAfter(threeMonthsAfterCommission);
					        break;

					    case "Semi-Annually":
					        java.time.LocalDate sixMonthsAfterCommission = commissionLocalDate.plusMonths(6);
					        isPremiumPending = currentLocalDate.isAfter(sixMonthsAfterCommission);
					        break;

					    case "Yearly":
					        java.time.LocalDate twelveMonthsAfterCommission = commissionLocalDate.plusMonths(12);
					        isPremiumPending = currentLocalDate.isAfter(twelveMonthsAfterCommission);
					        break;

					    default:
					        isPremiumPending = false;
					        break;
				    }
						
					}
				}
				if(basePolicyDO instanceof TermHealthInsuranceDO) {
					if(txn.getPolicySeq().equals(((TermHealthInsuranceDO) basePolicyDO).getPolicySeq())) {
						Date currentDate = new Date();
						Date commissionDate = txn.getDateTime(); 
						java.time.LocalDate commissionLocalDate = commissionDate.toInstant()
						        .atZone(ZoneId.systemDefault())
						        .toLocalDate();

						// Get current date as LocalDate
						java.time.LocalDate currentLocalDate = currentDate.toInstant()
						        .atZone(ZoneId.systemDefault())
						        .toLocalDate();

						switch (basePolicyDO.getPaymentFrequency()) {
					    case "Monthly":
					        java.time.LocalDate oneMonthAfterCommission = commissionLocalDate.plusMonths(1);
					        isPremiumPending = currentLocalDate.isAfter(oneMonthAfterCommission);
					        break;

					    case "Quarterly":
					        java.time.LocalDate threeMonthsAfterCommission = commissionLocalDate.plusMonths(3);
					        isPremiumPending = currentLocalDate.isAfter(threeMonthsAfterCommission);
					        break;

					    case "Semi-Annually":
					        java.time.LocalDate sixMonthsAfterCommission = commissionLocalDate.plusMonths(6);
					        isPremiumPending = currentLocalDate.isAfter(sixMonthsAfterCommission);
					        break;

					    case "Yearly":
					        java.time.LocalDate twelveMonthsAfterCommission = commissionLocalDate.plusMonths(12);
					        isPremiumPending = currentLocalDate.isAfter(twelveMonthsAfterCommission);
					        break;

					    default:
					        isPremiumPending = false;
					        break;
				    }
						
					}
				}
			}
		}
		return isPremiumPending;
			
	}
	
	public static void commisionDestributionToAgent(BasePolicyDO basePolicyDO,List<String> agentList, Map<String, Double> designationIncentive) {
		
		for(String agentseq: agentList) {
			AgentDO agent= (AgentDO) AgentOperations.AgentData.get(agentseq);
			double incentive = designationIncentive.get(agent.getDesignationCd());
			
			CommTransactionDO transaction = new CommTransactionDO();
			ArrayList<CommTransactionDO> transactionList = AgentOperations.commData.get(agentseq);
			if (transactionList == null) {
			    transactionList = new ArrayList<CommTransactionDO>();
			    AgentOperations.commData.put(agentseq, transactionList);
			}
			
			transaction.setDateTime(new java.util.Date());
			
			if(basePolicyDO instanceof TermInsuranceDO) {
				transaction.setPolicySeq(((TermInsuranceDO) basePolicyDO).getPolicySeq());
				transaction.setCommissionAmount(incentive* ((TermInsuranceDO) basePolicyDO).getPremiumAmt());
				
			}
			if(basePolicyDO instanceof TermHealthInsuranceDO) {
				transaction.setPolicySeq(((TermHealthInsuranceDO) basePolicyDO).getPolicySeq());
				transaction.setCommissionAmount(incentive* ((TermHealthInsuranceDO) basePolicyDO).getPremiumAmt());
				
			}
			transactionList.add(transaction);
		}
	}
	
	public static void getManagerChain(String agentId, List<String> result) {
	    AgentDO agent = null;

	    // Find the AgentDO for the given agentId
	    for (Map.Entry<String, Object> entry : AgentOperations.AgentData.entrySet()) {
	        AgentDO a = (AgentDO) entry.getValue();
	        if (a.getAgentSeq().equals(agentId)) {
	            agent = a;
	            break;
	        }
	    }

	    if (agent == null) {
	        return;
	    }

	    if (!result.contains(agentId)) {
	        result.add(agentId);
	    }

	    String managerId = agent.getReportsTo();

	    if (managerId != null) {
	        getManagerChain(managerId, result);
	    }
	}
	
	public static void displayAgentCommision() {
		  double overallTotal = 0.0;

		    for (Map.Entry<String, ArrayList<CommTransactionDO>> entry : AgentOperations.commData.entrySet()) {
		        String agentName = ((AgentDO) AgentOperations.AgentData.get(entry.getKey())).getAgentName1()+" "+ ((AgentDO) AgentOperations.AgentData.get(entry.getKey())).getAgentLastName1() ;
		        ArrayList<CommTransactionDO> transactions = entry.getValue();

		        System.out.println("-------------------------------------------------");
		        System.out.println("Agent ID: " + agentName);
		        System.out.println("Transactions:");

		        double agentTotal = 0.0;

		        for (CommTransactionDO txn : transactions) {
		            System.out.println("  " + txn.toString());
		            agentTotal += txn.getCommissionAmount();
		        }

		        System.out.println("Total Commission for Agent " + agentName + ": " + agentTotal);
		        overallTotal += agentTotal;
		    }

		    System.out.println("=================================================");
		    System.out.println("Overall Total Commission Across All Agents: " + overallTotal);
		    System.out.println("=================================================");
		
	}
	
}
