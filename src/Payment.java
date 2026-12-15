
package com.main;

public class Payment {

    private double amount;
    private boolean paymentSuccessful;

    public Payment(double amount, boolean paymentSuccessful) {
        this.amount = amount;
        this.paymentSuccessful = paymentSuccessful;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isPaymentSuccessful() {
        return paymentSuccessful;
    }
}
