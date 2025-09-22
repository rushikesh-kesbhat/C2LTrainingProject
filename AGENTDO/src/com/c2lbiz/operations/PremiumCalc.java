package com.c2lbiz.operations;

public class PremiumCalc {
	public static double premiumCalTermIns(double sumAssured, double coverAmount, String paymentFrequency) {
	    double annualPremium = sumAssured * 0.0001 + coverAmount * 0.0002;
	    double finalPremium = 0.0;

	    switch (paymentFrequency) {
	        case "Monthly":
	            finalPremium = annualPremium / 12;
	            break;
	        case "Quarterly":
	            finalPremium = annualPremium / 4;
	            break;
	        case "Semi-Annually":
	            finalPremium = annualPremium / 2;
	            break;
	        case "Yearly":
	            finalPremium = annualPremium;
	            break;
	    }

	    return finalPremium;
	}

	
	public static double premiumCalTermHealthIns(double sumAssured, double coverAmount, String paymentFrequency) {
	    double annualPremium = sumAssured * 0.0001 * 1.25 + coverAmount * 0.0002;
	    double finalPremium = 0.0;

	    switch (paymentFrequency) {
	        case "Monthly":
	            finalPremium = annualPremium / 12;
	            break;
	        case "Quarterly":
	            finalPremium = annualPremium / 4;
	            break;
	        case "Semi-Annually":
	            finalPremium = annualPremium / 2;
	            break;
	        case "Yearly":
	            finalPremium = annualPremium;
	            break;
	    }

	    return finalPremium;
	}

	
	
}
