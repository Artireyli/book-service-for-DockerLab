package com.example.springbootnewsportal.controller;

import com.example.springbootnewsportal.dto.BookDto;
import com.example.springbootnewsportal.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    @GetMapping("/search")
    public BookDto getByTitleAndAuthor(
            @RequestParam String title,
            @RequestParam String author) {
        return bookService.getByTitleAndAuthor(title, author);
    }

    @GetMapping("/by-category")
    public List<BookDto> getByCategoryName(@RequestParam String name) {
        return bookService.getByCategoryName(name);
    }

    @GetMapping("/{id}")
    public BookDto getById(@PathVariable Long id) {
        return bookService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookDto create(@RequestBody BookDto bookDto) {
        return bookService.create(bookDto);
    }

    @PutMapping("/{id}")
    public BookDto update(@PathVariable Long id, @RequestBody BookDto bookDto) {
        return bookService.update(id, bookDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        bookService.deleteById(id);
    }
}