package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
	WebDriver driver;
	By searchBox = By.xpath("//input[@id=\"twotabsearchtextbox\"]");
	By searchBtn = By.xpath("//input[@id=\"nav-search-submit-button\"]");
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void searchProduct(String product) {
		driver.findElement(searchBox).sendKeys(product);
		driver.findElement(searchBtn).click();
	}

}
