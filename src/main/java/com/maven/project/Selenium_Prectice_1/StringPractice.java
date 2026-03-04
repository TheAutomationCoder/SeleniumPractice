package com.maven.project.Selenium_Prectice_1;

import java.util.Arrays;

public class StringPractice {

	public static void main(String[] args) {
		
	/*	String s1 = "Vaibhav";
		String s2 = "Vaibhav";
		String s3 = s2;
		System.out.println(s1.equals(s3));
		System.out.println(s1==s3);
		
		
		m1();
		m2();
		m3();
		m4();
	*/	
		//MutableVsImmutable();
		m2();
		
		
		
		
		
		
		}
	
	
	
	
	public static void m1(){
		String s4 = new String("Mohan");
		String s5 = new String("Mohan");
		System.out.println(s4.equals(s5));
		System.out.println(s4==s5);
		
		
		
	}
	
	
	
	public static void m2() {
		
		/*
		//Approach 1
		String s1 =  "Vaibhav";
		String rev = "";
		
		for(int i=s1.length()-1; i>=0; i--) {
			
			
			rev = rev+s1.charAt(i);
			
		}
		
		System.out.println(rev);
		
		*/
		
		//Approach 2
		// convert String to CharArray 
		
		String v = "Vaibhav";
		String rev = "";
		
		char a[] = v.toCharArray();
		
		for(int i = a.length-1; i>=0;i--) {
			
			//rev= rev+a[i];
			   //or
			rev = rev+v.charAt(i);
		}
		System.out.println(rev);
		
		
		
		
	}

	
	
	public static void m3() {
		
		StringBuffer sb = new StringBuffer("vaibhav");
		
		System.out.println(sb.reverse());
		
	}
	
	public static void m4() {
		
	for(int i=1;i<=5;i++) {
		
		for(int j =i;j>=1;j--) {
			
			System.out.print( "*"+ " ");
		}
		System.out.println();
	}
			
	
}

	
	public static void MutableVsImmutable() {
	   	 
	   	 //mutable
	   	 int a[]= {20,80,90,70,50,30,40,10};
	   	 System.out.println(Arrays.toString(a));
	   	 Arrays.sort(a);
	   	System.out.println(Arrays.toString(a));
	   	 
	   	
	   	//immutable
	   	
	   	String s = new String("Vaibhav");
	   	s.concat("Patel");
	   	System.out.println(s);
	   	//output is only patel because its immutable
	   	//if we want to concat we have to create new variable
	   	String n = s.concat("Patel");
	   	System.out.println(n);
			
		}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
