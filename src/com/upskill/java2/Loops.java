package com.upskill.java2;

public class Loops {

	
	
	
	
	public static void main(String[] args) {
	//	practiseForloop ();
	//	practiseForloop2();
	//	practisewhileloop();
		practiseNestedForLoop();
	
	}

    public static void practiseForloop () {
		
    	int i;
    	for (i=1; i<=10; i++) {
		
    	System.out.println("For Loops number ="+i);
	}

    }
 public static void practiseForloop2 () {
		
    	int i;
    	for (i=10; i>=1; i--) {
		
    	System.out.println("For Loops number ="+i);
    	
    	}
    	}
 
 public static void practisewhileloop() {
	 int i=1;
	while (i<=10) {
		System.out.println("while Loops number = +i");
		i++;
		
	}
 }
 



    public static void practiseDoWhilwLoop(){
    int i = 1;
    do {
    	System.out.println("Do While Loops number = " +i);
        i++;
    } while (i<=0);
    
    }
    



  public static void practiseInfiniteLoop (){
	  int i;
	  for (i=1; ; i++ ) {
		  System.out.println("Infinite Loops number = "+i);
	  }
  }
  


  public static void practiseNestedForLoop () {
	  int i ;
	  int j ; 
	  for (i=1;i<=10; i++) {
		  for(j=1; j<=10; j++) {
		System.out.println(" mutipicationTable ");
	  }
		  
		System.out println("");  
	  }
 
  
  }
  







