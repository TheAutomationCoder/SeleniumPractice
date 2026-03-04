package com.Selenium_All_Prectice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class JavascriptExecutorDemo {
	
	public WebDriver driver = new ChromeDriver();
	
	@Test
	public void JavaScriptDemo() {
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement inputbox=driver.findElement(By.xpath("//input[@id='name']"));
		//passing the text into input - alertnate of sendkey()
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','Jone')", inputbox);		
		
		
		//clicking on element - alternate of click()
		WebElement radiobtn=driver.findElement(By.xpath("//input[@id='male']"));
		js.executeScript("arguments[0].click()", radiobtn);
		
		
	}
	
	
	
	@Test
	public void scrollingPage_1() throws InterruptedException {
		//1) scroll down page by pixel number
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/");
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		Thread.sleep(3000);	
		
		js.executeScript("window.scrollBy(0,1500)", "");
		System.out.println(js.executeScript("return window.pageYoffset;"));//1500
		
	}
	
	
	@Test
	public void scrollingPage_2() throws InterruptedException {
		
		//2) scroll the page till element is visible
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/");
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		Thread.sleep(3000);
		
		 WebElement ele=driver.findElement(By.xpath("//strong[normalize-space()='Community poll']"));
		 js.executeScript("aregument[0].scrollIntoView();",ele);
		 System.out.println(js.executeScript("return window.pageYoffset;"));
		
		
	}
	
	
	@Test
	public void scrollingPage_3() throws InterruptedException {
		//3) scroll page till end of the page
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.get("https://demo.nopcommerce.com/");
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset"));
		
		//4)scrolling up to initial position
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		
		}
	
	
	
	
}
