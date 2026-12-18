package com.example.demo.service;

import com.example.demo.dto.BookResponse;
import com.example.demo.dto.CreateBookRequest;
import com.example.demo.exception.BookNotFoundException;
import com.example.demo.exception.DuplicateIsbnException;
import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Year;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public Page<BookResponse> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(BookService::toResponse);
    }

    public BookResponse findById(Long id) {
        return repository.findById(id)
                .map(BookService::toResponse)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    public List<BookResponse> findByAuthor(String author) {
        return repository.findByAuthorIgnoreCase(author).stream()
                .map(BookService::toResponse)
                .toList();
    }

    @Transactional
    public BookResponse create(CreateBookRequest request) {
        validateYear(request.publishedYear());
        if (request.isbn() != null && repository.existsByIsbn(request.isbn())) {
            throw new DuplicateIsbnException(request.isbn());
        }
        Book book = new Book(request.title(), request.author(), request.publishedYear(), request.isbn());
        return toResponse(repository.save(book));
    }

    @Transactional
    public BookResponse update(Long id, CreateBookRequest request) {
        validateYear(request.publishedYear());
        Book book = repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        if (request.isbn() != null
                && !request.isbn().equals(book.getIsbn())
                && repository.existsByIsbn(request.isbn())) {
            throw new DuplicateIsbnException(request.isbn());
        }

        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setPublishedYear(request.publishedYear());
        book.setIsbn(request.isbn());

        return toResponse(book);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new BookNotFoundException(id);
        }
        repository.deleteById(id);
    }

    private void validateYear(Integer publishedYear) {
        int currentYear = Year.now().getValue();
        if (publishedYear != null && publishedYear > currentYear) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Published year cannot be greater than " + currentYear
            );
        }
    }

    private static BookResponse toResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getPublishedYear(),
                book.getIsbn()
        );
    }
}