package com.interfaceAndabstractClass;

	

	
	interface shap{
		int j= 300;
		int p = 400;
	
		 void s1();
			
		 
		 default void ABC() {
			 System.out.println("This is ABC method");
			 
		 }
		 
		 static void XYZ() {
			 System.out.println("This is XYZ method ");
		 }
	
	}
		
	public class InterfaceDemo extends B1 implements shap{
		public void s1() {
			System.out.println("this is s1 abstract method");
			
		}
		public void xyz() {
			System.out.println("This is abstrct method");
		}
	
	

	public static void main(String[] args)   {
		
		InterfaceDemo dm1 = new InterfaceDemo();
	//	Scenario 1
		/*dm1.ABC();
		dm1.s1();
		shap.XYZ();*/
		dm1.xyz();
		
		// Scenerio 2
		
		shap dm2 = new InterfaceDemo();
		dm2.ABC();
		dm2.s1();
		shap.XYZ();
		
		
	}
		

	
	}

