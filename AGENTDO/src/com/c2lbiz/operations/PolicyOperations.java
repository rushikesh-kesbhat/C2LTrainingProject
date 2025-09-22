package com.c2lbiz.operations;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import com.c2lbiz.dataobjects.AgentDO;
import com.c2lbiz.dataobjects.BasePolicyDO;
import com.c2lbiz.dataobjects.CommTransactionDO;
import com.c2lbiz.dataobjects.DataSource;
import com.c2lbiz.dataobjects.RiderDO;
import com.c2lbiz.dataobjects.SingletonSequenceGenerator;
import com.c2lbiz.dataobjects.TermHealthInsuranceDO;
import com.c2lbiz.dataobjects.TermInsuranceDO;
import com.c2lbiz.util.PremiumUtil;

@SuppressWarnings("unused")
public class PolicyOperations {

	public static void buyPolicy() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Party Sequence from the registered users: ");
		int count = 1;
		for (Map.Entry<String, String> var : DataSource.partyData.entrySet()) {
			System.out.println(var.getKey() + "." + var.getValue());
			count++;
		}

		String partySeq = sc.next();
		boolean validChoice = false;
		count = 1;
		for (Map.Entry<String, String> var : DataSource.partyData.entrySet()) {
			// System.out.println(count+":"+var.getKey()+"."+var.getValue());
			if (count == Integer.valueOf(partySeq)) {
				validChoice = true;
				break;
			}
			count++;
		}
		if (validChoice == false) {
			System.out.println("Invalid choice....exiting application ");
			return;
		}

		String agentSeq = "";
		while (true) {
			System.out.println("Please enter the Agent Sequence of the agent you want to buy policy from: ");
			int i = 1;
			int agentChoice;
			for (Map.Entry<String, Object> var : AgentOperations.AgentData.entrySet()) {
				if (var.getValue() instanceof AgentDO) {
					AgentDO tempAgent = (AgentDO) var.getValue();
					System.out.println(
							i + "." + tempAgent.getAgentName1() + "." + " Agent Sequnce = " + tempAgent.getAgentSeq());
					i++;
				}
			}
			i = 1;
			agentChoice = sc.nextInt();

			if (agentChoice < 1 || agentChoice > AgentOperations.AgentData.size()) {
				System.out.println("Enter a valid option! ");
				continue;
			}

			for (Map.Entry<String, Object> var : AgentOperations.AgentData.entrySet()) {
				if (var.getValue() instanceof AgentDO) {
					AgentDO tempAgent = (AgentDO) var.getValue();
					if (agentChoice == i) {
						agentSeq = tempAgent.getAgentSeq();
						break;
					} else {
						i++;
					}
				}
			}
			break;
		}

