package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

}

// Localda brauzerde acib yoxlamaq ucun linkler:
// http://localhost:8080/home
// http://localhost:8080/home?name=Leyla
// http://localhost:8080/api/hello?name=Leyla
// http://localhost:8080/api/hello/second?name=Leyla
// http://localhost:8080/swagger-ui/index.html#/
// http://localhost:8080/swagger-ui.html
// http://localhost:8080/v3/api-docs
// http://localhost:8080/actuator/health
