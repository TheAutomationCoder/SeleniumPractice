package com.maven.project.Selenium_Prectice_1;

public  class OopsMethodAndConstructor {
	
	 String StuName = "Patel";
	int  num;
	char grade;
	
	

	
	 void  method1(){
		
		String s1 = "Vaibhav";
		System.out.println(s1);
		
	}
	
	void method2(String StuName,int  num,char grade) {
		
		System.out.println(StuName+" " + num +" "+ grade);
		
		}
	
	
	String method3(String StuName) {
		
		return StuName; 
	}

}
