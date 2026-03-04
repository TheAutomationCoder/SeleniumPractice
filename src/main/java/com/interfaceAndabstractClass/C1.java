package com.interfaceAndabstractClass;

public class C1 implements I1,I2 {
	
	public   void BNC() {
		System.out.println("This is BNC method from I1");
		
	}
	public void OPQ() {
		System.out.println("This is OPQ Method from I2");
	}
	
	

	public static void main(String[] args) {
		
		C1 obj1 = new C1();
		obj1.BNC();
		obj1.OPQ();
		System.out.println(obj1.j+obj1.w);

	}

}
