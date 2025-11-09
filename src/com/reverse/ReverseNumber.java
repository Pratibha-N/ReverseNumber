package com.reverse;

import java.util.Scanner;

public class ReverseNumber {
	public static void main(String[] args) {
		int rev=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number" );
		int n=sc.nextInt();
		
    while(n>0) {
    	int d=n%10;
    	rev=rev*10+d;
    	n=n/10;
    	
		}
    System.out.println(rev);	
	}

}
