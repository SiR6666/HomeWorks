package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateBookRequest(
        @NotBlank(message = "Başlık boş olamaz")
        @Size(max = 200, message = "Başlık en fazla 200 karakter olabilir")
        String title,

        @NotBlank(message = "Yazar boş olamaz")
        @Size(max = 120, message = "Yazar en fazla 120 karakter olabilir")
        String author,

        @Min(value = 1450, message = "Yayın yılı 1450'den küçük olamaz")
        Integer publishedYear,

        @Pattern(regexp = "\\d{13}", message = "ISBN tam olarak 13 rakamdan oluşmalıdır")
        String isbn
) { }