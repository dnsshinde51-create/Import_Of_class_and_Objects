package com.call;

import com.obj.Animal;

public class Animal_called {
	
	public static void main(String[] args) {
		
		Animal call = new Animal();
		
		String name1 = call.name = "Scarface...!";
		String type1 = call.type = "Hunting type";
		int age1 = call.age = 14;
		boolean iswild1 = call.iswild = true;
		String color1 = call.color = "Light brown";
		
		System.out.println(name1);
		System.out.println(type1);
		System.out.println(age1);
		System.out.println(iswild1);
		System.out.println(color1);
		
		

	}

}
