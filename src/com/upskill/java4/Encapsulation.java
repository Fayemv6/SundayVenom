package com.upskill.java4;

public class Encapsulation {

	
	
	
	
	
	
	private String name = "upskill";
	private int ssn = 1234562;
	private String username = "Fayem";
	
	
	public String setName (String value) {
	    return name;
	
	}
	
	public void setssn (int value) {
	   ssn = value;
	}


    public String getusername () {
        return username;
        
    }
    
    
    Public Static void main (String[]args) {

          Encapsulation obj = new Encapsulation ();
          
          obj.setName("upskill2");
          System.out.println (obj.geteName());

        
          obj.setssn(69852369);

       System.out.println(obj.getUserName());
    }

}
