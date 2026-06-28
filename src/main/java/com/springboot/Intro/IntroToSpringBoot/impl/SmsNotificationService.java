package com.springboot.Intro.IntroToSpringBoot.impl;

import com.springboot.Intro.IntroToSpringBoot.NotificationService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@Qualifier("smsNotif")
@ConditionalOnProperty(name = "notification.status",havingValue = "sms")
public class SmsNotificationService implements NotificationService {
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending Sms"+message);
    }
    @PostConstruct
    public void init()
    {
        System.out.println("After bean is created and instantiated in sms notification service");
    }
    @PreDestroy
    public void beforeDestroy()
    {
        System.out.println("Before destroy in sms notification service");
    }
}
