package com.elalabaj.library.mapper;

import com.elalabaj.library.dto.BookDto;
import com.elalabaj.library.entity.Book;

public class BookMapper {
    public static BookDto toDto(Book book) {
        return new BookDto(
                book.getIsbn(),
                book.getTitle(),
                book.getAuthor()
        );
    }

    public static Book fromDto(BookDto dto) {
        return new Book(
                dto.getIsbn(),
                dto.getTitle(),
                dto.getAuthor()
        );
    }
}
