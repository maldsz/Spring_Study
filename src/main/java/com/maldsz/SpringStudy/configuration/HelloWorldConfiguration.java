package com.maldsz.SpringStudy.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HelloWorldConfiguration {
    @Bean
    public String MyService(){
        return new String("maldsz");
    }
}
