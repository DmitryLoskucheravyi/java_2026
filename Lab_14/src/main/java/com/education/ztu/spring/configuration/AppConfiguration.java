package com.education.ztu.spring.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 * Біни, оголошені методами з @Bean: класи Clock і DateTimeFormatter з JDK не можна позначити @Component,
 * тому об'єкти створюються тут вручну, а Spring реєструє їх у контексті.
 */
@Configuration
public class AppConfiguration {

    @Bean
    public Clock clock() {
        return Clock.system(ZoneId.of("Europe/Kyiv"));
    }

    @Bean
    public DateTimeFormatter timeFormatter() {
        return DateTimeFormatter.ofPattern("HH:mm:ss");
    }
}
