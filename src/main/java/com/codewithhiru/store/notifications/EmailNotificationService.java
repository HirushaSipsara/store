package com.codewithhiru.store.notifications;

import org.springframework.stereotype.Service;

@Service("email2")
public class EmailNotificationService implements NotificationService {
    @Override
    public void send(String message){
        System.out.println("Sending Email: "+ message);
    }
}
