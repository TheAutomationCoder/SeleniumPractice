package com.SeleniumPracticeForInterview;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ActionAndMethods {
	public WebDriver driver;

	@Test
	void sendKeysAndKeyboard() throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("(//input[@placeholder='Search'])[1]")).sendKeys("HP", Keys.ENTER);
		driver.findElement(By.xpath("(//button[@class='btn btn-default btn-lg'])[1]")).sendKeys(Keys.ENTER);
		Thread.sleep(5000);
		driver.close();
	}
	
	
	@Test
	void mouseActions() throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		Actions action = new Actions(driver);
		driver.findElement(By.xpath("(//input[@placeholder='Search'])[1]")).sendKeys("HP");
		
	WebElement search = driver.findElement(By.xpath("(//i[@class='fa fa-search'])[1]"));
	      action.doubleClick(search).build().perform();
	     Thread.sleep(5000);
          driver.close();
		
	}
	
	@Test
	void assortMethod() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	   String actultitle = driver.getTitle();
		String exceptedtitle = "Your Store";
		Assert.assertEquals(actultitle, exceptedtitle);
		driver.quit();
		}
	
	
	@Test
	void tagNameAndAttribute() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String getA = driver.findElement(By.tagName("a")).getAttribute("href");
		System.out.println(getA);
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
