package Prasanthi;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String user="rahul";
		String pwd=getpwd(driver);
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys(user);
		driver.findElement(By.name("inputPassword")).sendKeys(pwd);
		driver.findElement(By.className("signInBtn")).click();
		Thread.sleep(2000L);
		//System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		String msg=driver.findElement(By.xpath("//div[@class='login-container']/h2")).getText();
		Assert.assertEquals(msg, "Hello "+user+",");
		System.out.println(msg);
		System.out.println(driver.findElement(By.xpath("//div[@class='login-container']/h1")).getText());
		driver.findElement(By.xpath("//button[text()='Log Out']")).click();
		driver.close();
	}
	//Extract pwd from the given string -Please use temporary password 'rahulshettyacademy' to Login.
	public static String getpwd(WebDriver driver) throws InterruptedException {
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000);
		Assert.assertEquals(driver.findElement(By.xpath("//h2[text()='Forgot password']")).getText(),"Forgot password");
		//driver.findElement(By.cssSelector("input[placeholder='Name']")).sendKeys("rahul");
		//driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("rahul@gmail.com");
		//driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("9893089330");
		driver.findElement(By.xpath("//button[contains(@class,'pwd')]")).click();
		
		String emsg=driver.findElement(By.xpath("//p[@class='infoMsg']")).getText();
		System.out.println(emsg);
		String[] pwd=emsg.split("'");
		for(String s:pwd) {
			System.out.println(s.trim());
		}
		return pwd[1];
	}

}
