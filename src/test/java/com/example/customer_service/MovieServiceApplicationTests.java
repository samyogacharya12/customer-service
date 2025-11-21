package com.example.customer_service;

import org.springframework.boot.SpringApplication;

public class MovieServiceApplicationTests {


    public static void main(String[] args) {
        SpringApplication.from(CustomerServiceApplication::main).with(TestContainersConfiguration.class).run(args);
    }
}
