package day5method;


import java.util.Scanner;
public class Logic {

	

	
	public static void Fact() {
	Scanner sc= new Scanner(System.in);
	   System.out.println("Num=:");	
	    int num=sc.nextInt();
	    int fact=1;for(int i=1;i<=num;i++)
	    {
	    	fact=fact* 1;
	    }
	System.out.println("fact=:"+ fact);
	
}
	
public static void main(String[]args) {
		
		Logic.Fact();
	}
}
