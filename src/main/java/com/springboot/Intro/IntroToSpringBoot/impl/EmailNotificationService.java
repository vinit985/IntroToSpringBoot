package com.springboot.Intro.IntroToSpringBoot.impl;

import com.springboot.Intro.IntroToSpringBoot.NotificationService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary
@Component
@Qualifier("emailNotif")
@ConditionalOnProperty(name = "notification.status",havingValue = "email")
public class EmailNotificationService implements NotificationService {
    public void sendMessage(String message) {
        System.out.println("Sending email"+message);
    }
    @PostConstruct
    public void init()
    {
        System.out.println("After bean is created and instantiated in email notification service");
    }
    @PreDestroy
    public void beforeDestroy()
    {
        System.out.println("Before destroy in email notification service");
    }
}
