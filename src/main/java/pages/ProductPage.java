package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
	WebDriver driver;
	By addToCart = By.xpath("//div[@data-csa-c-content-id=\"ax-atc-EUIC_AddToCart_Search-content\"]");
	public ProductPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void addToCart() {
		driver.findElements(addToCart).get(0).click();
	}

}
