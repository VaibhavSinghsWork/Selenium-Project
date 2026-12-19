
package com.sauce.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    public void loginAndAddProduct() {

    		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();

        driver.findElement(
            By.id("add-to-cart-sauce-labs-backpack")
        ).click();

        driver.findElement(
            By.className("shopping_cart_link")
        ).click();
    }

    @Test(priority = 1)
    public void verifyCartPage() {

        loginAndAddProduct();

        String heading = driver.findElement(
            By.className("title")
        ).getText();

        Assert.assertEquals(heading, "Your Cart");

        System.out.println("Cart page verified");
    }

    @Test(priority = 2)
    public void verifyProductInCart() {

        loginAndAddProduct();

        String productName = driver.findElement(
            By.className("inventory_item_name")
        ).getText();

        Assert.assertEquals(
            productName,
            "Sauce Labs Backpack"
        );

        System.out.println("Product displayed in cart");
    }

    @Test(priority = 3)
    public void verifyRemoveProduct() {

        loginAndAddProduct();

        driver.findElement(
            By.id("remove-sauce-labs-backpack")
        ).click();

        int count = driver.findElements(
            By.className("cart_item")
        ).size();

        Assert.assertEquals(count, 0);

        System.out.println("Product removed from cart");
    }
}
