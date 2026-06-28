package com.springboot.Intro.IntroToSpringBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IntroToSpringBootApplication implements CommandLineRunner {

//    Field Injection : THis is not recommended way to inject dependency
//    @Autowired
//    @Qualifier("smsNotif")
    private final NotificationService notificationServiceObj;
   /* public IntroToSpringBootApplication(@Qualifier("emailNotif") NotificationService notificationServiceObj)
    {
        this.notificationServiceObj = notificationServiceObj;
    }*/
   //This uses the property set in application.properties files and create bean according to that
   public IntroToSpringBootApplication(NotificationService notificationServiceObj)
   {
       this.notificationServiceObj = notificationServiceObj;
   }
	public static void main(String[] args) {
		SpringApplication.run(IntroToSpringBootApplication.class, args);

	}


    @Override
    public void run(String... args) throws Exception {
        notificationServiceObj.sendMessage("Hello");
    }
}
