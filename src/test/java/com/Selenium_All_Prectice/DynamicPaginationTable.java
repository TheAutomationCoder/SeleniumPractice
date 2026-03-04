package com.Selenium_All_Prectice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DynamicPaginationTable {
	
	public WebDriver driver;
	
	@Test
	public void pagination() throws InterruptedException  {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.opencart.com/admin/index.php");
		
		WebElement username=driver.findElement(By.xpath("//input[@id='input-username']"));
		username.clear();
		username.sendKeys("demo");
	
		WebElement password=driver.findElement(By.xpath("//input[@id='input-password']"));
		password.clear();
		password.sendKeys("demo");
	
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[@class='parent collapsed'][normalize-space()='Customers']")).click();
		driver.findElement(By.xpath("//ul[@id='collapse-5']//a[contains(text(),'Customers')]")).click();
		
		/*1)for finding number of pages
		   (watch youtube video Session 33 from 17:00)
		*/
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(320,2000)");
		
		String text=driver.findElement(By.xpath("//div[@class='col-sm-6 text-end']")).getText();
		 /*Showing 1 to 10 of 8942 (895 Pages)
		  *                      ("(")+1,("Pages")-1     
		  */
		int total_pages=Integer.parseInt(text.substring(text.indexOf("(")+1, text.indexOf("Pages")-1));
		
		//repeating pages 
		for(int p=1;p<=5;p++) {
			if(p>1) {
				WebElement active_page=driver.findElement(By.xpath("//ul[@class='pagination']//*[text()="+p+"]"));
				active_page.click();
				Thread.sleep(3000);
			}
			
			
			//reading data from the page -> customer name and Email id and status 
			
			int noOfRows=driver.findElements(By.xpath("//table[@class='table table-boardered table-hover']//tbody//tr")).size();
			
			for(int r=1;r<=noOfRows;r++)
			{
				
				String customerName=driver.findElement(By.xpath("//table[@class='table table-boardered table-hover']//tbody//tr["+r+"]/td[2]")).getText();
				
				String email =driver.findElement(By.xpath("//table[@class='table table-boardered table-hover']//tbody//tr["+r+"]/td[3]")).getText();
				
				String status=driver.findElement(By.xpath("//table[@class='table table-boardered table-hover']//tbody//tr["+r+"]/td[4]")).getText();
				
				System.out.println(customerName +"\t"+ email+"\t" + status);
			}
			
			
			
		}
		
		
	}

}
