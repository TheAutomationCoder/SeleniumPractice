package com.pizza_application;

public class Bill {

	public static void main(String[] args) {
		/* Pizza basepizza = new Pizza(false);
		 
		 basepizza.ExtraCheeseprice();
	
		
		 basepizza.getbill();*/
		
		DeluxPizza dx = new DeluxPizza(true);
		dx.ExtraCheeseprice();
		dx.takeway();
		dx.getbill();

	}

}
