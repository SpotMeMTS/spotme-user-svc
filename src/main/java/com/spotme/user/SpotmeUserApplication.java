package com.spotme.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.spotme.spring.user")
public class SpotmeUserApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpotmeUserApplication.class, args);
    }
}
