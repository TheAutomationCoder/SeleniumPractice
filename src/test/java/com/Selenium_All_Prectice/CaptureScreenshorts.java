package com.Selenium_All_Prectice;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;



public class CaptureScreenshorts {
	
	public WebDriver driver = new ChromeDriver();
	

	@Test
	public void ScreenShorts_fullpage() {
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/");
		
		//1) full page screenshot
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
		
		File targetfile = new File(System.getProperty("user.dir")+"\\Screenshots\\fullpage.png");
		
		sourcefile.renameTo(targetfile);	//copy sourcefile to targetfile
		
	}
	
	@Test
	public void Scrennsort_of_specific_section() {
		
		driver.manage().window().maximize();
		driver.get("https://demo.opencart.com/");
		
		WebElement featurdProducts =driver.findElement(By.xpath("//div[@id='content']"));
		
        File sourcefile=featurdProducts.getScreenshotAs(OutputType.FILE);
		
		File targetfile = new File(System.getProperty("user.dir")+"\\Screenshots\\featurdProducts.png");
		
		sourcefile.renameTo(targetfile);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
