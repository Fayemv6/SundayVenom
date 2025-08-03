package com.upskill.java4;

public class Constructor {

	
	String StudentName;
	int student Age; 
	
	
	public Constructor(String name) {
		 
		studentName = name; 
		
	}
	
	
   public Constructor(int age) {
		
	   studentAge = age;
		
	}
	
   
   public Constructor(String name,int age) {
		
	   studentName = name; 
	   studentAge = age;
	}
	
   
   
    public static void main (String [] args) {
		
		Constructor obj = new Constructor ("Happy");
		
		Constructor obj2 = new Constructor ("24");
		
		Constructor obj3 = new Constructor ("Mahfuz",25);
		
	    System.out.println(obj.studentName);
	    System.out.println(obj2.studentAge);
    }
	
	
	
}
