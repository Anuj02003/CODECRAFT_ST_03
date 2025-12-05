package Login_Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Negative_Test_Case_02 {
	
	
public static void main(String[] args) throws InterruptedException {
		
		String key = "Webdriver.chrome.driver";
		String value = "./Drivers/chromedriver.exe";
		System.setProperty(key, value);
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		// Positive Test Case - login with Invalid Password
		
		WebElement username = driver.findElement(By.xpath("//input[@id='user-name']"));
		username.sendKeys("locked_out_user");
		Thread.sleep(2000);
		
		WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
		password.sendKeys("SC Task");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		
		WebElement invalid_password = driver.findElement(By.xpath("//h3[contains(text(),'Epic sadface: Username and password do not match any user in this service')]"));
		System.out.println(invalid_password.getText());
		
	
	}

}
