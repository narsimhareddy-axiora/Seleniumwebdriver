package saucedemoExample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;



public class saucedemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(3000);
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		Thread.sleep(3000);
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		
		driver.findElement(By.id("login-button")).click();
		
		
		driver.findElement(By.id("item_4_img_link")).click();
		driver.findElement(By.name("add-to-cart")).click();
		
	   driver.findElement(By.className("shopping_cart_badge")).click();
	   driver.findElement(By.name("checkout")).click();
	   Thread.sleep(3000);
	   driver.findElement(By.id("first-name")).sendKeys("Narsimha");
	   Thread.sleep(3000);
	   driver.findElement(By.id("last-name")).sendKeys("Reddy");
	   Thread.sleep(3000);
	   driver.findElement(By.id("postal-code")).sendKeys("500092");
	   
   driver.findElement(By.id("continue")).click();
   
   
   
         driver.findElement(By.id("finish")).click();
     driver.quit(); 
	}

}
