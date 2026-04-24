package saucedemoExample;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class saucoElements {

   
	public static void main(String[] args) throws InterruptedException {
		
		
     WebDriver driver = new ChromeDriver();
     
     driver.manage().window().maximize();
     driver.get("https://www.saucedemo.com/");
     
     driver.findElement(By.id("user-name")).sendKeys("standard_user");
     driver.findElement(By.id("password")).sendKeys("secret_sauce");
     driver.findElement(By.id("login-button")).click();



	
}
}