
package com.main;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class PaymentTest {

    @BeforeClass
    public void beforeClass() {
        System.out.println("Payment Test Execution Started");
    }

    @Test
    public void testInsufficientAmount() {
    }

    @Test
    public void testPaymentWithoutLogin() {
    }

    @Test
    public void testSuccessfulPayment() {
    }

    @AfterClass
    public void afterClass() {
        System.out.println("Payment Test Execution Completed");
    }
}
