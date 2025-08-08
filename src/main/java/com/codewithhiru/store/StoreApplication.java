package com.codewithhiru.store;

import com.codewithhiru.store.usernotifications.User;
import com.codewithhiru.store.usernotifications.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StoreApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
        var userService = context.getBean(UserService.class);
        userService.registerUser(new User(1L, "Hiru", "hiru@email.com", "2004zipza"));
        userService.registerUser(new User(1L, "Hiru", "hiru@email.com", "2004zipza"));
//        var resource =  context.getBean(HeavyResource.class);
//        ConfigurableApplicationContext context = SpringApplication.run(StoreApplication.class, args);
//        var orderService = context.getBean(OrderService.class);
//        var orderService2 = context.getBean(OrderService.class);
//        orderService.placeOrder();
//        context.close();

//        var orderService = new OrderService();
//        orderService.setPaymentService(new PayPalPaymentService());

//        var orderService = new OrderService(new PayPalPaymentService());
//        orderService.placeOrder();
    }

}
