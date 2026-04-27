package CSSselectorsXpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		
		
		
//		Absolute Xpath
//		driver.findElement(By.xpath("/html/body/div[1]/header/div/div[1]/div[2]/div/form/div[2]/div[1]/input")).sendKeys("Fridge");
		
//		 Relative XPath 
		
		driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).sendKeys(" headphones bluetooth wireless");
    	driver.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]")).click();  	
		driver.findElement(By.xpath("//*[@id=\"anonCarousel5\"]/ol/li[1]/div/div/div[2]/div/div[1]/a/span/span[2]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"add-to-cart-button\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"sc-buy-box-ptc-button\"]/span/input")).click();
		driver.findElement(By.id("ap_email_login")).sendKeys("narsimhareddy688@gmail.com");
		driver.findElement(By.className("a-button-input")).click();
		driver.findElement(By.name("password")).sendKeys("rEDDYDIPLOMA");
		driver.findElement(By.cssSelector("input#signInSubmit")).click();
		
		
//		driver.findElement(By.id("auth-signin-button")).click();
		driver.findElement(By.xpath("//*[@id=\"pp-KFmlNZ-170\"]")).click();
		driver.close();

		
		
		
		
		
	

	}

}
