package controlStatments;

import java.util.Scanner;

public class NestedIf {
//	When one if is written inside another if, it is called nested if.
//	It is used when a condition depends on another condition
	
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter age: ");
	        int age = sc.nextInt();

	        if (age >= 18) {          // Outer if
	            if (age >= 60) {      // Inner if
	                System.out.println("Senior Citizen Voter");
	            } else {
	                System.out.println("Eligible to Vote");
	            }
	        } else {
	            System.out.println("Not Eligible to Vote");
	        }
	    }
	
}
