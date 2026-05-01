package com.klu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.klu", "com.klu.config"})
public class StudentWorkSpaceApplication {
    public static void main(String[] args) {
        SpringApplication.run(StudentWorkSpaceApplication.class, args);
    }
}