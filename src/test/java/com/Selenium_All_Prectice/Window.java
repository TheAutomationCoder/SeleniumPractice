package com.Selenium_All_Prectice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Window {
	
	
	
	
public WebDriver driver = new ChromeDriver();
	

	@Test
	public void Method() {
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		
		 String n = driver.getWindowHandle();
		 System.out.println(n);
		

}
}