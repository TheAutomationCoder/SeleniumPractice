package finalandStatickeyword;



class A{
	
	static int j = 200;
	void m1() {
		System.out.println(j);
	}

}

class B{
	
	int k = 500;
	void m2() {
		System.out.println(k);
	}
}



public class statickeyword {

	public static void main(String[] args) {
		
		A a = new A();
		
		a.m1(); //200
		
		B b = new B();
		b.k=300;
		b.m2();//300
		
		A a2 = new A();
		a2.m1();//200
		
		B b2 = new B();
		b2.m2();//500
		
		B b3 = new B();
		b3.m2();//500

	}

}
