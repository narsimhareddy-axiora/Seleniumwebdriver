package CSSselectorsXpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class nopcommerce {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
			
      driver.manage().window().maximize();
      driver.get("https://client-demo.nop-station.com/");
      
      
//       tag id
      
//      driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("I phone 15pro");
//      driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("I phone 15 pro");
      
//      tag class  
      
//      driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("T-shirt");
//      driver.findElement(By.cssSelector(".search-box-text")).sendKeys("T-shirt");
      
      
//      tag attribute
      
      
//      driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("Books");
      
//      driver.findElement(By.cssSelector("[placeholder='Search store']")).sendKeys("Books");
      
      
//      tag class attribute
      
//      driver.findElement(By.cssSelector("input.search-box-text[name='q']")).sendKeys("mobile");
        driver.findElement(By.cssSelector(".search-box-text[name='q']")).sendKeys("mobile");
      
      
     driver.close();     
      
      
	}

}
