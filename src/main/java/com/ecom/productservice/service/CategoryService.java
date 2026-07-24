package com.ecom.productservice.service;

import com.ecom.productservice.dto.CategoryRequestDto;
import com.ecom.productservice.dto.CategoryResponseDto;

import java.util.List;

public interface  CategoryService
{
    CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto);
    CategoryResponseDto getCategoryId(String categoryId);
    List<CategoryResponseDto> getAllCategories();
    CategoryResponseDto updateCategory(String categoryId,CategoryRequestDto categoryRequestDto);
    void deleteCategory(String categoryId);
}
