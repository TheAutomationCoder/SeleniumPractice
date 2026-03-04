package com.belk;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class verifyProduct {
	
	public WebDriver driver;
	
	
	@Test
	public void menProduct() throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.belk.com/");
		
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[@data-nav-item=\"Men\"]")).click();
		driver.findElement(By.xpath("//img[@alt=\"A green quarter zip sweater. Shirts.\"]")).click();
		driver.close();
		
	}

}
