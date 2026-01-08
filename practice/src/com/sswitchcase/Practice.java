package com.sswitchcase;

import java.util.Scanner;

public class Practice {
public static void main(String[] args) {
	int n,n1;
	System.out.println("enter you two number ");
	Scanner sc = new Scanner(System.in);
	
	n = sc.nextInt();
	n1 = sc.nextInt();
	

    System.out.println("Enter operator (+, -, *, % ,/):");
    char C = sc.next().charAt(0);
	
	
	switch(C) {
	case '+':
		System.out.println("result ="+ (n+n1));
		break;
		
	case '-':
		System.out.println("result ="+ (n-n1));
		break;
		
	case '*':
		System.out.println("result ="+ (n*n1));
		break;
		
	case '%':
		System.out.println("result ="+ (n%n1));
		break;
		
	case '/':
		System.out.println("result ="+ (n/n1));
		break;
		
	default :
		System.out.println("plzz enter valid operator");
	}
}
}
