package com.example.springbootnewsportal.mapper;

import com.example.springbootnewsportal.dto.BookDto;
import com.example.springbootnewsportal.entity.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookMapper {

    @Mapping(source = "category.name", target = "category")
    BookDto toDto(Book book);

    @Mapping(target = "category", ignore = true)
    Book toEntity(BookDto bookDto);
}