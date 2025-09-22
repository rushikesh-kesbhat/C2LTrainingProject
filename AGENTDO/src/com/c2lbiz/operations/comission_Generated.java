package com.c2lbiz.operations;


import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;


import com.c2lbiz.dataobjects.CommTransactionDO;

public class comission_Generated {
				
				
		public static void getCommissionByPolicy(String policySeq) {
		   
		}
		
		
		public static void commissionByDate(Date startDate, Date endDate){
			
			LinkedHashMap<String, ArrayList<CommTransactionDO>> commData = AgentOperations.commData;
			for(ArrayList<CommTransactionDO> transcations: commData.values()){
				
				for(CommTransactionDO comms: transcations){
					if(comms.getDateTime().after(startDate) || comms.getDateTime().before(endDate)){
					
						System.out.println("AgentSeq"+" "+ comms.getPolicySeq()+ "Commission"+" "+comms.getCommissionAmount()+"Date"+" "+comms.getDateTime());
						
					}
				}
			}
			
		}

}
