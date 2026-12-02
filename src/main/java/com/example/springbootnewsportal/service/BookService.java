package com.example.springbootnewsportal.service;

import com.example.springbootnewsportal.dto.BookDto;

import java.util.List;

public interface BookService {
    BookDto getByTitleAndAuthor(String title, String author);
    List<BookDto> getByCategoryName(String categoryName);
    BookDto getById(Long id);
    BookDto create(BookDto bookDto);
    BookDto update(Long id, BookDto bookDto);
    void deleteById(Long id);
}