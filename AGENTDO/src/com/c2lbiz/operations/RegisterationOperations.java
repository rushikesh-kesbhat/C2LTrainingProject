package com.c2lbiz.operations;

import java.io.File;
import java.nio.channels.Pipe.SourceChannel;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.regex.Pattern;

import com.c2lbiz.dataobjects.AgentAddressDO;
import com.c2lbiz.dataobjects.AgentContactDO;
import com.c2lbiz.dataobjects.DataSource;
import com.c2lbiz.dataobjects.FutureDateException;
import com.c2lbiz.dataobjects.NoSuchRecordFoundException;
import com.c2lbiz.dataobjects.SingletonSequenceGenerator;
import com.c2lbiz.dataobjects.FileUtil;

import com.c2lbiz.dataobjects.AgentDO;

@SuppressWarnings("unused")
public class RegisterationOperations {
	public static void registerAgent(AgentDO newAgent) {
		Scanner sc = new Scanner(System.in);

		newAgent.setAgentSeq(String.valueOf(SingletonSequenceGenerator
				.getInstance().agentSeq++));

		String title = null;
		while (true) {
			int titleChoice;
			System.out.println("Enter title of your choice: " + "1. Mr. "
					+ "2. Mrs. " + "3. Miss. ");
			titleChoice = sc.nextInt();
			if (titleChoice == 1) {
				title = "Mr.";
			} else if (titleChoice == 2) {
				title = "Mrs.";
			} else if (titleChoice == 3) {
				title = "Miss.";
			} else {
				System.out.println("Enter a valid option!");
				continue;
			}
			newAgent.setTitle(title);
			break;
		}
		String firstname;
		while (true) {
			System.out.println("Enter First Name: ");
			newAgent.setAgentName1(InputValidator.validateInput(sc.next()));
			break;
		}
		String lastname;

		while (true) {
			System.out.println("Enter Last Name: ");
			newAgent.setAgentLastName1(InputValidator.validateInput(sc.next()));
			break;
		}
		
		
		while (true) {
			String licenseDate = null;
			Date licenseIssueDate;
			
			try{
				while(true){
					licenseIssueDate = returnDate(licenseDate);
					if(validateDate(licenseIssueDate)){
						newAgent.setLicenseIssueDate(licenseIssueDate);
						break;
					}
				}
			}
			catch(FutureDateException e){
				System.out.println(e.getMessage());
				continue;
			}
			break;
		}

		String gender = null;
		int genderChoice;
		while (true) {
			System.out.println("Choose your gender: " + "1. Male "
					+ "2. Female");
			genderChoice = sc.nextInt();
			if (genderChoice == 1) {
				gender = "Male";
			} else if (genderChoice == 2) {
				gender = "Female";
			} else {
				System.out.println("Invalid option.");
			}
			newAgent.setGenderCd(gender);
			System.out.println(newAgent.getGenderCd());
			break;
		}

		int validityPeriod = 0;
		while (true) {
			System.out.println("Enter validity period (digits only): ");
			String input = sc.next();
			if (input.matches("\\d+")) { // Check if input consists of digits
											// only
				validityPeriod = Integer.parseInt(input); // Convert to integer
				newAgent.setValidityPeriod(validityPeriod);
				break;
			} else {
				System.out
						.println("Invalid input! Please enter a numeric value.");
				continue;
			}
			
		}
//		if(!checkValidity(newAgent)){
//			System.out.println("CANT PROCEED WITH REGISTRATION AS YOUR LICENSE HAS EXPIRED :(");
//			return;
//		}
		String channelCd = null;
		while (true) {
			boolean channelSuccess = false;
			int channelChoice;
			System.out.println("Enter Channel: ");
			int i = 1;
			for (String str : DataSource.channelCd) {
				System.out.println(i + "." + str);
				i++;
			}
			channelChoice = sc.nextInt();
			i = 1;
			for (String str : DataSource.channelCd) {
				if (i == channelChoice) {
					newAgent.setChannelCd(str);
					channelSuccess = true;
					break;
				} else {
					i++;
				}
			}
			if (channelSuccess) {
				break;
			} else {
				System.out.println("INVALID! TRY AGAIN.");
				continue;
			}
		}
		String designationCd;
		String designationTemp = null;
		while (true) {
			int designationChoice;
			boolean desnSuccess = false;
			int i = 1;
			System.out.println("Enter your designation out of the following: ");
			for (Map.Entry<String, Integer> var : DataSource.hierarchy
					.entrySet()) {
				System.out.println(i + "." + var.getKey());
				i++;
			}
			designationChoice = sc.nextInt();
			i = 1;
			for (Map.Entry<String, Integer> var : DataSource.hierarchy
					.entrySet()) {
				if (i == designationChoice) {
					designationTemp = var.getKey();
					newAgent.setDesignationCd(var.getKey());
					desnSuccess = true;
					break;
				} else {
					i++;
				}

			}

			if (desnSuccess) {
				break;
			} else {
				System.out.println("Wrong choice of designation...try again");
				continue;
			}

		}

		if (!designationTemp.equals("DIRECTOR")) {
			System.out.println("Choose reporting authority:");
			int designationValue = DataSource.hierarchy.get(newAgent
					.getDesignationCd());

			for (Map.Entry<String, Integer> data : DataSource.hierarchy
					.entrySet()) {
				if (data.getValue() > designationValue) {
					System.out.println(data.getKey());
				}
			}

			System.out.println("Enter choice for the person you report to: ");

			int i = 1;
			for (Map.Entry<String, Object> var : AgentOperations.AgentData
					.entrySet()) {
				if (var.getValue() instanceof AgentDO) {
					AgentDO tempAgent = (AgentDO) var.getValue();
					if (DataSource.hierarchy.get(tempAgent.getDesignationCd()) > DataSource.hierarchy
							.get(newAgent.getDesignationCd())) {
						System.out.println(i + " . "
								+ tempAgent.getAgentName1());
						i++;
					}
				}
			}
			int reportingChoice = 0;
			reportingChoice = sc.nextInt();
			i = 1;
			String tempSeq = null;
			for (Map.Entry<String, Object> var : AgentOperations.AgentData
					.entrySet()) {
				if (var.getValue() instanceof AgentDO) {
					AgentDO tempAgent = (AgentDO) var.getValue();
					if (DataSource.hierarchy.get(tempAgent.getDesignationCd()) > DataSource.hierarchy
							.get(newAgent.getDesignationCd())) {
						if (i == reportingChoice) {
							tempSeq = tempAgent.getAgentSeq();
						} else {
							i++;
						}
					}
				}
			}

			String reportsTo = tempSeq;
			newAgent.setReportsTo(reportsTo);

		} else {
			System.out
					.println("YOU ARE THE DIRECTOR, YOU DONT REPORT TO ANYONE.");
		}

		addAddress(newAgent);
		addContact(newAgent);
		AgentOperations.AgentData.put(newAgent.getAgentSeq(), newAgent); // ADDING
																			// DATA
																			// TO
																			// THE
																			// LHM.
		System.out.println(newAgent);

	}

