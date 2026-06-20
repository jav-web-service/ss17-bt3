package com.bt3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity
public class Bt3Application {

    public static void main(String[] args) {
        SpringApplication.run(Bt3Application.class, args);
    }

}
