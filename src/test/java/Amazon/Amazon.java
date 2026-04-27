package Amazon;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class Amazon {

	public static void main(String[] args) throws InterruptedException {

           WebDriver driver =new ChromeDriver();
           
      driver.get("https://www.amazon.in/");
      driver.manage().window().maximize();
      
      Thread.sleep(3000);
      
    driver.findElement(By.id("twotabsearchtextbox")).sendKeys("i phone 15 pro phone");
    driver.findElement(By.id("nav-search-submit-button")).click();
    driver.findElement(By.id("a-autoid-1-announce")).click();
    driver.findElement(By.id("nav-cart-count-container")).click();
    driver.findElement(By.name("proceedToRetailCheckout")).click();
    
          
      
     
}
}
