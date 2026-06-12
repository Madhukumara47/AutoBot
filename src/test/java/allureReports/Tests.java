package allureReports;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Tests {

	WebDriver driver;
	
	@BeforeClass
	public void setup()
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.nopcommerce.com/en");
		driver.manage().window().maximize();
	}
	
	@Test(priority = 1)
	public void logoPresence()
	{
		boolean disstatus=driver.findElement(By.xpath("//img[@title='nopCommerce'])")).isDisplayed();
		Assert.assertEquals(disstatus, true);
	}
	
	@Test(priority = 2)
	public void loginTest()
	{
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Username")).sendKeys("pavanoltraining@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Test@123");
		driver.findElement(By.xpath("(//input[@class='btn blue-button'])[2]")).click();
		
		Assert.assertEquals(driver.getTitle(), "nopCommerce demo store123");
	}
	@Test(priority = 3)
	public void registrationTest()
	{
		throw new SkipException("Skipping this test");
	}
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}
}
