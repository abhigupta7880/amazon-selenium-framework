package practice.selenium.test;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchPage;

public class AmazonTest extends BaseTest {
	
	@Test
	public void testAddToCart() {
		HomePage home = new HomePage(driver);
		home.searchProduct("laptop");
		
		String title = driver.getTitle();
		Assert.assertTrue(title.toLowerCase().contains("laptop"),"Search result not displayed correctly");
		
		SearchPage search = new SearchPage(driver);
		search.clickFirstProduct();
		
		// Switch tab
		for(String tab : driver.getWindowHandles()) {
			driver.switchTo().window(tab);
		}
		
		ProductPage product = new ProductPage(driver);
		product.addToCart();
		
		CartPage cart = new CartPage(driver);
		Assert.assertTrue(cart.isProductAdded(), "Product not added to cart");
	}
	
	@Test
	public void testSearch() {
		HomePage home = new HomePage(driver);
		home.searchProduct("mobile");
		
		Assert.assertTrue(driver.getTitle().contains("mobile"));
	}
	
	// data driver approach
	@DataProvider(name = "searchData")
	public Object[][] data(){
		return new Object[][] {
			{"laptop"},
			{"mobile"},
			{"headphones"}
		};
	}
	
	@Test(dataProvider = "searchData")
	public void testMultipleSearch(String product) {
		HomePage home = new HomePage(driver);
		home.searchProduct(product);
		
		Assert.assertTrue(driver.getTitle().toLowerCase().contains(product));
	}
	

}
