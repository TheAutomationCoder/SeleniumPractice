package com.collection_practice;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TutorialNinjaCollectionPractice {

	public static void main(String[] args) {
		
	
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
	 List<WebElement> link = driver.findElements(By.tagName("a"));
	 
	 
	 for(int i = 0;i<link.size();i++) {
		 System.out.println(link.get(i).getAttribute("href"));
		 System.out.println(link.get(i));
	 }
	
	 driver.close();

	}

}
