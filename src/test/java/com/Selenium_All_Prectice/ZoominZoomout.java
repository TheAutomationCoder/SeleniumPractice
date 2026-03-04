package com.Selenium_All_Prectice;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ZoominZoomout {

	
	public WebDriver driver = new ChromeDriver();
	
	@Test
	
	public void ZoonInOut() throws InterruptedException {
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		Thread.sleep(3000);	
		js.executeScript("document.body.style.zoom='50%'"); //set zoom level 50%
		
		Thread.sleep(3000);		
		js.executeScript("document.body.style.zoom='80%'");//set zoom level 80%
	}
}
