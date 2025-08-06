package com.codewithhiru.store;

import org.springframework.stereotype.Component;

//@Component("paypal")
public class PayPalPaymentService implements PaymentService{

    @Override
    public void processPayment(double amount) {
        System.out.println("PayPal");
        System.out.println("Amount: " + amount);
    }
}
