package Srikanth_Package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Prac {
	
	WebDriver driver;
		
	
	@BeforeClass
	public void F5()
	
	{
		
		driver = new ChromeDriver();
				driver.get("https://www.instagram.com/");
		//driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
	}
	
	@Test
	public void f2()
	{
		
	//	driver.findElement(By.xpath("//html/body/div/div/div/div/div/div/div/div/div[2]/a")).click();
	//	driver.findElement(By.xpath("//*[text()='Instagram']")).click();
	//	driver.findElement(By.xpath("//html/body/div/div/div[2]/div/div/div/ul/li[12]")).click();
		//instagram username
		//driver.findElement(By.xpath("//html/body/div/div/div/div[2]/div/div/div/div/div/div/div/div/div/div[3]/div/div/div/div/div/div/div/div/div[2]/form/div/div/div/div/div/div/div//input[@name='email']")).click();
		driver.findElement(By.xpath("//html/body/div/div/div/div[2]/div/div/div/div/div/div/div/div/div/div[3]/div/div/div/div/div/div/div/div/div[2]/form/div/div/div/div/div/div/div//input[@name='email']")).sendKeys("srikanth@gmial.com");
	
	}

}
