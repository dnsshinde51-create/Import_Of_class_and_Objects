package com.call;

import com.obj.Vehicle;

public class Vehicle_called {

	public static void main(String[] args) {

		Vehicle call = new Vehicle();

		String Name1 = call.name = "Tata Sierra...!";
		String type1 = call.type = "SUV car";
		int average1 = call.average = 56;
		boolean sevenseater1 = call.sevenseater = true;
		String color1 = call.color = "YELLOW...!";
		String fuel1 = call.fueltype = "Petrol";
		long RTOnumber1 = call.RTOnumber = 343434L;
		String vehicleno1 = call.vehicleno = " MH 14 BB 4545";
		String ownername1 = call.ownername = "Parmesh verma";
		long price1 = call.price = 3400000L;

		System.out.println(Name1);
		System.out.println(type1);
		System.out.println(average1);
		System.out.println(sevenseater1);
		System.out.println(color1);
		System.out.println(fuel1);
		System.out.println(RTOnumber1);
		System.out.println(vehicleno1);
		System.out.println(ownername1);
		System.out.println(price1);

	}

}
