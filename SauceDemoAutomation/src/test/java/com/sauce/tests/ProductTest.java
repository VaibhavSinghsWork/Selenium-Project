package com.sauce.tests;





import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest{

	public void login() {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}
	
	@Test(priority = 1)
	public void verifyProductCards() {
		login();
		List<WebElement> products= driver.findElements(
				By.className("inventory_item")
				);
		System.out.println("Total products :"+ products.size());
		
		Assert.assertTrue(products.size()>0, 
				"No products are displayed");
	}
	
	@Test(priority = 2)
	public void verifyProductNames() {
		login();
		List<WebElement>productNames= driver.findElements(
				By.className("inventory_item_name"));
		
		for(WebElement product: productNames) {
			System.out.println("Products names is "+ product.getText()
			);
		}
		
		Assert.assertTrue(productNames.size() > 0,
	            "Product names not displayed");
	}
	
	@Test(priority = 3)
	public void verifyProductPrices() {
		login();
		List<WebElement>prices= driver.findElements(
				 By.className("inventory_item_price")
        );
		
		for(WebElement price: prices) {
			System.out.println(
	                "Product Price: " + price.getText()
	            );
		}
		
		Assert.assertTrue(
	            prices.size() > 0,
	            "Product prices not displayed"
	        );
		
	}
	
	@Test(priority = 4)
	public void addProductToCart() {
		login();
		driver.findElement(
				By.id("add-to-cart-sauce-labs-backpack")).click();
		
		String CartCount= driver.findElement(
				By.className("shopping_cart_badge")).getText() ;
		
		Assert.assertEquals(
				CartCount,
				"1",
				"Product not added to cart"
				);
		
		  System.out.println("Product added to cart");
		
		
	}
	
//    @Test(priority = 4)
//    public void addProductToCart() {
//
//        login();
//
//        driver.findElement(
//            By.id("add-to-cart-sauce-labs-backpack")
//        ).click();
//
//        String cartCount = driver.findElement(
//            By.className("shopping_cart_badge")
//        ).getText();
//
//        Assert.assertEquals(
//            cartCount,
//            "1",
//            "Product not added to cart"
//        );
//
//        System.out.println("Product added to cart");
//    }
	
}
