package Prasanthi;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub;
		WebDriver driver=new ChromeDriver();
		driver.get("http://spicejet.com");
		Assert.assertTrue(driver.findElement(By.cssSelector("[data-testid='one-way-radio-button']")).isSelected());	
		if(driver.findElement(By.cssSelector("[data-testid='return-date-dropdown-label-test-id']")).getDomAttribute("Style").contains("238")) {
			Assert.assertTrue(true);
			System.out.println("Its disabled");
		}
		else {
			Assert.assertTrue(false);
		}
	
		}
	
	}


