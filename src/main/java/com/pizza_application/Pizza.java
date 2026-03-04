package com.pizza_application;

public class Pizza {
	private int price;
	private Boolean veg;
	private int extrachesse = 100;
	private int extratoppings = 50;
	private int takeway = 20;
	
	private Boolean isExtracheeseAddad = false;
	private Boolean isExtraToppingsAddad = false;
	private Boolean isOptedForTakeaway = false;
	
	private int basepizza;
	
	
	
	public Pizza(Boolean veg) {
	
		this.veg = veg;
		
		if(this.veg) {
			price = 400;
		}
		else {
			price = 500;
		}
		basepizza = this.price;
	}
	
	public void ExtraCheeseprice() {
		isExtracheeseAddad = true;
		this.price += extrachesse ;
	}
	
	public void ExtraToppingsprice() {
		isExtraToppingsAddad = true;
		this.price += extratoppings;
		
	}
	
	public void takeway() {
		isOptedForTakeaway = true;
		this.price += takeway;
		
	}
	
	
	public void getbill() {
		String bill = "";
		System.out.println("Pizza: "+ basepizza );
		if(isExtracheeseAddad) {
		bill += "Extra Chesse Addade:" + extrachesse + "\n" ;
		}
		
		if(isExtraToppingsAddad) {
			bill += "Extra Toppings Addade:" + extratoppings + "\n" ;
			}
		
		if(isOptedForTakeaway) {
			bill += "For Take Away:" + takeway + "\n" ;
			}
		bill += "Bill "+ this.price + "\n";
		
		System.out.println(bill);
	}
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
