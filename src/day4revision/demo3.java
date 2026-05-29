package day4revision;

import java.util.Scanner;

public class demo3 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Username=:");
	String username = sc.next();
	
	System.out.println("Pin=:");
	int pin = sc.nextInt();
	if (username.equals ("shivam")&& pin == 1234) {
		System.out.println("Logged in");
		}else if (username.equals("ram") && pin == 4567) {
			System.out.println("Logged in");
		}else if (username.equals("Shyam")&& pin == 5678) {
			System.out.println("Logged in");
		}else {
			System.out.println("Invalid Credentials");
		}
	
}
}
