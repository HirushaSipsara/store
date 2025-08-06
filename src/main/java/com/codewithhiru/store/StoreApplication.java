package com.codewithhiru.store;

import com.codewithhiru.store.notifications.NotificationManager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StoreApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
//        var resource =  context.getBean(HeavyResource.class);
        var orderService = context.getBean(OrderService.class);
        orderService.placeOrder();

//        var orderService = new OrderService();
//        orderService.setPaymentService(new PayPalPaymentService());

//        var orderService = new OrderService(new PayPalPaymentService());
//        orderService.placeOrder();
    }

}
