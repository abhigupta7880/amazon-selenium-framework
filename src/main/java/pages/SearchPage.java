package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage {
	
	WebDriver driver;
	 By products = By.xpath("//div[@role=\"listitem\"]");
	 
	 public SearchPage(WebDriver driver) {
		 this.driver=driver;
	 }
	 
	 public void clickFirstProduct() {
		 driver.findElements(products).get(0).click();
	 }

}
