package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Demo1Application {

    public static void main(String[] args) {
        SpringApplication.run(Demo1Application.class, args);
    }

}

// Localda brauzerde acib yoxlamaq ucun linkler:
// http://localhost:8080/swagger-ui/index.html#/
// http://localhost:8080/swagger-ui.html
// http://localhost:8080/v3/api-docs
// http://localhost:8080/api/books?page=0&size=10
// http://localhost:8080/api/books/1
// http://localhost:8080/api/books/search?author=Orwell
// http://localhost:8080/actuator/health
