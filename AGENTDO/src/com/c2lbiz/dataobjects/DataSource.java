package com.c2lbiz.dataobjects;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
@SuppressWarnings("unused")
public class DataSource {
	
	public static ArrayList<String> statesIndia = new ArrayList<String>();
	public static ArrayList<String> statesUnitedStates = new ArrayList<String>();
	public static ArrayList<String> statesBrazil = new ArrayList<String>();
	
	public static LinkedHashMap<String,ArrayList<String>> CountryStateMap = new LinkedHashMap<String,ArrayList<String>>();
	public static HashMap<String,Integer> hierarchy = new HashMap<String,Integer>();
	public static ArrayList<String> channelCd = new ArrayList<String>();
	
	// POLICIES
	public static LinkedHashMap<String, String> TermDescription = new LinkedHashMap<String, String>();
	public static LinkedHashMap<String, String> TermHealthDescription = new LinkedHashMap<String, String>();
	public static ArrayList<String> CommTransDO = new ArrayList<String>();
	public static LinkedHashMap<String, String> partyData = new LinkedHashMap<String, String>();
	public static LinkedHashMap<String, ArrayList<String>> PolicyRiders = new LinkedHashMap<String, ArrayList<String>>();
	public static LinkedHashMap<Integer, Double> Incentive = new LinkedHashMap<Integer, Double>();
	

	static{
		statesIndia.add("Rajasthan");
		statesIndia.add("Maharashtra");
		statesIndia.add("Karnataka");
		statesIndia.add("Punjab");
		
		statesUnitedStates.add("Massachussets");
		statesUnitedStates.add("Brooklyn");
		statesUnitedStates.add("New York");
		statesUnitedStates.add("Texas");
		
		statesBrazil.add("Rio De Janeiro");
		statesBrazil.add("Rio Grande Do Norte");
		statesBrazil.add("Acre");
		statesBrazil.add("Alagoas");
		
		CountryStateMap.put("INDIA", statesIndia);
		CountryStateMap.put("USA", statesUnitedStates);
		CountryStateMap.put("BRAZIL", statesBrazil);
		
		hierarchy.put("DIRECTOR", 100);
		hierarchy.put("AGENT MANAGER", 70);
		hierarchy.put("AGENT", 30);
		
		channelCd.add("Agency");
		channelCd.add("Bancassurance");
		channelCd.add("Broker");
		
		TermDescription.put("Critical Illness Benefit Rider", "Description Critical Illness Benefit Rider");
		TermDescription.put("Accidental Death Benefit Rider", "Description Accidental Death Benefit Rider");
		TermDescription.put("Terminal Illness Benefit Rider", "Description Terminal Illness Benefit Rider");
		TermDescription.put("Permanent Disability Benefit Rider", "Description Permanent Disability Benefit Rider");
		
		TermHealthDescription.put("Critical Illness Rider", "CRITICALDESCRIPTION");
		TermHealthDescription.put("OPD Rider", "OPDDESCRIPTION");
		TermHealthDescription.put("Maternity Rider", "MATERNITYDESCRIPTION");
		TermHealthDescription.put("Room Rent Waiver", "ROOMRENTDESCRIPTION");
		TermHealthDescription.put("Personal Accident Rider", "PERSONALACCIDENTDESCRIPTION");
		TermHealthDescription.put("Global Cover Rider", "GLOBALDESCRIPTION");
		
		Incentive.put(1, 0.05);
		Incentive.put(2, 0.02);
		Incentive.put(3, 0.01);
		
		
		partyData.put("1","Bruce Wayne");
		partyData.put("2","Karl Kent");
		partyData.put("3","Tony Stark");
		

		
	}
	
	public static ArrayList<String> getStates(String countryName){
		return CountryStateMap.get(countryName);
	}
}
