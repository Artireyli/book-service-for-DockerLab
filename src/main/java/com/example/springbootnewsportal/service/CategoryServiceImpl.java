package com.example.springbootnewsportal.service;

import com.example.springbootnewsportal.dto.CategoryDto;
import com.example.springbootnewsportal.entity.Category;
import com.example.springbootnewsportal.mapper.CategoryMapper;
import com.example.springbootnewsportal.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    @Transactional
    public CategoryDto getOrCreate(String name) {
        Category category = categoryRepository.findByName(name)
                .orElseGet(() -> {
                    Category newCategory = new Category();
                    newCategory.setName(name);
                    return categoryRepository.save(newCategory);
                });
        return categoryMapper.toDto(category);
    }
}