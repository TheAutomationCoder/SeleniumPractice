package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class UIelementsLocators {
	public WebDriver driver;
	
	
	@Test
	public void CSSLocators() {
	     driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		driver.findElement(By.cssSelector("input[name=\"search\"]")).sendKeys("hp");
		driver.findElement(By.cssSelector("span[class=\"input-group-btn\"]>button")).click();
		driver.close();
	}
	
	@Test
	public void XpathLocators() {
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("hp");
		driver.findElement(By.xpath("//span[@class='input-group-btn']//child::button[@type='button']")).click();
		driver.close();
		
	}

}
