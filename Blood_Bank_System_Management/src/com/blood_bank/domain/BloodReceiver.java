package com.blood_bank.domain;

import java.util.Objects;

//This is the Blood Receiver class which is having some fields and with some overridden methods.

public class BloodReceiver implements Comparable<BloodReceiver>{
	private String name;
	private String group;
	private String phone;
	private int age;

	public BloodReceiver() {

	}

	public BloodReceiver(String name, String group, String phone, int age) {
		this.name = name;
		this.group = group;
		this.phone = phone;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGroup() {
		return group;
	}

	public void setGroup(String group) {
		this.group = group;
	}

	public String getPhone() {
		return phone;
	}
	
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return String.format("%-10s%-5s%-15s%-5d", this.name, this.group, this.phone, this.age);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		BloodReceiver other = (BloodReceiver) obj;
		return Objects.equals(name, other.name);
	}

	@Override
	public int compareTo(BloodReceiver o) {
		return this.getName().compareTo(o.getName());
	}
}
