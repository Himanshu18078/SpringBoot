package org.example;

import org.example.notification.EmailService;
import org.example.notification.SmsService;

public class Main {
    static void main() {
        OrderService orderService = new OrderService();
        orderService.setNotificationService(new EmailService());
        orderService.placeOrder();
    }
}
