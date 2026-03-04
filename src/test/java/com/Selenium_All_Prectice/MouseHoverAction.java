package com.Selenium_All_Prectice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;



public class MouseHoverAction {

	public WebDriver driver = new ChromeDriver();
	
	@Test
	  public void MouseAction() throws InterruptedException {
		driver.get("https://demo.opencart.com/");
		driver.manage().window().maximize();
		
		WebElement desktops=driver.findElement(By.xpath("//a[normalize-space()='Desktops']"));
		WebElement mac=driver.findElement(By.xpath("//a[normalize-space()='Mac (1)']"));
		  
		  Actions act = new Actions(driver);		  
		  
		  Thread.sleep(1000);
		  //Mouse hover
		  //act.moveToElement(desktops).moveToElement(mac).click().build().perform();
		  act.moveToElement(desktops).moveToElement(mac).build().perform();
	  }

	@Test
	public void RightClickAction() throws InterruptedException  {
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
		
		WebElement button=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		
		Actions act = new Actions(driver);
		
		//Right click action
		act.contextClick(button).perform();
		
		Thread.sleep(1000);
		//click on copy 
		driver.findElement(By.xpath("//li[@class='context-menu-item context-menu-icon context-menu-icon-copy']")).click();
		Thread.sleep(5000);
		
		//close alert box
		driver.switchTo().alert().accept();
		
	}
	
	
	@Test
	public void DoubleClickAction() throws InterruptedException {
		driver.manage().window().maximize();
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		
		
		
		
		driver.switchTo().frame("iframeResult");
		WebElement box1=driver.findElement(By.xpath("//input[@id='field1']"));
		Thread.sleep(3000);
		WebElement box2=driver.findElement(By.xpath("//input[@id='field2']"));
		Thread.sleep(3000);
		WebElement button=driver.findElement(By.xpath("//body[@contenteditable='false']/child::button"));
		
		box1.clear();
		box1.sendKeys("WELCOME");
		
		//Double click action on the button
		Actions act= new Actions(driver);		
		
		act.doubleClick(button).perform();
		
		
		//validation : box2should contain "WELCOME"
		String text=box2.getAttribute("value");
		
		System.out.println("captured value is:"+text);
		if (text.equals("WELCOME"))
		{
			System.out.println("Text copid...");
		}
		else {
			System.out.println("Text Not copid properly...");
		}
		
	}
	
	
	@Test
	public void DragAndDropAction() {
		driver.manage().window().maximize();
		driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		
		Actions act = new Actions(driver);
		
		//drag and drop
		WebElement rome=driver.findElement(By.xpath("//div[@id='box6']"));
		WebElement italy=driver.findElement(By.xpath("//div[@id='box106']"));
		
		act.dragAndDrop(rome, italy).perform();
	
	}
	
	@Test
	public void ActionsVsAction()  //watch video  Session 35 from 1:16 
	{
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
		
		WebElement button=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		
		Actions act = new Actions(driver);
		
		Action myaction=act.contextClick(button).build();  //building/creating an action and storing into a variable
		myaction.perform(); //we are performing/completing action
		
	}
	
	
}
