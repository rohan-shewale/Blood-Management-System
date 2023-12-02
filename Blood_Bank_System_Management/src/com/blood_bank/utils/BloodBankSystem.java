package com.blood_bank.utils;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import com.blood_bank.domain.BloodDonor;
import com.blood_bank.domain.BloodPack;
import com.blood_bank.domain.BloodReceiver;

// This is the main class which does the all operation of this application.

public class BloodBankSystem {
	private static Scanner sc = new Scanner(System.in);

	public void getBloodDonor(List<BloodDonor> bd) {
		while (true) {
			sc.nextLine();
			System.out.print("ENTER THE NAME OF BLOOD DONOR	:	");
			String name = sc.nextLine();
			if (InputValidator.nameValidator(name)) {
				System.out.print("ENTER THE PHONE NUMBER OF DONOR	:	");
				String phone = sc.nextLine();
				if (!InputValidator.phoneValidator(phone)) {
					System.out.println("------ENTER THE VALID PHONE NUMBER-------");
				} else {
					System.out.print("ENTER THE BLOOD GROUP OF DONOR	:	");
					String group = sc.nextLine();
					if (!InputValidator.groupValidator(group)) {
						System.out.println("-------ENTER VALID BLOOD GROUP--------");
					} else {
						System.out.print("ENTER THE BLOOD QUANTITY OF DONOR	:	");
						int quantity = sc.nextInt();
						if (!InputValidator.quantityValidator(quantity)) {
							System.out.println("------ENTER THE VALID QUANTITY-------");
						} else {
							System.out.print("ENTER THE AGE OF DONOR	:	");
							int age = sc.nextInt();
							if (!InputValidator.ageValidator(age)) {
								System.out.println("------ENTER THE VALID AGE--------");
							} else {
								bd.add(new BloodDonor(name, phone, group, quantity, age));
								break;
							}
						}
					}
				}
			} else {
				System.out.println("#####....INVALID NAME FORMAT PLEASE ENTER AGAIN....#####");
			}
		}
	}

	public void getBloodReceiver(List<BloodReceiver> br) {
		while (true) {
			sc.nextLine();
			System.out.print("ENTER THE NAME OF BLOOD RECEIVER	:	");
			String name = sc.nextLine();
			if (InputValidator.nameValidator(name)) {
				System.out.print("ENTER THE BLOOD GROUP OF RECEIVER	:	");
				String group = sc.nextLine();
				if (!InputValidator.groupValidator(group)) {
					System.out.println("--------ENTER VALID BLOOD GROUP--------");
				} else {
					System.out.print("ENTER THE PHONE NUMBER OF RECEIVER	:	");
					String phone = sc.nextLine();
					if (!InputValidator.phoneValidator(phone)) {
						System.out.println("--------ENTER THE VALID PHONE NUMBER---------");
					} else {
						System.out.print("ENTER THE AGE OF RECEIVER	:	");
						int age = sc.nextInt();
						if (!InputValidator.ageValidator(age)) {
							System.out.println("--------ENTER THE VALID AGE---------");
						} else {
							BloodReceiver br1 = new BloodReceiver(name, group, phone, age);
							br.add(br1);
							break;
						}
					}
				}
			} else {
				System.out.println("#####....INVALID NAME FORMAT PLEASE ENTER AGAIN....#####");
			}
		}
	}

	public void removeDonor(List<BloodDonor> bd) {
		BloodDonor bd2 = new BloodDonor();
		sc.nextLine();
		System.out.print("ENTER THE DONOR NAME TO REMOVE	:	");
		String name = sc.nextLine();
		bd2.setName(name);
		if (bd.contains(bd2)) {
			bd.remove(bd2);
			System.out.println("####....DONOR REMOVED....####");
		} else
			System.out.println("####....DONOR NOT FOUND....####");
	}

	public void removeRecevier(List<BloodReceiver> br) {
		BloodReceiver br2 = new BloodReceiver();
		sc.nextLine();
		System.out.print("ENTER THE RECEIVER NAME TO REMOVE	:	");
		String name = sc.nextLine();
		br2.setName(name);
		if (br.contains(br2)) {
			br.remove(br2);
		}
		System.out.println("####....RECEIVER REMOVED....#####");
	}

	public void match(List<BloodDonor> bd, List<BloodReceiver> br) {
		BloodReceiver brs = null;
		BloodReceiver brs2 = new BloodReceiver();
		sc.nextLine();
		System.out.print("ENTER THE BLOOD GROUP NAME	:	");
		String group = sc.nextLine();
		brs2.setGroup(group);
		for (BloodDonor element : bd) {
			if (element.getGroup().equals(brs2.getGroup())) {
				System.out.println(element);
			}
		}

	}

	public void addBloodPack(List<BloodDonor> bd, List<BloodPack> bp) {
		BloodPack bp1 = null;
		BloodPack bp2 = new BloodPack();
		sc.nextLine();
		System.out.print("ENTER THE DONOR BLOOD GROUP	:	");
		String group = sc.nextLine();
		bp2.setGroup(group);
		if (bp.contains(bp2)) {
			bp1 = bp.get(bp.indexOf(bp2));
			bp1.setQuantity(bp1.getQuantity() + 1);
			System.out.println("####....BLOOD PACK ADDED....####");
		}
	}

	public void removeBlooodPack(List<BloodReceiver> br, List<BloodPack> bp) {
		BloodPack bp3 = null;
		BloodPack bp2 = new BloodPack();
		sc.nextLine();
		System.out.print("ENTER THE RECEIVER BLOOD GROUP TO REMOVE	:	");
		String group = sc.nextLine();
		bp2.setGroup(group);
		if (bp.contains(bp2)) {
			bp3 = bp.get(bp.indexOf(bp2));
			bp3.setQuantity(bp3.getQuantity() - 1);
			System.out.println("####....BLOOD PACK REMOVED....####");
		}
	}

	public void printdonor(List<BloodDonor> bd) {
		AgeComparatorDonor acd = new AgeComparatorDonor();
		bd.sort(acd);
		for (BloodDonor element : bd) {
			System.out.println(element);
		}
	}

	public void printReceiver(List<BloodReceiver> br) {
		AgeComparatorReceiver acr = new AgeComparatorReceiver();
		br.sort(acr);
		for (BloodReceiver element : br) {
			System.out.println(element);
		}
	}
}
