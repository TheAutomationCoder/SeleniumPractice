package com.Selenium_All_Prectice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class dropdown {
WebDriver  driver;
	
	@Test
	public void SelectDropDown() {
		
		//Watch you tube video : Session 31 - Selenium with Java | Handling Different Types of Drop-downs | 2024 New series
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.linkText("Create new account")).click();
		driver.findElement(By.name("firstname")).sendKeys("Viha");
		driver.findElement(By.name("lastname")).sendKeys("Patel");
		
		//select dropdown
		WebElement monthdropdown = driver.findElement(By.id("month"));
		Select select1 = new Select(monthdropdown);
		select1.selectByVisibleText("Sep");
		
		
		//capture the options from dropdown(count number of options in dropdown)
		List<WebElement>options = select1.getOptions();
		System.out.println("Number of options in dropdown:"+options.size());
		
		// printing the all options(By using "get" options)By using for loop
		for(int i=0;i<options.size();i++)
		{
		
		System.out.println(	options.get(i).getText());
		}
		
		//print all options by using enhanced for loop 
		for(WebElement op:options)
		{
		System.out.println(op.getText());	
		}
		driver.quit();
		
	}
	
	@Test 
	public void BoottrapDropDown() {
		WebDriver driver = new ChromeDriver();
		
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
		
		//1) Select single option
		driver.findElement(By.xpath("//button[contains(@class,'multiselect')]")).click();
		
		//2)capture all the options and find out size
	     List<WebElement> options = driver.findElements(By.xpath("//ul[contains(@class,'multiselect')]//label"));
		System.out.println("Number of options:"+options.size());
		
		// print all options By using enhanced for loop
		/*for (WebElement op: options)
		{
			System.out.println(op.getText());
		}*/
		
		//3)select multiple options
		for (WebElement op: options)
		{
			String option = op.getText();
			
			if (option.equals("Java") || option.equals("Python") || option.equals("MySQL"))
			{
				op.click();
			}
		}
		
		driver.quit();
	}

}
