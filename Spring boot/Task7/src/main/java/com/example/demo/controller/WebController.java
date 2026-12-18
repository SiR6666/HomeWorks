package com.example.demo.controller;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Hidden
@Controller
public class WebController {

    @GetMapping("/home")
    public String home(@RequestParam(defaultValue = "Qonaq") String name, Model model) {
        model.addAttribute("name", name);
        model.addAttribute("time", LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")));
        model.addAttribute("items", List.of("Spring Boot", "Thymeleaf", "Swagger"));
        return "home"; // -> src/main/resources/templates/home.html
    }
}

// Localda brauzerde acib yoxlamaq ucun linkler:
// http://localhost:8080/home
// http://localhost:8080/home?name=Leyla
