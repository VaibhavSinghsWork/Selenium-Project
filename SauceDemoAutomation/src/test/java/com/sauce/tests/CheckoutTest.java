
package com.sauce.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    public void proceedToCheckout() {

    		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();


        driver.findElement(
            By.id("add-to-cart-sauce-labs-backpack")
        ).click();

        driver.findElement(
            By.className("shopping_cart_link")
        ).click();

        driver.findElement(
            By.id("checkout")
        ).click();
    }

    public void enterCustomerDetails() {

        driver.findElement(By.id("first-name"))
              .sendKeys("Rahul");

        driver.findElement(By.id("last-name"))
              .sendKeys("Sharma");

        driver.findElement(By.id("postal-code"))
              .sendKeys("400001");

        driver.findElement(
            By.id("continue")
        ).click();
    }

    @Test(priority = 1)
    public void verifyCheckoutPage() {

        proceedToCheckout();

        String heading = driver.findElement(
            By.className("title")
        ).getText();

        Assert.assertEquals(
            heading,
            "Checkout: Your Information"
        );

        System.out.println("Checkout page verified");
    }

    @Test(priority = 2)
    public void verifyCustomerDetails() {

        proceedToCheckout();

        enterCustomerDetails();

        String heading = driver.findElement(
            By.className("title")
        ).getText();

        Assert.assertEquals(
            heading,
            "Checkout: Overview"
        );

        System.out.println("Customer details submitted");
    }

    @Test(priority = 3)
    public void verifyOrderCompletion() {

        proceedToCheckout();

        enterCustomerDetails();

        driver.findElement(
            By.id("finish")
        ).click();

        String message = driver.findElement(
            By.className("complete-header")
        ).getText();

        Assert.assertEquals(
            message,
            "Thank you for your order!"
        );

        System.out.println("Order completed successfully");
    }
}
