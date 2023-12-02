package com.blood_bank.utils;

import java.util.Comparator;

import com.blood_bank.domain.BloodReceiver;

//Comparison of age we are doing here for sorting purpose on the basis of it.

public class AgeComparatorReceiver implements Comparator<BloodReceiver>{

	@Override
	public int compare(BloodReceiver o1, BloodReceiver o2) {
		return o1.getAge() - o2.getAge();
	}

}
