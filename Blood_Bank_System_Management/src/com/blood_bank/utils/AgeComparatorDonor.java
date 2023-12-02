package com.blood_bank.utils;

import java.util.Comparator;

import com.blood_bank.domain.BloodDonor;

// Comparison of age we are doing here for sorting purpose on the basis of it.

public class AgeComparatorDonor implements Comparator<BloodDonor>{

	@Override
	public int compare(BloodDonor o1, BloodDonor o2) {
		return o1.getAge() - o2.getAge();
	}

	

}
