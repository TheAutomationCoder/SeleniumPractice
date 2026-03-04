package com.finalPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WebTableHendling {
	public WebDriver driver;
	
	@Test
	public  void StaticWebTable() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		int row = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		
		System.out.println(row);
		
		int colums = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		
		System.out.println(colums);
		
		
		//String bookName = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
		//System.out.println(bookName);
		
	    for(int r = 2;r<=row;r++) {
	 		for(int c=1;c<=colums;c++) {
				
				String Table = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.print(Table+"   ");
			}
	 		System.out.println();
		}
		
		
	}
	
	
	
	
	

}
