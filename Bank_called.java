package com.call;

import com.obj.Bank;

public class Bank_called {

	public static void main(String[] args) {

		Bank call1 = new Bank();

		String bankName1 = call1.bankName = "HDFC BANK.....! ";
		int bankNo1 = call1.bankNo = 23;
		char bankbuilding1 = call1.bankbuilding = 'A';
		int bankID1 = call1.bankID = 28;
		boolean bankopen1 = call1.bankopen = true;
		String address1 = call1.address = "A building near account section";
		boolean isDigital1 = call1.isDigital = true;
		String bankifsc = call1.bankifsc = "HDFC0003434";
		String openingTime1 = call1.openingTime = "8:00 AM";
		String closingTime1 = call1.closingTime = "4:00 PM";

		System.err.println("Bank Details......!");
		System.out.println(bankName1);
		System.out.println(bankNo1);
		System.out.println(bankbuilding1);
		System.out.println(bankID1);
		System.out.println(bankopen1);
		System.out.println(address1);
		System.out.println(isDigital1);
		System.out.println(bankifsc);
		System.out.println(openingTime1);
		System.out.println(closingTime1);
	}

}
