package com.sqldabaseTesting;

import java.lang.reflect.InvocationTargetException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.mysql.cj.jdbc.Driver;

public class readsqldataDemo {
	


	public static void main(String[] args) throws SQLException, 
 IllegalAccessException, ClassNotFoundException, InstantiationException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException 
	{
		
		
		
		
		
		//create object for my sql jdbc driver class
				String driverclass = "com.mysql.jdbc.Driver";
				 Driver driver2 = (Driver) Class.forName(driverclass)
                         .getDeclaredConstructor()
                         .newInstance();
		
		
		
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/tnregister","root", "Vihavaibhav1234");
		Statement statement = connection.createStatement();
		
		if(connection.isClosed()) {
			System.out.println("sql is not connected");
		}
		else {
			System.out.println("sql is  connected");
		}
		
		//Execute query to retrieve record
		
		// 3. Create Statement and Execute Query
        
		ResultSet resultSet = statement.executeQuery("SELECT * FROM customer");
		
	   
		
		while(resultSet.next()) {

            // ✅ Extract specific fields
            String firstName = resultSet.getString("first_name");
            String lastName = resultSet.getString("last_name");
            String password = "Selenium@123";
    		String confirmpassword = "Selenium@123";
    		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo");
		driver.findElement(By.linkText("My Account")).click();
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("input-firstname")).sendKeys(firstName);
		driver.findElement(By.id("input-lastname")).sendKeys(lastName);
		driver.findElement(By.id("input-email")).sendKeys(emailWithDateTimeStamp());
		driver.findElement(By.id("input-telephone")).sendKeys("123456789");
		driver.findElement(By.id("input-password")).sendKeys(password);
		driver.findElement(By.id("input-confirm")).sendKeys(confirmpassword);
		
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.cssSelector("input.btn.btn-primary")).click();
		driver.close();
		
		}
		
		connection.close();
		if(connection.isClosed()) {
			System.out.println("sql is connecation is closed");
		}
		else {
			System.out.println("sql is  connected");
		}
		
	}
	
	
	public static String emailWithDateTimeStamp() {
		
		Date date = new Date();
		String dateTimeStamp = date.toString().replace(" ", "_").replace(":", "_");
		System.out.println(dateTimeStamp); //Tue_Aug_13_20_09_14_EDT_2024
		                                   //Tue_Aug_13_20_09_48_EDT_2024
		
		return "seleniumpanda" + dateTimeStamp + "@gmail.com";
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

