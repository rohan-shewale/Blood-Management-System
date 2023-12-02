package com.blood_bank.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.blood_bank.domain.BloodDonor;
import com.blood_bank.domain.BloodPack;
import com.blood_bank.domain.BloodReceiver;
import com.blood_bank.utils.BloodBankSystem;

// This is the Blood Bank Class where the main working of the application starts using main() method.

public class BloodBank {
	private static Scanner sc = new Scanner(System.in);

	public static List<BloodDonor> donorRecord(List<BloodDonor> bd) {
		bd.add(new BloodDonor("BRUCE", "123456789", "A", 350, 45));
		bd.add(new BloodDonor("WAYNE", "789456123", "B", 300, 20));
		bd.add(new BloodDonor("TONY", "7418529630", "A+", 250, 33));
		bd.add(new BloodDonor("STARK", "014025265", "B+", 200, 22));
		bd.add(new BloodDonor("MARK", "9652745200", "O+", 100, 28));
		bd.add(new BloodDonor("JARVIS", "7415215340", "O-", 150, 26));
		return bd;
	}

	public static List<BloodReceiver> receiverRecord(List<BloodReceiver> br) {
		br.add(new BloodReceiver("JOHN", "O+","7410852096", 42));
		br.add(new BloodReceiver("WICK", "B+","7418520225", 35));
		br.add(new BloodReceiver("ETHAN", "A+","1472583690", 15));
		br.add(new BloodReceiver("HUNT", "O-","9638527410", 23));
		return br;
	}

	public static BloodBankMenu menu() {
		System.out.println("********************************************************");
		System.out.println("0.Exit");
		System.out.println("1.Add Blood Donor");
		System.out.println("2.Add Blood Receiver");
		System.out.println("3.Match blood group to get blood donor");
		System.out.println("4.Remove Blood Donor");
		System.out.println("5.Remove Blood Receiver");
		System.out.println("6.Add Blood pack");
		System.out.println("7.Remove Blood pack");
		System.out.println("8.Display Blood pack");
		System.out.println("9.Display All the details of Blood Donor");
		System.out.println("10.Display All the details of Blood Receiver");
		System.out.print("Enter the choice	:	");
		return BloodBankMenu.values()[sc.nextInt()];
	}

	public static void main(String[] args) {

		System.out.println("********************************************************");
		System.out.println("	    WELCOME TO CDAC BLOOD BANK");
		System.out.println("********************************************************");
		System.out.println();
		System.out.print("	  USERNAME	:	");
		String username = sc.nextLine();
		System.out.println();
		System.out.print("	  PASSWORD	:	");
		String password = sc.nextLine();
		System.out.println();
		System.out.println();
		if (username.equals("CDAC BLOOD BANK") && password.equals("CDAC@123")) {
			BloodBankMenu choice;
			String[] name = new String[1];
			List<BloodDonor> bd = new ArrayList<>();
			List<BloodReceiver> br = new ArrayList<>();
			List<BloodPack> bp = new ArrayList<>();
			BloodPack.getgroup(bp);
			BloodBank.donorRecord(bd);
			BloodBank.receiverRecord(br);
			while ((choice = BloodBank.menu()) != BloodBankMenu.EXIT) {
				switch (choice) {
				case ADD_DONOR:
					BloodBankSystem bbs1 = new BloodBankSystem();
					bbs1.getBloodDonor(bd);
					break;
				case ADD_RECEIVER:
					BloodBankSystem bbs2 = new BloodBankSystem();
					bbs2.getBloodReceiver(br);
					break;
				case MATCH:
					BloodBankSystem bbs3 = new BloodBankSystem();
					bbs3.match(bd, br);
					break;
				case REMOVE_DONOR:
					BloodBankSystem bbs4 = new BloodBankSystem();
					bbs4.removeDonor(bd);
					break;
				case REMOVE_RECEIVER:
					BloodBankSystem bbs5 = new BloodBankSystem();
					bbs5.removeRecevier(br);
					break;
				case ADD_PACK:
					BloodBankSystem bbs6 = new BloodBankSystem();
					bbs6.addBloodPack(bd, bp);
					break;
				case REMOVE_PACK:
					BloodBankSystem bbs7 = new BloodBankSystem();
					bbs7.removeBlooodPack(br, bp);
					break;
				case DISPLAY_PACK:
					BloodPack.printBloodPack(bp);
					break;
				case DISPLAY_DONOR:
					BloodBankSystem bbs8 = new BloodBankSystem();
					bbs8.printdonor(bd);
					break;
				case DISPLAY_RECEIVER:
					BloodBankSystem bbs9 = new BloodBankSystem();
					bbs9.printReceiver(br);
					break;
				}
			}
		} else {
			System.out.println("	  INVALID USERNAME AND PASSWORD			");
		}
	}

}
