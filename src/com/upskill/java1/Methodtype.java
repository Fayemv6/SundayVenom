package com.upskill.java1;

public class Methodtype {

	public static void main(String[] args) {
		

	}

	public static int hourlyIncome = 65;
	
	public void  annualIncome (){
		int calculateAnnualIncome = hourlyIncome* 2000;
	System.out.println ("My Annual Income = " + calculateAnnualIncome); 
	
	
	}
	
	public int monthlyIncomeReturn() {
	int calculateMonthlyIncome = hourlyIncome * 200;
     return calculateMonthlyIncome; 
	
	}
	public static void weeklyIncomeStatic() {
	int weeklyIncome = hourlyIncome * 40; 
	System.out.println ("My Weekly income = " + calculateWeeklyIncome );
	
	}
	
	}
	
