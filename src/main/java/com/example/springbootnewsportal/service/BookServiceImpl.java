package com.example.springbootnewsportal.service;

import com.example.springbootnewsportal.dto.BookDto;
import com.example.springbootnewsportal.entity.Book;
import com.example.springbootnewsportal.entity.Category;
import com.example.springbootnewsportal.exception.BookNotFoundException;
import com.example.springbootnewsportal.mapper.BookMapper;
import com.example.springbootnewsportal.mapper.CategoryMapper;
import com.example.springbootnewsportal.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final CategoryService categoryService;
    private final BookMapper bookMapper;
    private final CategoryMapper categoryMapper;

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "book_search", key = "#title + '_' + #author")
    public BookDto getByTitleAndAuthor(String title, String author) {
        Book book = bookRepository.findByTitleAndAuthor(title, author)
                .orElseThrow(() -> new BookNotFoundException("Book not found with title: " + title + " and author: " + author));
        return bookMapper.toDto(book);
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "category_books", key = "#categoryName")
    public List<BookDto> getByCategoryName(String categoryName) {
        return bookRepository.findByCategoryName(categoryName).stream()
                .map(bookMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BookDto getById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));
        return bookMapper.toDto(book);
    }

    @Override
    @Transactional
    @CacheEvict(value = {"book_search", "category_books"}, allEntries = true, beforeInvocation = true)
    public BookDto create(BookDto bookDto) {
        Category category = categoryMapper.toEntity(categoryService.getOrCreate(bookDto.getCategory()));
        Book book = bookMapper.toEntity(bookDto);
        book.setCategory(category);
        return bookMapper.toDto(bookRepository.save(book));
    }

    @Override
    @Transactional
    @CacheEvict(value = {"book_search", "category_books"}, allEntries = true, beforeInvocation = true)
    public BookDto update(Long id, BookDto bookDto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));

        book.setTitle(bookDto.getTitle());
        book.setAuthor(bookDto.getAuthor());
        book.setInfo(bookDto.getInfo());

        if (bookDto.getCategory() != null && !bookDto.getCategory().equals(book.getCategory().getName())) {
            Category category = categoryMapper.toEntity(categoryService.getOrCreate(bookDto.getCategory()));
            book.setCategory(category);
        }
        return bookMapper.toDto(bookRepository.save(book));
    }

    @Override
    @Transactional
    @CacheEvict(value = {"book_search", "category_books"}, allEntries = true, beforeInvocation = true)
    public void deleteById(Long id) {
        bookRepository.deleteById(id);
    }
}