package com.elalabaj.library.service.impl;

import com.elalabaj.library.dto.BookDto;
import com.elalabaj.library.entity.Book;
import com.elalabaj.library.exception.BookNotFoundException;
import com.elalabaj.library.mapper.BookMapper;
import com.elalabaj.library.repository.BookRepository;
import com.elalabaj.library.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public List<BookDto> getAllBooks() {
        return bookRepository.findAll().stream().map(BookMapper::toDto).toList();
    }

    @Override
    public BookDto getBookByIsbn(String isbn) {
        return bookRepository.findById(isbn)
                .map(BookMapper::toDto)
                .orElseThrow(() -> new BookNotFoundException("Book with ISBN " + isbn + " not found"));
    }

    @Override
    public BookDto createBook(BookDto bookDto) {
        if (bookRepository.existsById(bookDto.getIsbn())) {
            throw new IllegalArgumentException("Book with ISBN " + bookDto.getIsbn() + " already exists");
        }
        Book saved = bookRepository.save(BookMapper.fromDto(bookDto));
        return BookMapper.toDto(saved);
    }

    @Override
    public BookDto updateBook(String isbn, BookDto bookDto) {
        Book book = bookRepository.findById(isbn)
                .orElseThrow(() -> new BookNotFoundException("Book with ISBN " + isbn + " not found"));
        book.setTitle(bookDto.getTitle());
        book.setAuthor(bookDto.getAuthor());

        Book updated = bookRepository.save(book);
        return BookMapper.toDto(updated);
    }

    @Override
    public void deleteBook(String isbn) {
        if (!bookRepository.existsById(isbn)) {
            throw new BookNotFoundException("Book with ISBN " + isbn + " not found");
        }
        bookRepository.deleteById(isbn);
    }
}
