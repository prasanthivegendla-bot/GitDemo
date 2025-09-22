package Prasanthi;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AssignmentWaits {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new FirefoxDriver();
		//String[] items= {"ihone"};
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		Thread.sleep(3000);
		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.id("password")).sendKeys("learning");
		driver.findElement(By.cssSelector(".customradio:nth-child(2)")).click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofMillis(7000));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("okayBtn")));

		driver.findElement(By.id("okayBtn")).click();
		WebElement dd=driver.findElement(By.cssSelector("select[class='form-control']"));
		Select s=new Select(dd);
		s.selectByVisibleText("Consultant");
		driver.findElement(By.cssSelector("input[id='terms']")).click();
		driver.findElement(By.id("signInBtn")).click();
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.partialLinkText("Checkout")));
		List<WebElement> options=driver.findElements(By.cssSelector("div[class='card h-100']"));
		for(int i=0;i<options.size();i++) {
			options.get(i).click();
		}
		driver.findElement(By.partialLinkText("Checkout")).click();
	}
	

}
