package com.c2lbiz.operations;

import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;

import com.c2lbiz.dataobjects.AgentDO;

public class Agent_hierarchy {

	    public static AgentDO getAgentBySeq(String agentSeq) {
	        return (AgentDO) AgentOperations.AgentData.get(agentSeq);
	    }


	    public static void findAgentsUnderManager() {
	    	
	      
	    }
	    
	    public static void printAgentDetails(AgentDO agent) {
	        System.out.println("Agent Name: " + agent.getAgentName1() + " " + agent.getAgentLastName1());
	        System.out.println("Designation: " + agent.getDesignationCd());
	        System.out.println("Reports To: " + (agent.getReportsTo() != null ? getAgentBySeq(agent.getReportsTo()).getAgentName1() : "None"));
	        System.out.println("------------");
	    }

	  
	}



		
