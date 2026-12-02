package com.example.springbootnewsportal.mapper;

import com.example.springbootnewsportal.dto.CategoryDto;
import com.example.springbootnewsportal.entity.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryDto toDto(Category category);
    Category toEntity(CategoryDto dto);
}