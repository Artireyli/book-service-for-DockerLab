package com.example.springbootnewsportal.service;

import com.example.springbootnewsportal.dto.CategoryDto;

public interface CategoryService {
    CategoryDto getOrCreate(String name);
}