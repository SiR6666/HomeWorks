package com.example.demo.dto;

public record BookResponse(
        Long id,
        String title,
        String author,
        Integer publishedYear,
        String isbn
) { }