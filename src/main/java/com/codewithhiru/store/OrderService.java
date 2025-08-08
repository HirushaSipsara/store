package com.codewithhiru.store;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//@Component //@Service
public class OrderService {
    private PaymentService paymentService;

//    public OrderService(PaymentService paymentService, int x) {}
//
//    @Autowired

//    public OrderService(@Qualifier("stripe") PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }
public OrderService(PaymentService paymentService) {
    this.paymentService = paymentService;
    System.out.println("Order Service Created");
}

@PreDestroy
public void cleanup(){
    System.out.println("OrderService PreDestroy");
}

@PostConstruct
public void init(){
    System.out.println("OrderService PostConstruct");
}

public void placeOrder(){
        paymentService.processPayment( 10);
    }

//    public void setPaymentService(PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }
}
