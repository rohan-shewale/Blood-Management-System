package com.blood_bank.domain;

import java.util.Objects;

// This is the Blood Donor class which is having some fields and with some overridden methods.

public class BloodDonor implements Comparable<BloodDonor> {
	String name;
	String phone;
	String group;
	int quantity;
	int age;

	public BloodDonor() {

	}

	public BloodDonor(String name, String phone, String group, int quantity, int age) {
		this.name = name;
		this.phone = phone;
		this.group = group;
		this.quantity = quantity;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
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

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public int compareTo(BloodDonor other) {
		return this.group.compareTo(other.group);
	}

	@Override
	public String toString() {
		return String.format("%-10s%-15s%-10s%-5d", this.name, this.phone, this.group, this.age);
	}

	@Override
	public int hashCode() {
		return Objects.hash(group, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		BloodDonor other = (BloodDonor) obj;
		return Objects.equals(group, other.group) || Objects.equals(name, other.name);
	}

}
