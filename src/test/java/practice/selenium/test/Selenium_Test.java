package practice.selenium.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Selenium_Test {
	public WebDriver driver;
	@BeforeMethod
	public void beforeMethod() {
	System.out.println("Before Method");
	}
	@AfterMethod
	public void afterMethod() {
	System.out.println("After Method");
	}
	@BeforeClass
	public void beforeClass() {
	System.out.println("Before Class");
	}
	@AfterClass
	public void afterClass() {
	System.out.println("After Class");
	}
	@BeforeTest
	void beforTest() {
		System.out.println("Before Test");
	//System.setProperty("webdriver.chrome.driver", "C:\\Users\\HP\\eclipse-workspace\\PracticeSelenium\\Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://google.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5));
		driver.manage().window().maximize();
		
	}
	@Test
	void testTitle() {
		System.out.println("Test");
		String actualtitle = driver.getTitle();
		String expectedTitle = "Google";
		Assert.assertEquals(actualtitle, expectedTitle);
		
	}
	@AfterTest
	void tearDown() {
		System.out.println("After Test");
		driver.quit();
	}
	@BeforeSuite
	public void beforeSuite() {
	System.out.println("Before Suite");
	}
	@AfterSuite
	public void afterSuite() {
	System.out.println("After Suite");
	}
	

}