		while (true) {
			int policyChoice;
			System.out.println("Enter the type of policy you want to buy: \n" + "1. Term Insurance  \n"
					+ "2. Term Health Insurance \n");
			policyChoice = sc.nextInt();
			switch (policyChoice) {
			case 1:
				TermInsuranceDO termPolicy = new TermInsuranceDO();
				termPolicy.setPartyName(DataSource.partyData.get(partySeq));
				termPolicy.setAgentSeq(agentSeq);
				termPolicy.setPolicySeq(String.valueOf(SingletonSequenceGenerator.getInstance().policySeq++));
				termPolicy.setPartySeq(partySeq);
				System.out.println(termPolicy);

				while (true) {
					int sumChoice;
					System.out.println("Enter the sum assured value you want from the following: \n" + "1. 1 CRORE \n"
							+ "2. 5 CRORE \n" + "3. 10 CRORE \n ");

					sumChoice = sc.nextInt();
					if (sumChoice == 1) {
						termPolicy.setSumAssured(10000000.00);
					} else if (sumChoice == 2) {
						termPolicy.setSumAssured(50000000.00);
					} else if (sumChoice == 3) {
						termPolicy.setSumAssured(100000000.00);
					} else {
						System.out.println("Enter a valid option! ");
						continue;
					}
					
					break; // WHILE LOOP BREAK
				}
				while (true) {
				    int frequencyChoice;
				    System.out.println("Select your payment frequency from the options below:");
				    System.out.println("1. Monthly");
				    System.out.println("2. Quarterly");
				    System.out.println("3. Semi-Annually");
				    System.out.println("4. Yearly");

				    frequencyChoice = sc.nextInt();

				    if (frequencyChoice == 1) {
				        termPolicy.setPaymentFrequency("Monthly");
				    } else if (frequencyChoice == 2) {
				        termPolicy.setPaymentFrequency("Quarterly");
				    } else if (frequencyChoice == 3) {
				        termPolicy.setPaymentFrequency("Semi-Annually");
				    } else if (frequencyChoice == 4) {
				        termPolicy.setPaymentFrequency("Yearly");
				    } else {
				        System.out.println("❌ Invalid option. Please choose a valid payment frequency.");
				        continue;
				    }

				    System.out.println("✅ Payment frequency set successfully!");
				    break; // Exit the loop once a valid input is received
				}


				while (true) {
					boolean another = false;
					int riderChoice;
					String riderType = null;
					System.out.println("Do you want to avail riders with your policy? \n" + "1. YES \n" + "2. NO  \n");

					riderChoice = sc.nextInt();
					if (riderChoice == 1) {
						another = true;
						while (another) {
							while (true) {
								int availChoice;
								int i = 1;
								System.out.println("Enter the rider that you want to avail from the following: ");
								for (String var : DataSource.TermDescription.keySet()) {
									System.out.println(i + "." + var);
									i++;
								}
								i = 1;
								availChoice = sc.nextInt();
								if (availChoice < 1 || availChoice > DataSource.TermDescription.size()) {
									System.out.println("Enter a valid option!");
									continue;
								}

								for (String var : DataSource.TermDescription.keySet()) {
									RiderDO rider;
									if (i == availChoice) {
										rider = new RiderDO();
										rider.setRiderSeq(
												String.valueOf(SingletonSequenceGenerator.getInstance().riderSeq++));
										riderType = var;
										rider.setRiderName(var);
										termPolicy.getRiders().add(rider);
										double coverAmt = (0.02) * (termPolicy.getSumAssured());
										rider.setCoverAmount(coverAmt);
										rider.setRiderDescription(DataSource.TermDescription.get(riderType));
										termPolicy.setPremiumAmt(PremiumCalc
												.premiumCalTermIns(termPolicy.getSumAssured(), rider.getCoverAmount(),termPolicy.getPaymentFrequency()));
										break;
									} else {
										i++;
									}
								}

								int anotherOne;
								while (true) {
									System.out.println(
											"Do you want to add another rider?  \n" + "1. YES \n" + "2. NO \n");
									anotherOne = sc.nextInt();
									if (anotherOne == 1) {
										break;
									} else if (anotherOne == 2) {
										another = false;
										break;
									} else {
										System.out.println("Enter a valid option!");
										continue;
									}
								}

								break;
							}
						}
//								DataSource.partyData.put(termPolicy.getPartySeq(), termPolicy.getPartyName());
						AgentOperations.PolicySalesData.put(termPolicy.getPolicySeq(), termPolicy);
						AgentOperations.AgentSales.put(termPolicy.getAgentSeq(), AgentOperations.PolicySalesData);

						System.out.println(DataSource.partyData);
						System.out.println(AgentOperations.PolicySalesData);
						System.out.println(AgentOperations.AgentSales);
					} else if (riderChoice == 2) {
						System.out.println("You are not adding any riders.");
						break;
					}

					else {
						System.out.println("Enter a valid option!");
						continue;
					}
					
					
					LinkedHashMap<String, BasePolicyDO> agentPolicyMap1 = AgentOperations.AgentSales.get(agentSeq);
					if (agentPolicyMap1 == null) {
						agentPolicyMap1 = new LinkedHashMap<String, BasePolicyDO>();
					}
					agentPolicyMap1.put(termPolicy.getPolicySeq(), termPolicy);
					AgentOperations.AgentSales.put(agentSeq, agentPolicyMap1);
					break;
				}

				break; // SWITCH CASE BREAK
			case 2:
				TermHealthInsuranceDO termHealthPolicy = new TermHealthInsuranceDO();
				termHealthPolicy.setPartyName(DataSource.partyData.get(partySeq));
				termHealthPolicy.setAgentSeq(agentSeq);
				termHealthPolicy.setPartySeq(String.valueOf(SingletonSequenceGenerator.getInstance().partySeq++));
				termHealthPolicy.setPolicySeq(String.valueOf(SingletonSequenceGenerator.getInstance().policySeq++));
				while (true) {
					int sumChoice;
					System.out.println(
							"Enter the value of sum assured: \n" + "1. 1 CRORE \n" + "2. 2 CRORE \n" + "3. 5 CRORE \n");
					sumChoice = sc.nextInt();

					if (sumChoice == 1) {
						termHealthPolicy.setSumAssured(10000000.00);
					} else if (sumChoice == 2) {
						termHealthPolicy.setSumAssured(20000000.00);
					} else if (sumChoice == 3) {
						termHealthPolicy.setSumAssured(50000000.00);
					} else {
						System.out.println("Enter a valid option!");
						continue;
					}
					break; // WHILE LOOP BREAK
				}
				while (true) {
				    int frequencyChoice;
				    System.out.println("Select your payment frequency from the options below:");
				    System.out.println("1. Monthly");
				    System.out.println("2. Quarterly");
				    System.out.println("3. Semi-Annually");
				    System.out.println("4. Yearly");

				    frequencyChoice = sc.nextInt();

				    if (frequencyChoice == 1) {
				        termHealthPolicy.setPaymentFrequency("Monthly");
				    } else if (frequencyChoice == 2) {
				    	termHealthPolicy.setPaymentFrequency("Quarterly");
				    } else if (frequencyChoice == 3) {
				    	termHealthPolicy.setPaymentFrequency("Semi-Annually");
				    } else if (frequencyChoice == 4) {
				    	termHealthPolicy.setPaymentFrequency("Yearly");
				    } else {
				        System.out.println("❌ Invalid option. Please choose a valid payment frequency.");
				        continue;
				    }

				    System.out.println("✅ Payment frequency set successfully!");
				    break; // Exit the loop once a valid input is received
				}


				while (true) {
					boolean another = false;
					int riderChoice;
					String riderType = null;
					System.out.println("Do you want to avail riders with your policy? \n" + "1. YES \n" + "2. NO  \n");

					riderChoice = sc.nextInt();
					if (riderChoice == 1) {
						another = true;
						while (another) {
							while (true) {
								System.out.println("Enter the rider you want to avail from the following: ");
								int i = 1;
								int availChoice;
								for (String var : DataSource.TermHealthDescription.keySet()) {
									System.out.println(i + "." + var);
									i++;
								}
								i = 1;
								availChoice = sc.nextInt();
								if (availChoice < 1 || availChoice > DataSource.TermHealthDescription.size()) {
									System.out.println("Enter a valid option!");
									continue;
								}
								for (String var : DataSource.TermHealthDescription.keySet()) {
									RiderDO rider;
									if (i == availChoice) {
										rider = new RiderDO();
										rider.setRiderSeq(
												String.valueOf(SingletonSequenceGenerator.getInstance().riderSeq++));
										riderType = var;
										rider.setRiderName(var);
										termHealthPolicy.getRiders().add(rider);
										double coverAmt = (termHealthPolicy.getRiders().size()) * (0.02)
												* (termHealthPolicy.getSumAssured());
										rider.setCoverAmount(coverAmt);
										rider.setRiderDescription(DataSource.TermHealthDescription.get(riderType));
										termHealthPolicy.setHealthCover(0.05 * termHealthPolicy.getSumAssured());
										termHealthPolicy.setPremiumAmt(PremiumCalc.premiumCalTermHealthIns(
												termHealthPolicy.getSumAssured(), rider.getCoverAmount(), termHealthPolicy.getPaymentFrequency()));
										break;
									} else {
										i++;
									}
								}

								int anotherOne;
								while (true) {
									System.out.println(
											"Do you want to add another rider?  \n" + "1. YES \n" + "2. NO \n");
									anotherOne = sc.nextInt();
									if (anotherOne == 1) {
										break;
									} else if (anotherOne == 2) {
										another = false;
										break;
									} else {
										System.out.println("Enter a valid option!");
										continue;
									}

								}

								break;
							}
//									
						}
//							DataSource.partyData.put(termHealthPolicy.getPartySeq(), termHealthPolicy.getPartyName());
						AgentOperations.PolicySalesData.put(termHealthPolicy.getPolicySeq(), termHealthPolicy);
//							AgentOperations.AgentSales.put(termHealthPolicy.getAgentSeq(), AgentOperations.PolicySalesData);

						System.out.println(DataSource.partyData);
						System.out.println(AgentOperations.PolicySalesData);
						System.out.println(AgentOperations.AgentSales);
						System.out.println(termHealthPolicy.getPartySeq());
						break;
					}

					else if (riderChoice == 2) {
						System.out.println("You are not adding any riders!");
						break;
					}

					else {
						System.out.println("Enter a valid option! ");
						continue;
					}

				}
				LinkedHashMap<String, BasePolicyDO> agentPolicyMap1 = AgentOperations.AgentSales.get(agentSeq);
				if (agentPolicyMap1 == null) {
					agentPolicyMap1 = new LinkedHashMap<String, BasePolicyDO>();
				}
				agentPolicyMap1.put(termHealthPolicy.getPolicySeq(), termHealthPolicy);
				AgentOperations.AgentSales.put(agentSeq, agentPolicyMap1);
				break;

			default:
				System.out.println("Enter a valid option!");
				continue;
			}

			break; // OUTER MOST WHILE LOOP BREAK STATEMENT.
		}

	}

	public static void payPremium() {

		String partySeq = PremiumUtil.getPartySeqfromConsole();

		if (!PremiumUtil.validatePartySeq(partySeq)) {
			System.out.println("Invalid choice....exiting application ");
			return;
		}
		String policySeq=PremiumUtil.getPolicyByPartySeq(partySeq);
		int payPremium=PremiumUtil.getPayPremium();
		if(payPremium == 1) {
			if(PremiumUtil.premiumPayment(AgentOperations.PolicySalesData.get(policySeq))) {
			PremiumUtil.getAgentAndHirerechyByPolicy(policySeq);
			System.out.println("========================================");
			System.out.println("|                                      |");
			System.out.println("|      Premium Payment Successful!     |");
			System.out.println("|                                      |");
			System.out.println("========================================");

			return;
		}
			else {
				System.out.println("Premium is already paid — no pending dues.");
			}
		};
		if(payPremium==2) {
			return;
		}

	}

	public static void distributeCommission(String policySeq, String agentSeq) {
		
	}
	

	public static void displayCommission() {
		PremiumUtil.displayAgentCommision();
		return;
	}
}
