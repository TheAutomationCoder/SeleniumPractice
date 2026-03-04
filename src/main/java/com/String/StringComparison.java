package com.String;

public class StringComparison {

	public static void main(String[] args) {
		
		
		String s1 = new String("Vaibhav");
		String s2 = new String("Vaibhav");
		
		boolean a = (s1 == s2);
		boolean b = (s1.equals(s2));
		System.out.println(a);
		System.out.println(b);

	}

}
