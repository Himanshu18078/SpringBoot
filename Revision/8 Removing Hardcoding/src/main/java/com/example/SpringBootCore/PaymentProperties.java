package com.example.SpringBootCore;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("payment-properties") // we can't write it in camel case
public class PaymentProperties {
    private String type;
    private int retryCount; //here the variable name is retryCount whereas in application.properties we have retry-count so the spring can do this for us also
    private boolean enabled;
    private int timeout;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(int retryCount) {
        this.retryCount = retryCount;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public int getTimeout() {
        return timeout;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }
}
/*
We can do something like this also to get the value from the application.properties with the help of @Value annotations
public class PaymentGateway {

    @Value("${paymentGateway.type: RazorPay}")
    private String type;

    @Value("${paymentGateway.retryCount:5}")
    private int retryCount;
 }
*/