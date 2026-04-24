package FirstMavenClass;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class Flipkart {

	public static void main(String[] args) {
		
		
		
		//ChromeDriver driver =new ChromeDriver();
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		String act_title = driver.getTitle();
		
		System.out.println(act_title);			
		if(act_title.equals("Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!"))
		{
		System.out.println(" Test Passed");
		} 
		else 
	
		{
			System.out.println(" Test Failed");
		}
		
   driver.close();
	}

}
