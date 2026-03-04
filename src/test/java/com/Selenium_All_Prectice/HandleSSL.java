package com.Selenium_All_Prectice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class HandleSSL {
	
	@Test
	public void SSL_URL() {
		
		ChromeOptions options =new ChromeOptions();
		options.setAcceptInsecureCerts(true); // accepts SSL certificates
		
		WebDriver driver = new ChromeDriver(options);
		
		driver.get("https://expired.badssl.com/");
		
		System.out.println("title of the page:"+ driver.getTitle());
		
		
		
	}
	
	
	

}
