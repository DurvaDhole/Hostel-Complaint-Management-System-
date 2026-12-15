
package com.main;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest {

    // Logout After Login

    @Test
    public void logoutAfterLogin() {

        EcommerceApplication app = new EcommerceApplication();

        app.registration("Durva", "1234");
        app.login("Durva", "1234");

        Assert.assertTrue(app.logout());

        System.out.println("Logout Successful");
    }

    // Logout Without Login

    @Test
    public void logoutWithoutLogin() {

        EcommerceApplication app = new EcommerceApplication();

        Assert.assertFalse(app.logout());

        System.out.println("Logout Without Login Test Passed");
    }

    // Check Login Status After Logout

    @Test
    public void checkLoginStatusAfterLogout() {

        EcommerceApplication app = new EcommerceApplication();

        app.registration("Durva", "1234");
        app.login("Durva", "1234");
        app.logout();

        Assert.assertFalse(app.isLoggedIn());

        System.out.println("Login Status After Logout Verified");
    }

    // Login Again After Logout

    @Test
    public void loginAgainAfterLogout() {

        EcommerceApplication app = new EcommerceApplication();

        app.registration("Durva", "1234");
        app.login("Durva", "1234");
        app.logout();

        Assert.assertTrue(app.login("Durva", "1234"));

        System.out.println("Login Again After Logout Successful");
    }
}
