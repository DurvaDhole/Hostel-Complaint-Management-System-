
package com.main;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginRegistrationTest {

    // Registration Tests

    @Test
    public void validRegistration() {

        EcommerceApplication app = new EcommerceApplication();

        Assert.assertTrue(app.registration("Durva", "1234"));

        System.out.println("Registration Successful");
    }

    @Test
    public void registrationWithEmptyUsername() {

        EcommerceApplication app = new EcommerceApplication();

        Assert.assertFalse(app.registration("", "1234"));

        System.out.println("Empty Username Test Passed");
    }

    @Test
    public void registrationWithEmptyPassword() {

        EcommerceApplication app = new EcommerceApplication();

        Assert.assertFalse(app.registration("Durva", ""));

        System.out.println("Empty Password Test Passed");
    }

    @Test
    public void registrationWithEmptyDetails() {

        EcommerceApplication app = new EcommerceApplication();

        Assert.assertFalse(app.registration("", ""));

        System.out.println("Empty Details Test Passed");
    }

    // Login Tests

    @Test
    public void validLogin() {

        EcommerceApplication app = new EcommerceApplication();

        app.registration("Durva", "1234");

        Assert.assertTrue(app.login("Durva", "1234"));

        System.out.println("Login Successful");
    }

    @Test
    public void loginWithWrongPassword() {

        EcommerceApplication app = new EcommerceApplication();

        app.registration("Durva", "1234");

        Assert.assertFalse(app.login("Durva", "5678"));

        System.out.println("Wrong Password Test Passed");
    }

    @Test
    public void loginWithWrongUsername() {

        EcommerceApplication app = new EcommerceApplication();

        app.registration("Durva", "1234");

        Assert.assertFalse(app.login("Rahul", "1234"));

        System.out.println("Wrong Username Test Passed");
    }

    @Test
    public void loginWithoutRegistration() {

        EcommerceApplication app = new EcommerceApplication();

        Assert.assertFalse(app.login("Durva", "1234"));

        System.out.println("Login Without Registration Test Passed");
    }
}
