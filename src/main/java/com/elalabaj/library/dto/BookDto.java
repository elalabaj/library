package com.elalabaj.library.dto;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class BookDto {
    String isbn;
    String title;
    String author;
}