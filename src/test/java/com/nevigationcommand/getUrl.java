package com.nevigationcommand;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


@Test
public class getUrl {
	
	public void method1() {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com");
	
		driver.findElement(By.xpath("//input[@id=\"Wikipedia1_wikipedia-search-input\"]")).sendKeys("Selenium");
		driver.findElement(By.xpath("(//input[@type='submit'])[1]")).click();
		driver.findElement(By.xpath("//div[@id=\"Wikipedia1_wikipedia-search-results\"]"));
		int window = driver.findElements(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']/child::div")).size();
		
		System.out.println(window);
		
		
		driver.close();
	}
	
	
	
	
	
	
	

}
