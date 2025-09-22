package com.c2lbiz.operations;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

import com.c2lbiz.dataobjects.BasePolicyDO;
import com.c2lbiz.dataobjects.TermHealthInsuranceDO;
import com.c2lbiz.dataobjects.TermInsuranceDO;

public class Agent_Sales_Count {
			
			public static void getPolicyCount(){
				Scanner sc = new Scanner(System.in);
				System.out.println("Enter AgenrSeq:");
				String agentSeq = sc.nextLine();
				LinkedHashMap<String, BasePolicyDO> policys = AgentOperations.AgentSales.get(agentSeq);
				if(policys == null){
					System.out.println("No Policys Found For AgentSeq:"+ agentSeq);
					return;
					} 
				else{
					System.out.println("Policy Present");
				}
				int terminsurcance = 0;
				int termHealthinsurcance = 0;
				for( BasePolicyDO policy: policys.values()){
					if(policy instanceof TermInsuranceDO){
						terminsurcance++;
					}
					else if(policy instanceof TermHealthInsuranceDO){
						termHealthinsurcance++;
					}
					
				}
				System.out.println("Total Policys Sold for TermInsurance:"+ terminsurcance);
				System.out.println("Total Policys Sold for TermHealthInsurance:"+ termHealthinsurcance);
			}
}
