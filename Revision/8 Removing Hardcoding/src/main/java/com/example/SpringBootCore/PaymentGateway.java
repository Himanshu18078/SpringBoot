package com.example.SpringBootCore;

import org.springframework.stereotype.Component;


@Component
public class PaymentGateway {
    private final PaymentProperties paymentProperties;

    public PaymentGateway(PaymentProperties paymentProperties){
        this.paymentProperties = paymentProperties;
    }

    public String getType(){
        return paymentProperties.getType();
    }
    public int getRetryCount() {
        return paymentProperties.getRetryCount();
    }
    public boolean isEnabled() {
        return paymentProperties.isEnabled();
    }
    public int getTimeout() {
        return paymentProperties.getTimeout();
    }

    public void print(){
        System.out.println(this.getType());
        System.out.println(this.isEnabled());
        System.out.println(this.getRetryCount());
        System.out.println(this.getTimeout());
    }
}