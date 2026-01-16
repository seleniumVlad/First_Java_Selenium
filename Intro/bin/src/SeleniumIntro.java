import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumIntro {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		// Write code here

		
		
		//System.setProperty("webdriver.chrome.driver", "/Users/vladimir/Documents/Chromedriver.ext");
		//System.setProperty("webdriver.gecko.driver", "/Users/vladimir/Documents/Chromedriver.ext");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); //wait 5 sec globally
		String password = getPassword(driver);		//generates dynamic password
		//go back to Login
		driver.findElement(By.xpath("//*[@id='container']/div[1]/form/div/button[1]")).click();
		//Username
		driver.findElement(By.id("inputUsername")).sendKeys("Tim");
		//Password
		driver.findElement(By.name("inputPassword")).sendKeys(password);	//dynamic password
		//Login
		//driver.findElement(By.className("signInBtn")).click();
		//print & validate error
		//System.out.println(driver.findElement(By.cssSelector("tag.error")).getText());
		//forgot password
		Thread.sleep(2000); //sleep or wait 2 seconds
			
		driver.close();
		
	}//methods goes here
	public static String getPassword(WebDriver driver) throws InterruptedException { //creates function
		//define parameters 'WebDriver' and include parameter 'driver'
		//inside method - sending 'driver' as input to be used in this method
		
		//driver.findElement(By.linkText("Forgot your password?")).click();
		//click forget your password link
		driver.findElement(By.xpath("//*[@id='container']/div[2]/form/div[2]/a")).click();
		Thread.sleep(3000);
		//reset login btn
		driver.findElement(By.xpath("//*[@id=\'container\']/div[1]/form/div/button[2]")).click();
		String passwordText = driver.findElement(By.cssSelector("form p")).getText();
		String[] passwordArray = passwordText.split("'");
		//passwordArray[0];	//text: "Please use temporary password"
		//passwordArray[1];	//text where it splits: rahulshettyacademy' to Login
		String actualPassword = passwordArray[1].split("'")[0];	//split text: rahulshettyacademy' to Login| extract index 0-rahulshettyacademy
		//passwordArray[0]; 	// rahulshettyacademy
		//passwordArray[1]; 	// text: to Login
		return actualPassword;	
	}
	
}
