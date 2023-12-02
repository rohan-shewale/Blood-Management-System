package com.blood_bank.domain;

import java.util.List;
import java.util.Objects;

// This is the Blood Pack details class which stores the all the blood group and pack quantities.

public class BloodPack {
	String group;
	int quantity;

	public BloodPack() {

	}

	public BloodPack(String group, int quantity) {
		this.group = group;
		this.quantity = quantity;
	}

	public String getGroup() {
		return group;
	}

	public void setGroup(String group) {
		this.group = group;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public static List<BloodPack> getgroup(List<BloodPack> bp) {
		bp.add(new BloodPack("A", 2));
		bp.add(new BloodPack("B", 1));
		bp.add(new BloodPack("A+", 5));
		bp.add(new BloodPack("AB+", 5));
		bp.add(new BloodPack("B+", 3));
		bp.add(new BloodPack("O+", 2));
		bp.add(new BloodPack("O-", 8));
		return bp;
	}

	public static void printBloodPack(List<BloodPack> bp) {
		for (BloodPack element : bp) {
			System.out.println(element);

		}
	}

	@Override
	public int hashCode() {
		return Objects.hash(group);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		BloodPack other = (BloodPack) obj;
		return Objects.equals(this.group, other.group);
	}

	@Override
	public String toString() {
		return String.format("%-10s%-5d", this.group, this.quantity);
	}

}
