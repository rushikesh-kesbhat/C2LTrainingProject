package com.c2lbiz.operations;

import java.util.LinkedHashMap;
import java.util.Map;

import com.c2lbiz.dataobjects.AgentDO;
import com.c2lbiz.dataobjects.BasePolicyDO;

public class Agent_client {
	
		public static void agentClient(){
			for(Map.Entry<String, Object> var:AgentOperations.AgentData.entrySet()){
				if(var.getValue() instanceof AgentDO){
					AgentDO tempAgent = (AgentDO) var.getValue();
					System.out.println(tempAgent);
					
				}
			
			}
			
			
		}	
			
			public static void printAgentSalesDetails() {
				
			    for (Map.Entry<String, LinkedHashMap<String, BasePolicyDO>> agentEntry : 
			    	AgentOperations.AgentSales.entrySet()) {
			    	String agentId = agentEntry.getKey();
			  
			        LinkedHashMap<String, BasePolicyDO> policyMap = agentEntry.getValue();

			        System.out.println("Agent ID: " + agentId);

			        for (Map.Entry<String, BasePolicyDO> policyEntry : policyMap.entrySet()) {
			            String policyId = policyEntry.getKey();
			            BasePolicyDO policy = policyEntry.getValue();

			            System.out.println("\tPolicy Seq: " + policyId);
			            System.out.println("\tPolicy Details: " + policy.getPartyName()+""+ policy.getPartySeq());
			        }
			    }
			}


			
			


}