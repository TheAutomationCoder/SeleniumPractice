package com.StaticTable;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class blazedemo {
	public WebDriver driver;
	/* @Test
	public void demo1() {
		//print one of flight price
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://blazedemo.com");
		driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();
		String flightPrice = driver.findElement(By.xpath("//table[@class='table']//tr[4]//td[6]")).getText();
		
		System.out.println(flightPrice);
	}
	
	@Test
	public void demo2() {
		
		// print flight all details
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://blazedemo.com");
		driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();
		String allDetails = driver.findElement(By.xpath("//table[@class='table']//tr[3]")).getText();
		
		System.out.println(allDetails);
		
	}*/
	
	@Test
	public void demo3() {
		
		//get table
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://blazedemo.com");
		driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();
	     int rows = driver.findElements(By.xpath("//table[@class='table']//tbody//tr")).size();
		
		System.out.println(rows);//6
		
		
	int columns =	driver.findElements(By.xpath("//table[@class='table']//tbody//tr[1]//td")).size();
		
		System.out.println(columns);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String header = driver.findElement(By.xpath("//table[@class='table']//tr[1]")).getText();
		System.out.println("       "+header+"   ");
		for(int r=1;r<=rows;r++) {
			for(int c=1;c<=columns;c++) {
			String value = driver.findElement(By.xpath("//table[@class='table']//tr["+r+"]//td["+c+"]")).getText();
			
			System.out.print("    "+value+"    ");
			}
			System.out.println();
		}
		
	}
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
