package com.Selenium_All_Prectice;




import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DatePickerDemo1 {
	
	
	
	public WebDriver driver;
	
	
	@Test
	//Method1 : using sendkeys Method
	public void usingSendkeysMethod() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/datepicker/");
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("10/30/2024");
		
	}
	
	@Test
	//Method2: using date picker
	public void usingdatepicker() {
		//expected data
		String year ="2025";
		String month ="May";
		String date = "15";
		
		
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/datepicker/");
		driver.switchTo().frame(0);
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();//opens date picker
		
		//Select month & year
		while(true) {
			
			String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();//actutal month
			String currentYear =  driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();//actutal year
			
			if (currentMonth.equals(month)&& currentYear.equals(year))
			{
				break;
			}
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();//Next button
			//driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();//previous  button
		}
		 
		//Select Date
		List<WebElement>alldates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr/td//a"));
		
		for(WebElement dt:alldates) {
			if(dt.getText().equals(date)) {
				dt.click();
				break;
			}
		}
	}

}
