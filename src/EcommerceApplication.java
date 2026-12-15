
package com.main;

public class EcommerceApplication {

    private User user;
    private boolean registered = false;
    private boolean loggedIn = false;
    private boolean paymentDone = false;

    private Payment payment;

    private Product[] products = {
        new Product(101, "Laptop", 50000),
        new Product(102, "Mobile", 20000),
        new Product(103, "Headphones", 2000),
        new Product(104, "Keyboard", 1500),
        new Product(105, "Mouse", 500)
    };

    private Product selectedProduct;

    public boolean registration(String username, String password) {

        if (username == null || username.isEmpty()
                || password == null || password.isEmpty()) {
            return false;
        }

        user = new User(username, password);
        registered = true;

        return true;
    }

    public boolean login(String username, String password) {

        if (registered && user.getUsername().equals(username)
                && user.getPassword().equals(password)) {

            loggedIn = true;
            return true;
        }

        return false;
    }

    public Product[] displayProducts() {
        return products;
    }

    public Product searchProduct(String name) {

        if (name == null) {
            return null;
        }

        for (Product product : products) {

            if (product.getProductName().equalsIgnoreCase(name)) {
                return product;
            }
        }

        return null;
    }

    public boolean addToCart(String name) {

        if (!loggedIn) {
            return false;
        }

        selectedProduct = searchProduct(name);

        return selectedProduct != null;
    }

    public boolean payment(double amount) {

        if (!loggedIn || selectedProduct == null
                || amount < selectedProduct.getPrice()) {
            return false;
        }

        payment = new Payment(amount, true);
        paymentDone = true;

        return true;
    }

    public Payment getPayment() {
        return payment;
    }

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
