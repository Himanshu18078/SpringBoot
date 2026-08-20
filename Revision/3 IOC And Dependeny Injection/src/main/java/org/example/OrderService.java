package org.example;

import org.example.notification.EmailService;
import org.example.notification.NotificationService;
import org.example.notification.PopUpService;
import org.example.notification.SmsService;

import java.security.PublicKey;

public class OrderService {
    NotificationService notificationService;
//    Argument-Constructor
    public OrderService(NotificationService notificationService){
        this.notificationService = notificationService;
    }

    //    No-Argument Constructor
    public OrderService(){

    }
    public void placeOrder(){
        System.out.println("Order Placed");
        notificationService.sendNotification();
    }
    // Getter and Setters
    public NotificationService getNotificationService() {
        return notificationService;
    }

    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
}
