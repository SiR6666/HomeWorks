package com.example.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@RestController
@RequestMapping("/api/hello")
@Tag(name = "Hello", description = "Sample endpoints")
public class HelloController {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    @GetMapping
    @Operation(summary = "Say hello", description = "Returns a greeting for the given name")
    public Map<String, String> hello(@RequestParam(defaultValue = "World") String name) {
        return Map.of("message", "Hello, " + name + "!");
    }

    @GetMapping("/second")
    @Operation(summary = "Say hello with server time", description = "Returns an extended greeting with the current server timestamp")
    public Map<String, String> helloSecond(@RequestParam(defaultValue = "World") String name) {
        return Map.of(
                "message", "Hello again, " + name + "!",
                "serverTime", LocalDateTime.now().format(FORMATTER)
        );
    }
}

// Localda brauzerde acib yoxlamaq ucun linkler:
// http://localhost:8080/api/hello?name=Leyla
// http://localhost:8080/api/hello/second?name=Leyla
// http://localhost:8080/swagger-ui/index.html#/
