package Prasanthi;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new FirefoxDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.findElement(By.id("checkBoxOption2")).click();
		
			String s=driver.findElement(By.xpath("//label[@for='benz']")).getText();
			System.out.println(s);
			WebElement dd=driver.findElement(By.id("dropdown-class-example"));
			Select delmt=new Select(dd);
			delmt.selectByVisibleText(s);
			driver.findElement(By.id("name")).sendKeys(s);
			driver.findElement(By.id("alertbtn")).click();
			String a=driver.switchTo().alert().getText();
			System.out.println(a);
			if(a.contains(s)) {
			
				System.out.println(s +"is present in the alert");
		}
			driver.switchTo().alert().accept();
	}
	
}
