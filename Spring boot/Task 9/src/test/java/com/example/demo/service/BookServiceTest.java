package com.example.demo.service;

import com.example.demo.dto.BookResponse;
import com.example.demo.dto.CreateBookRequest;
import com.example.demo.exception.DuplicateIsbnException;
import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    BookRepository repository;

    @InjectMocks
    BookService service;

    @Test
    void createSavesAndReturnsBookWhenIsbnIsUnique() {
        CreateBookRequest request = new CreateBookRequest("1984", "George Orwell", 1949, "9780451524935");
        when(repository.existsByIsbn("9780451524935")).thenReturn(false);
        when(repository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        BookResponse response = service.create(request);

        assertEquals("1984", response.title());
        assertEquals("George Orwell", response.author());
        verify(repository).save(any(Book.class));
    }

    @Test
    void createThrowsDuplicateIsbnExceptionWhenIsbnAlreadyExists() {
        CreateBookRequest request = new CreateBookRequest("1984", "George Orwell", 1949, "9780451524935");
        when(repository.existsByIsbn("9780451524935")).thenReturn(true);

        assertThrows(DuplicateIsbnException.class, () -> service.create(request));
        verify(repository, never()).save(any());
    }
}