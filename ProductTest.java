
package com.main;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest {

    // Display Products

    @Test
    public void displayProducts() {

        EcommerceApplication app = new EcommerceApplication();

        Assert.assertEquals(app.displayProducts().length, 5);
    }

    // Search Existing Product

    @Test
    public void searchExistingProduct() {

        EcommerceApplication app = new EcommerceApplication();

        Assert.assertNotNull(app.searchProduct("Laptop"));
    }

    // Search Invalid Product

    @Test
    public void searchInvalidProduct() {

        EcommerceApplication app = new EcommerceApplication();

        Assert.assertNull(app.searchProduct("Tablet"));
    }

    // Search Product Without Case Sensitivity

    @Test
    public void searchProductCaseInsensitive() {

        EcommerceApplication app = new EcommerceApplication();

        Assert.assertNotNull(app.searchProduct("mobile"));
    }

    // Add Product to Cart

    @Test
    public void addProductToCart() {

        EcommerceApplication app = new EcommerceApplication();

        app.registration("Durva", "1234");
        app.login("Durva", "1234");

        Assert.assertTrue(app.addToCart("Laptop"));
    }
}

