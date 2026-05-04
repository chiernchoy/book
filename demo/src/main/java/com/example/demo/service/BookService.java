package com.example.demo.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.domain.BookEntity;
import com.example.demo.dto.BookRequest;
import com.example.demo.dto.BookResponse;
import com.example.demo.mapper.BookMapper;
import com.example.demo.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    public Page<BookResponse> getBooks(@NonNull Pageable pageable) {
        return bookRepository.findAll(pageable)
                .map(bookMapper::toResponse); // ✅ FIXED
    }

    public BookResponse getBookById(@NonNull Long id) {
        BookEntity book = bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));

        return bookMapper.toResponse(book); // ✅ FIXED
    }

    public BookResponse createBook(@NonNull BookRequest request) {
        BookEntity book = bookMapper.toEntity(request); // ✅ FIXED
        BookEntity saved = bookRepository.save(book);
        return bookMapper.toResponse(saved); // ✅ FIXED
    }

    public BookResponse updateBook(@NonNull Long id, @NonNull BookRequest request) {
        BookEntity existing = bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));

        bookMapper.updateEntity(request, existing); // ✅ FIXED (correct order)

        BookEntity updated = bookRepository.save(existing);
        return bookMapper.toResponse(updated); // ✅ FIXED
    }

    public void deleteBook(@NonNull Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
        }
        bookRepository.deleteById(id);
    }
}