	public static void addAddress(AgentDO agent) {
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
			while (true) {

				System.out.println("Do you want to add a new address?"
						+ "Press 1 for Yes. " + "Press 2 for No. ");
				choice = sc.nextInt();
				if (choice == 2) {
					return;
				}
				if (choice != 2 && choice != 1) {
					System.out.println("Enter a valid option!");
					continue;
				}
				AgentAddressDO agentAddressDO = new AgentAddressDO();
				agentAddressDO
						.setAddressSeq((String
								.valueOf(SingletonSequenceGenerator
										.getInstance().addressSeq++)));

				while (true) {
					String addressType;
					System.out
							.println("Enter Address Type out of the following: "
									+ "1.Residential " + "2.Office ");
					int addressChoice = sc.nextInt();
					if (addressChoice == 1) {
						addressType = "Residential";
						agentAddressDO.setAddressType(addressType);
						break;
					} else if (addressChoice == 2) {
						addressType = "Office";
						agentAddressDO.setAddressType(addressType);
						break;
					} else {
						System.out.println("Enter a valid option!");
						continue;
					}

				}
				int pincode;
				while (true) {
					System.out.println("Enter pincode: ");
					String input = sc.next();
					if (input.matches("\\d{6}")) {
						pincode = Integer.parseInt(input);
						agentAddressDO.setPinCode(pincode);
						break;
					} else {
						System.out
								.println("Invalid Input! Please enter digits only.");
						continue;
					}
				}

				String countryCd = null;
				String CountryChoice = null;
				while (true) {
					int i = 1;
					int countryChoiceNum;

					System.out.println("Enter country out of the following: ");
					for (String str : DataSource.CountryStateMap.keySet()) {
						System.out.print("Press " + i + " for ");
						System.out.print(str);
						i++;
					}
					countryChoiceNum = sc.nextInt();
					i = 1;
					for (String currCountry : DataSource.CountryStateMap
							.keySet()) {
						if (i == countryChoiceNum) {
							CountryChoice = currCountry;
							agentAddressDO.setCountryCd(CountryChoice);

							ArrayList<String> stateList = DataSource.CountryStateMap
									.get(CountryChoice);
							System.out
									.println("Enter a state out of the following: ");
							int j = 1;
							for (String CurrState : stateList) {
								System.out.println(j + " : " + CurrState);
								j++;
							}
							String states;
							int stateChoice;
							while (true) {
								stateChoice = sc.nextInt();
								j = 1;
								for (String currState : stateList) {
									if (j == stateChoice) {
										states = currState;
										agentAddressDO.setStateCd(states);
										break;
									} else {
										j++;
									}
								}
								if (j > stateList.size()) {
									System.out.println("Enter valid option!");
									continue;
								}
								break;
							}
							break;

						} else {
							i++;
						}
					}
					if (i > DataSource.CountryStateMap.size()) {
						System.out.println("Enter valid option !");
						continue;
					}
					agent.getAddressesList().add(agentAddressDO);
					break;
				}

				String addressDetails;
				System.out.println("Enter address details: ");
				addressDetails = sc.next();
				agentAddressDO.setAddressDetails(addressDetails);

				String primaryAddress;
				int addressChoice;
				System.out
						.println("Do yout want to set this address as a primary address? "
								+ " 1. YES" + " 2. NO");
				addressChoice = sc.nextInt();
				if (addressChoice == 1) {
					agentAddressDO.setPrimaryAddress(addressDetails);
				}
			}

		} while (choice != 2);
	}

	public static void addContact(AgentDO agent) {
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
			while (true) {
				System.out.println("Do you want to add a new contact?"
						+ "Press 1 for Yes. " + "Press 2 for No. ");
				choice = sc.nextInt();
				if (choice == 2) {
					return;
				}
				if (choice != 1 && choice != 2) {
					System.out.println("Enter a valid option!");
					continue;
				}

				AgentContactDO agentContactDO = new AgentContactDO();
				agentContactDO
						.setContactSeq(String
								.valueOf(SingletonSequenceGenerator
										.getInstance().contactSeq++));

				while (true) {
					int contactChoice;
					System.out.println("Enter Contact Type: " + "1. MOBILE"
							+ "2. RESIDENTIAL" + "3. OFFICE");
					contactChoice = sc.nextInt();
					if (contactChoice == 1) {
						agentContactDO.setContactType("MOBILE");
						break;
					}
					if (contactChoice == 2) {
						agentContactDO.setContactType("RESIDENTIAL");
						break;
					}
					if (contactChoice == 3) {
						agentContactDO.setContactType("OFFICE");
						break;
					} else {
						System.out.println("Enter a valid option!");
						continue;
					}
				}
				String input;
				while (true) {
					System.out.println("Enter your contactNum: ");
					input = sc.next();
					agentContactDO.setContactNum(input);
					break;
				}
				agent.getContactsList().add(agentContactDO);
				break;
			}

		} while (choice != 2);
	}

	public static void search() throws NoSuchRecordFoundException {
		Scanner sc = new Scanner(System.in);
		System.out
				.println("Enter the agent sequence of the person you want to search: ");
		String agentSeq = sc.next();
		if(!AgentOperations.AgentData.containsKey(agentSeq)){
			NoSuchRecordFoundException ExceptionObject = new NoSuchRecordFoundException();
			System.out.println(ExceptionObject.getMessage());
		}
		else{
			System.out.println(AgentOperations.AgentData.get(agentSeq));
		}
		
	}

	public static void delete() {
		Scanner sc = new Scanner(System.in);
		System.out
				.println("Enter the agent sequence of the person you want to delete: ");
		String agentSeq = sc.next();

		AgentOperations.AgentData.remove(agentSeq);
	}

	public static void download() {
		Scanner sc = new Scanner(System.in);
		int downloadChoice;
		System.out.println("Do you want a copy of agent details?" + " 1. YES"
				+ " 2. NO");
		downloadChoice = sc.nextInt();
		if (downloadChoice == 2) {
			return;
		}
		System.out
				.println("Enter Agent Sequence of the agent's data you want to download: ");
		String agentSeq = sc.next();
		AgentDO agent = (AgentDO) AgentOperations.AgentData.get(agentSeq);
		StringBuilder agentDetails = new StringBuilder();
		agentDetails.append("Agent Details: \n ");
		agentDetails.append("1. Agent Sequence: " + agent.getAgentSeq()
				+ " \n ");
		agentDetails.append("2. First Name: " + agent.getAgentName1() + " \n ");
		agentDetails.append("3. Last Name: " + agent.getAgentLastName1()
				+ " \n ");
		agentDetails.append("4. Designation: " + agent.getDesignationCd()
				+ " \n ");
		agentDetails.append("5. Gender: " + agent.getGenderCd() + " \n ");
		agentDetails.append("6. LicenseIssueDate: "
				+ agent.getLicenseIssueDate() + " \n ");
		agentDetails.append("7. Validity Period: " + agent.getValidityPeriod()
				+ " \n ");
		agentDetails.append("8. ChannelCd: " + agent.getChannelCd() + " \n ");
		agentDetails.append("9. ReportsTo: " + agent.getReportsTo() + " \n ");

		agentDetails.append("ADDRESS DETAILS: " + " \n ");
		for (AgentAddressDO var : agent.getAddressesList()) {
			agentDetails.append("Address: " + var.getAddressDetails() + " \n ");
			agentDetails.append("Address Type: " + var.getAddressType()
					+ " \n ");
			agentDetails.append("CountryCD: " + var.getCountryCd() + " \n ");
			agentDetails.append("StateCD: " + var.getStateCd() + " \n ");
			agentDetails.append("Pincode: " + var.getPinCode() + " \n ");
		}

		agentDetails.append("CONTACT DETAILS: " + " \n ");
		for (AgentContactDO var : agent.getContactsList()) {
			agentDetails
					.append("ContactType: " + var.getContactType() + " \n ");
			agentDetails.append("ContactNum: " + var.getContactNum() + " \n ");
		}

		try {
			String dirPath = "D:\\0.Training\\java\\AGENT DETAILS";
			String fileName = "AgentDetails_" + agent.getAgentSeq() + "_"
					+ ".txt";
			FileUtil.createFile(dirPath + File.separator, fileName,
					agentDetails.toString());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void edit() {
		Scanner sc = new Scanner(System.in);
		String agentSeq;
		System.out
				.println("Enter the Agent Sequence of the person's data you want to edit: ");
		agentSeq = sc.next();
		AgentDO agent;

		boolean edit = true;

		while (edit) {
			if (AgentOperations.AgentData.containsKey(agentSeq)) {
				agent = (AgentDO) AgentOperations.AgentData.get(agentSeq);
			} else {
				System.out
						.println("The provided agent sequence is not available in the system.");
				return;
			}
			while (true) {
				int detailsChoice;
				System.out.println("Which details do you want to edit?");
				System.out.println("1. PERSONAL DETAILS");
				System.out.println("2. ADDRESS DETAILS");
				System.out.println("3. CONTACT DETAILS");
				detailsChoice = sc.nextInt();
				if (detailsChoice < 1 || detailsChoice > 3) {
					System.out.println("Enter a valid option!");
					continue;
				}
				if (detailsChoice == 1) {
					while (true) {
						int personalChoice;
						System.out
								.println("Which personal detail do you want to edit: ");
						System.out.println("1. FIRST NAME  \n"
								+ "2. LAST NAME \n" + "3. DESIGNATION \n"
								+ "4. LICENSE ISSUE DATE \n"
								+ "5. VALIDITY PERIOD \n" + "6. CHANNEL \n");
						personalChoice = sc.nextInt();
						if (personalChoice < 1 || personalChoice > 6) {
							System.out.println("Enter a valid option!");
							continue;
						}
						switch (personalChoice) {
						case 1:
							System.out.println("Enter new first name: ");
							agent.setAgentName1(sc.next());
							System.out
									.println("Agent's first name changed succesfully!");
							break;
						case 2:
							System.out.println("Enter new last name: ");
							agent.setAgentLastName1(sc.next());
							System.out
									.println("Agent's last name changed succesfully!");
							break;
						case 3:
							System.out.println("Enter new designation: ");
							int designationChoice;
							int i = 1;
							for (Map.Entry<String, Integer> var : DataSource.hierarchy
									.entrySet()) {
								System.out.println(i + "." + var.getKey());
								i++;
							}
							i = 1;
							designationChoice = sc.nextInt();
							if (designationChoice < 1
									|| designationChoice > DataSource.hierarchy
											.size()) {
								System.out.println("Enter a valid option!");
								continue;
							}
							for (Map.Entry<String, Integer> var : DataSource.hierarchy
									.entrySet()) {
								if (i == designationChoice) {
									agent.setDesignationCd(var.getKey());
									System.out
											.println(agent.getDesignationCd());
									System.out
											.println("Agent's Designation changed succesfully!");
									break;
								} else {
									i++;
								}
							}
							break;
						case 4:
//							System.out
//									.println("Enter new License Issue Date: ");
							String str = sc.next();
							agent.setLicenseIssueDate(returnDate(str));
							System.out
									.println("Agent's License Issue Date changed succesfully!");
							break;
						case 5:
							System.out.println("Enter new Validity Period: ");
							agent.setValidityPeriod(sc.nextInt());
							System.out
									.println("Agent's validity period changed succesfully!");
							break;
						case 6:
							System.out.println("Enter new channel");
							int channelChoice;
							int j = 1;
							for (String str1 : DataSource.channelCd) {
								System.out.println(j + "." + str1);
								j++;
							}
							j = 1;
							channelChoice = sc.nextInt();
							if (channelChoice < 1
									|| channelChoice > DataSource.channelCd
											.size()) {
								System.out.println("Enter a valid option!");
								continue;
							}
							for (String str1 : DataSource.channelCd) {
								if (j == channelChoice) {
									agent.setChannelCd(str1);
									System.out
											.println("Agent's Channel changed succesfully!");
									break;
								} else {
									j++;
								}
							}
							break;
						}
						break;
					}
				} else if (detailsChoice == 2) {
					while (true) {
						int addressChoice;
						System.out
								.println("Enter the respective address you want to make changes to: ");
						int i = 1;
						for (AgentAddressDO agentAddress : agent
								.getAddressesList()) {
							System.out.println(i + "--->"
									+ agentAddress.toString());
							i++;// UPDATE toString() METHOD IN PROPER FORMAT
								// LATER.
						}
						i = 1;
						addressChoice = sc.nextInt();
						// if(addressChoice<0 || addressChoice >
						// agent.getAddressesList().size()){
						// System.out.println("Enter a valid option!");
						// continue;
						// }c
						for (AgentAddressDO agentAddress : agent
								.getAddressesList()) {
							if (i == addressChoice) {
								editAddress(agentAddress);
							} else {
								i++;
							}
						}
						break;
					}
				}

				else if (detailsChoice == 3) {
					int contactChoice;
					int i = 1;
					System.out
							.println("Enter the respective contact you want to make changes to: ");
					for (AgentContactDO agentContact : agent.getContactsList()) {
						System.out.println(i + "." + agentContact.toString());
						i++;
					}
					contactChoice = sc.nextInt();
					i = 1;
					for (AgentContactDO agentContact : agent.getContactsList()) {
						if (i == contactChoice) {
							editContact(agentContact);
						} else {
							i++;
						}
					}
					break;
				} else {
					System.out.println("Invalid  option.");
					continue;
				}
				break;
			}
			edit = false;
		}
	}

	public static void editAddress(AgentAddressDO agentAddress) {
		Scanner sc = new Scanner(System.in);
		while (true) {
			int addressChoice;
			System.out
					.println("Which field from your address do you want to edit?");
			System.out.println("1. Country");
			System.out.println("2. State");
			System.out.println("3. Pincode");

			addressChoice = sc.nextInt();

			if (addressChoice == 1) {
				editCountry(agentAddress);
				System.out.println(agentAddress);
				break;
			} else if (addressChoice == 2) {
				editState(agentAddress);
				System.out.println(agentAddress);
				break;
			} else if (addressChoice == 3) {
				editPincode(agentAddress);
				System.out.println(agentAddress);
				break;
			} else {
				System.out.println("Enter a valid option!");
				continue;
			}
		}
	}

	public static void editCountry(AgentAddressDO agentAddress) {
		while (true) {
			Scanner sc = new Scanner(System.in);
			String countryKey = null;
			System.out.println("Enter new country: ");
			int i = 1;
			int countryChoice;
			for (String str : DataSource.CountryStateMap.keySet()) {
				System.out.println(i + "." + str);
				i++;
			}
			i = 1;
			countryChoice = sc.nextInt();
			if (countryChoice < 1
					|| countryChoice > DataSource.CountryStateMap.size()) {
				System.out
						.println("You have entered an invalid option! TRY AGAIN.");
				continue;
			}
			for (String str : DataSource.CountryStateMap.keySet()) {
				if (i == countryChoice) {
					countryKey = str;
					agentAddress.setCountryCd(str);
					i++;
				} else {
					i++;
				}
			}
			while (true) {
				System.out
						.println("Enter the new state from your respective new country: ");
				int stateChoice;
				int j = 1;
				for (Map.Entry<String, ArrayList<String>> var : DataSource.CountryStateMap
						.entrySet()) {
					if (var.getKey().equals(countryKey)) {
						for (String str : var.getValue()) {
							System.out.println(j + "." + str);
							j++;
						}
					}
				}
				j = 1;
				stateChoice = sc.nextInt();
				if (stateChoice < 1 || stateChoice > 4) {
					System.out.println("Enter a valid option! TRY AGAIN.");
					continue;
				}
				for (Map.Entry<String, ArrayList<String>> var : DataSource.CountryStateMap
						.entrySet()) {
					if (var.getKey().equals(countryKey)) {
						for (String str : var.getValue()) {
							if (j == stateChoice) {
								agentAddress.setStateCd(str);
								break;
							} else {
								j++;
							}
						}
					}
				}
				break;
			}
			while (true) {
				System.out.println("Enter new pincode: ");
				int newPincode;
				String input = sc.next();
				if (input.matches("\\d{6}")) {
					newPincode = Integer.parseInt(input);
					agentAddress.setPinCode(newPincode);
					break;
				} else {
					System.out
							.println("Invalid Input! Please enter digits only.");
					continue;
				}
			}
			break;
		}

	}

	public static void editState(AgentAddressDO agentAddress) {
		Scanner sc = new Scanner(System.in);
		String countryCode = agentAddress.getCountryCd();
		while (true) {
			System.out.println("Enter the new state of your choice: ");
			int i = 1;
			int stateChoice;
			for (Map.Entry<String, ArrayList<String>> var : DataSource.CountryStateMap
					.entrySet()) {
				if (var.getKey().equals(countryCode)) {
					for (String str : var.getValue()) {
						System.out.println(i + "." + str);
						i++;
					}
				}

			}
			i = 1;
			stateChoice = sc.nextInt();
			if (stateChoice < 0
					|| stateChoice > DataSource.CountryStateMap.values().size()) {
				System.out.println("Enter a valid option!");
				continue;
			}

			for (Map.Entry<String, ArrayList<String>> var : DataSource.CountryStateMap
					.entrySet()) {
				if (var.getKey().equals(countryCode)) {
					for (String str : var.getValue()) {
						if (i == stateChoice) {
							agentAddress.setStateCd(str);
							break;
						} else {
							i++;
						}
					}
				}

			}
			break;
		}
	}

	public static void editPincode(AgentAddressDO agentAddress) {
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println("Enter new pincode: ");
			int newPincode;
			String input = sc.next();
			if (input.matches("\\d{6}")) {
				newPincode = Integer.parseInt(input);
				agentAddress.setPinCode(newPincode);
				break;
			} else {
				System.out.println("Invalid Input! Please enter digits only.");
				continue;
			}
		}
	}

	public static void editContact(AgentContactDO agentContact) {
		Scanner sc = new Scanner(System.in);
		while (true) {
			int updateChoice;
			System.out.println("Enter the field you want to update:  \n"
					+ "1. Contact Type" + "2. Contact Number");
			updateChoice = sc.nextInt();
			if (updateChoice == 1) {
				while (true) {
					int contactTypeChoice;
					System.out
							.println("Select a new Contact Type from the following:  \n"
									+ "1. MOBILE \n "
									+ "2. RESIDENTIAL \n "
									+ "3. OFFICE \n ");
					contactTypeChoice = sc.nextInt();
					if (contactTypeChoice == 1) {
						agentContact.setContactType("MOBILE");
						break;
					} else if (contactTypeChoice == 2) {
						agentContact.setContactType("RESIDENTIAL");
						break;
					} else if (contactTypeChoice == 3) {
						agentContact.setContactType("OFFICE");
						break;
					} else {
						System.out.println("Enter a valid option! ");
						continue;
					}
				}
				break;
			} else if (updateChoice == 2) {
				while (true) {
					String input;
					System.out.println("Enter your new Contact Number: ");
					input = sc.next();
					agentContact.setContactNum(input);
					break;
				}
				break;
			} else {
				System.out.println("Enter a valid option gang!");
				continue;
			}
		}
	}

	public static boolean checkValidity(AgentDO agent) {
		Date issueDate = agent.getLicenseIssueDate();
		int validityPeriod = agent.getValidityPeriod();
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(issueDate);
		calendar.add(Calendar.YEAR, 5);
		Date expiryDate = calendar.getTime();

		long differenceMilliSeconds = (expiryDate.getTime() - issueDate
				.getTime());

		long differenceDays = differenceMilliSeconds / (1000 * 60 * 60 * 24);
		long differenceYears = differenceDays / 365;

		if (differenceDays < validityPeriod * differenceYears) {
			return true;
		}
		return false;
	}

	public static Date returnDate(String inputDate) {

		Scanner sc = new Scanner(System.in);
//		String inputDate = null;
		// Regex to match strictly dd/MM/yyyy format (01-31/01-12/0000-9999)
		while (true) {
			System.out.println("Enter your License Issue Date: ");
			inputDate = sc.next();

			String regex = "^([0-2][0-9]|3[01])/(0[1-9]|1[0-2])/\\d{4}$";
			Pattern pattern = Pattern.compile(regex);

			if (!pattern.matcher(inputDate).matches()) {
				System.out.println("Date must be in dd/MM/yyyy format.");
				continue;
			}

			SimpleDateFormat datePassed = new SimpleDateFormat("dd/MM/yyyy");
			datePassed.setLenient(false);
			try {
				return datePassed.parse(inputDate);
			} catch (Exception e) {
				System.out
						.println("Invalid date. Please ensure it is a real calendar date.");
				return null;
			}
		}
	}
	
	
	public static boolean validateDate(Date inputDate) throws FutureDateException{
		boolean dateValidation = false;
		Date today = new Date();
		if(!inputDate.after(today)){
			dateValidation = true;
		}
		else{
			throw new FutureDateException();
		}
		return dateValidation;
		
	}
	
	
}

