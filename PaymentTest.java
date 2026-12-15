
package com.main;

import org.testng.Assert;
import org.testng.annotations.Test;

public class PaymentTest {

    // Successful Payment

    @Test
    public void validPayment() {

        EcommerceApplication app = new EcommerceApplication();

        app.registration("Durva", "1234");
        app.login("Durva", "1234");
        app.addToCart("Laptop");

        Assert.assertTrue(app.payment(50000));

        System.out.println("Payment Successful");
    }

    // Payment With Insufficient Amount

    @Test
    public void invalidPayment() {

        EcommerceApplication app = new EcommerceApplication();

        app.registration("Durva", "1234");
        app.login("Durva", "1234");
        app.addToCart("Laptop");

        Assert.assertFalse(app.payment(1000));

        System.out.println("Insufficient Amount Test Passed");
    }

    // Payment Without Login

    @Test
    public void paymentWithoutLogin() {

        EcommerceApplication app = new EcommerceApplication();

        Assert.assertFalse(app.payment(50000));

        System.out.println("Payment Without Login Test Passed");
    }
}
