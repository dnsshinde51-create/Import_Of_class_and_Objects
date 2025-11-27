package com.call;

import com.obj.Hospital;

public class Hospital_called {

	public static void main(String[] args) {

		Hospital call1 = new Hospital();

		String name1 = call1.HospitalName = "Aditya Birla Memorable Hospital";
		int HospitalNo1 = call1.HospitalNo = 11;
		char Hospitalbuilding1 = call1.Hospitalbuilding = 't';
		int HospitalID1 = call1.HospitalID = 44;
		boolean Hospitalopen1 = call1.Hospitalopen = true;
		String address1 = call1.address = "Near gb road ";
		String openingTime1 = call1.openingTime = "5:00 Am";
		String closingTime1 = call1.closingTime = "12:00 Am";
		long bedsavailble1 = call1.bedsavailble = 400L;
		float oxygenwent1 = call1.oxygenwent = 44.44F;

		System.err.println("Hospital  Details......!");
		System.out.println(name1);
		System.out.println(HospitalNo1);
		System.out.println(Hospitalbuilding1);
		System.out.println(HospitalID1);
		System.out.println(Hospitalopen1);
		System.out.println(address1);
		System.out.println(openingTime1);
		System.out.println(closingTime1);
		System.out.println(bedsavailble1);
		System.out.println(oxygenwent1);

	}

}
