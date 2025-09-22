package Prasanthi;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentAutoSuggestiveDropDowns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("autocomplete")).sendKeys("un");
		//WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@id='ui-id-1']")));
		List<WebElement> dd=driver.findElements(By.xpath("//ul[@id='ui-id-1']/li"));
		for(WebElement e:dd) {
			if(e.getText().toString().contentEquals("Reunion")) {
				e.click();
				break;
			}
		}
			
	}

}
