package com.call;

import com.obj.Library;

public class Library_called {

	public static void main(String[] args) {

		Library call = new Library();

		String libraryName1 = call.libraryName = "Mohan bagan ";
		int libraryNo1 = call.libraryNo = 23;
		char librarybuilding1 = call.librarybuilding = 'A';
		int libraryID1 = call.libraryID = 28;
		boolean libraryopen1 = call.libraryopen = true;
		String address1 = call.address = "A building near account section";
		boolean isDigital1 = call.isDigital = true;
		float membershipFee1 = call.membershipFee = 150.44F;
		String openingTime1 = call.openingTime = "8:00 AM";
		String closingTime1 = call.closingTime = "4:00 PM";

		System.err.println("Library Details......!");
		System.out.println(libraryName1);
		System.out.println(libraryNo1);
		System.out.println(librarybuilding1);
		System.out.println(libraryID1);
		System.out.println(libraryopen1);
		System.out.println(address1);
		System.out.println(isDigital1);
		System.out.println(membershipFee1);
		System.out.println(openingTime1);
		System.out.println(closingTime1);

	}

}
