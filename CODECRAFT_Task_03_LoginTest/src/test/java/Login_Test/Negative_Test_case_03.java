package Login_Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Negative_Test_case_03 {
	
public static void main(String[] args) throws InterruptedException {
		
		String key = "Webdriver.chrome.driver";
		String value = "./Drivers/chromedriver.exe";
		System.setProperty(key, value);
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		// Negative Test Case - login with Empty Username & Password
		
		WebElement username = driver.findElement(By.xpath("//input[@id='user-name']"));
		username.sendKeys("");
		Thread.sleep(2000);
		
		WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
		password.sendKeys("");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		
		WebElement error_massage = driver.findElement(By.xpath("//h3[normalize-space()='Epic sadface: Username is required']"));
		System.out.println(error_massage.getText());
		
	
	}

}
