package com.sqldabaseTesting;

import java.lang.reflect.InvocationTargetException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.mysql.cj.jdbc.Driver;

public class readingsqldatausingforloop {
	
	
	

	public static void main(String[] args)
            throws InstantiationException, IllegalAccessException, IllegalArgumentException,
            InvocationTargetException, NoSuchMethodException, SecurityException, ClassNotFoundException, SQLException {

        // 1. Load MySQL JDBC Driver (new version)
        String driverClass = "com.mysql.cj.jdbc.Driver";
        Class.forName(driverClass).getDeclaredConstructor().newInstance();

        // 2. Connect to Database
        Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/tnregister", "root", "Vihavaibhav1234");

        if (connection.isClosed()) {
            System.out.println("SQL connection failed!");
            return;
        } else {
            System.out.println("SQL connected successfully!");
        }

        // 3. Create Statement and Execute Query
        Statement statement = connection.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
        ResultSet resultSet = statement.executeQuery("SELECT * FROM customer");

        // 4. Get Metadata
        ResultSetMetaData metaData = resultSet.getMetaData();
        int totalColumns = metaData.getColumnCount();

        // 5. Move cursor to last row to count total rows
        resultSet.last();
        int totalRows = resultSet.getRow();
        resultSet.beforeFirst(); // Move back to start

        System.out.println("Total Rows: " + totalRows + " | Total Columns: " + totalColumns);

        // 6. Create 2D Array to store data
        String[][] loginData = new String[totalRows][totalColumns];

     
        

        // move to first record manually
        if (resultSet.next()) {
            resultSet.beforeFirst(); // reset again
        }

        // 6. Use FOR LOOP to go through all rows
        for (int i = 1; i <= totalRows; i++) {
            resultSet.absolute(i); // move cursor to the i-th row

            for (int col = 0; col < totalColumns; col++) {
                loginData[i - 1][col] = resultSet.getString(col + 1);
            }

           
            String password = "Selenium@123";
    		String confirmpassword = "Selenium@123";
    		
    		
    		WebDriver driver = new ChromeDriver();
    		driver.manage().window().maximize();
    		driver.get("https://tutorialsninja.com/demo");
    		driver.findElement(By.linkText("My Account")).click();
    		driver.findElement(By.linkText("Register")).click();
			driver.findElement(By.id("input-firstname")).sendKeys(resultSet.getString("first_name"));
    		driver.findElement(By.id("input-lastname")).sendKeys(resultSet.getString("last_name"));
    		driver.findElement(By.id("input-email")).sendKeys(emailWithDateTimeStamp());
    		driver.findElement(By.id("input-telephone")).sendKeys("123456789");
    		driver.findElement(By.id("input-password")).sendKeys(password);
    		driver.findElement(By.id("input-confirm")).sendKeys(confirmpassword);
    		
    		driver.findElement(By.name("agree")).click();
    		driver.findElement(By.cssSelector("input.btn.btn-primary")).click();
    		driver.close();
    		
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
