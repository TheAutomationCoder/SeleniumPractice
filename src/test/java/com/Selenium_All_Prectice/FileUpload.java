package com.Selenium_All_Prectice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FileUpload {
	
	public WebDriver driver= new ChromeDriver();
	
	@Test
	public void FileUploding() {
		
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		//single file upload
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\15713\\OneDrive\\Pictures\\Demo.File");
		
		//Validation 
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("Demo.File"))
				{
			System.out.println("File is sucessfully uploaded");
			
				}
		else
		{
			System.out.println("Upload faild");
		}
		
	}
	
	

}
