package com.finalPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;



public class tutorilninjaFinalPractice {
	
	
	
	@Test
	public void dropDown() {
		
		 WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.usps.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	 List  <WebElement> options = driver.findElements(By.xpath("//li[@class='menuheader']//div//ul[1]"));
		
		System.out.println(options.size());
		for(WebElement op: options)
		{
			System.out.println(op.getText());
		}
		
	}
	
	

}

