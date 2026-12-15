
package com.main;

public class EcommerceApplication {

    private User user;
    private boolean registered = false;
    private boolean loggedIn = false;
    private boolean paymentDone = false;

    private Product[] products = {
        new Product(101, "Laptop", 50000),
        new Product(102, "Mobile", 20000),
        new Product(103, "Headphones", 2000),
        new Product(104, "Keyboard", 1500),
        new Product(105, "Mouse", 500)
    };

    private Product selectedProduct;

    // Registration
    public boolean registration(String username, String password) {

        if (username == null || password == null ||
            username.isEmpty() || password.isEmpty()) {
            return false;
        }

        user = new User(username, password);
        registered = true;

        return true;
    }

    // Login
    public boolean login(String username, String password) {

        if (registered && username != null && password != null &&
            user.getUsername().equals(username) &&
            user.getPassword().equals(password)) {

            loggedIn = true;
            return true;
        }

        return false;
    }

    // Display Products
    public Product[] displayProducts() {
        return products;
    }

    // Search Product
    public Product searchProduct(String name) {

        if (name == null) {
            return null;
        }

        for (int i = 0; i < products.length; i++) {

            if (products[i].getProductName().equalsIgnoreCase(name)) {
                return products[i];
            }
        }

        return null;
    }

    // Add Product to Cart
    public boolean addToCart(String name) {

        if (!loggedIn) {
            return false;
        }

        selectedProduct = searchProduct(name);

        return selectedProduct != null;
    }

    // Payment
    public boolean payment(double amount) {

        if (loggedIn && selectedProduct != null &&
            amount >= selectedProduct.getPrice()) {

            paymentDone = true;
            return true;
        }

        return false;
    }

    // Logout
    public boolean logout() {

        if (loggedIn) {

            loggedIn = false;
            selectedProduct = null;

            return true;
        }

        return false;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    public boolean isPaymentDone() {
        return paymentDone;
    }
}
