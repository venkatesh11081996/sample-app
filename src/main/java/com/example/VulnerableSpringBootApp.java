package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class VulnerableSpringBootApp {

    public static void main(String[] args) {
        SpringApplication.run(VulnerableSpringBootApp.class, args);
    }

    @RestController
    @RequestMapping("/api")
    class ApiController {

        @GetMapping("/hello")
        public String sayHello() {
            return "Hello, World!";
        }
    }
}