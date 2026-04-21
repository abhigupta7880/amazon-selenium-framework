package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
	
	WebDriver driver;
	By cartText = By.xpath("//a[@id=\"nav-cart\"]");
	SearchPage searchItems = new SearchPage(driver);
	public CartPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public boolean isProductAdded() {
		driver.findElement(cartText).click();
		return driver.findElements(searchItems.products).get(0).isDisplayed();
	} 

}
