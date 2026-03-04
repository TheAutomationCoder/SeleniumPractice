package com.maven.project.Selenium_Prectice_1;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Give a number: ");
		
		int num = sc.nextInt();
		int res = 0;
		
		while(num!=0) {
			
			res=res*10+num%10;
			num=num/10;
		}
		
		System.out.println(res);

	}

}
