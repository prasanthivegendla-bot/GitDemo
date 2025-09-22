package Prasanthi;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;


public class AssignmentJavaScript {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new FirefoxDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		int rowCount=driver.findElements(By.xpath("//table[@name='courses']/tbody/tr/th")).size();
		System.out.println("Number of Rows"+ rowCount);
		List<WebElement> data=driver.findElements(By.xpath("//table[@name='courses']/tbody/tr"));
		int columnCount=data.size();
		System.out.println("Number of Columns"+ (columnCount-1));
		System.out.println(data.get(2).getText());
	}
}
