package com.upskill.java3;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;

public class Array_Hashmap_Hashset_Hashtable {

	public static void main(String[] args) {
		
		int age = 30;
		int [] ageVenom = new int [] {25,32,29,23,19,18};
		
		
	System.out.println("student Age : " + ageVenom[5]);
	System.out.println("Total Student:"+ ageVenom.length);	

	
	
String[] nameVenom = new String [] {"Fayem","shah"};
	
	
	System.out.println("student Age : " + ageVenom[1]);
	System.out.println("Total Student:"+ ageVenom.length);	

	
	int[][] agevenom2D = {{ 25,32,29,23,19,18},
	
			             {25, 31,27,24}};
	
	
	System.out.println("Student Age 2D :"+ agevenom2D [0][3]);
	
	
	
	HashMap<String, Integer> Student = new HashMap<String, Integer> ();
	
	Student.put ("Siam", 18);
	Student.put ("Fayem", 20);
	Student.put ("jui", 23);
	Student.put ("Fokrul", 24);
	
	
	
	System.out.println("HashMap Student Age:"+Student.get("siam "));
	HashMap<String,String> Capital = new HashMap<String,String>();
	
	
	
	Hashtable<String,String> Region = new Hashtable<String,String>();
	
	Region.put("BD", "Asia");
	Region.put("USA", "America");
	
	System.out.println("Region:"+ Region.get("BD"));
	
	
	
	HashSet<String> car = new HashSet<String>();
	
	car.add("BMW");
	car.add("Audi");
	car.add("Honda");
	car.add("Ford");
	
	System.out.println ("car:"+ car);
	
	
	};
	

}
