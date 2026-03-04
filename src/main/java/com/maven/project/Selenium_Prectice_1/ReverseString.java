package com.maven.project.Selenium_Prectice_1;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Give a String: ");
		
		String s = sc.next();
		String j ="";
		String res_str = s;
		
		
		int s1= s.length();
		
		for(int i=s1-1;i>=0;i--) {
			
			j = j+s.charAt(i);
			
		}
		
			if (res_str==j) {
				System.out.println("Given Number is Palindrom");
			}
			else {
				System.out.println("Given number is not palindrom");
			}
		
	
		
		
	}

}
