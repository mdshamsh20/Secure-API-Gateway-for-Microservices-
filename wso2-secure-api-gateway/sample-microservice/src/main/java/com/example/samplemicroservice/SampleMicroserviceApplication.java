package com.example.samplemicroservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class SampleMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(SampleMicroserviceApplication.class, args);
    }

    @RestController
    static class HelloController {

        @GetMapping("/health")
        public String health() {
            return "OK";
        }

        @GetMapping("/")
        public String home() {
            return "Welcome to Sample Microservice!";
        }
    }
}
