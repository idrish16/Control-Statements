package controlStatments;

import java.util.Scanner;

public class MultipleIf {
//	When we use more than one if separately  it is called multiple if.
//	All conditions are checked, even if one is already true.
	  public static void main(String[] args) {
       int num;
       System.out.println(" Enter a number :");
       Scanner sc = new Scanner(System.in);
       num = sc. nextInt();
      
	        

	        if (num > 0) {
	            System.out.println("Number is Positive");
	        }

	        if (num  == 0) {
	            System.out.println("Number is Zero");
	        }

	        if (num < 0) {
	            System.out.println("Number is Negtive");
	        }
	    }

}
