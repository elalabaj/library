package com.elalabaj.library.service;

import com.elalabaj.library.dto.BookDto;

import java.util.List;

public interface BookService {
    List<BookDto> getAllBooks();
    BookDto getBookByIsbn(String isbn);
    BookDto createBook(BookDto bookDto);
    BookDto updateBook(String isbn, BookDto bookDto);
    void deleteBook(String isbn);
}
