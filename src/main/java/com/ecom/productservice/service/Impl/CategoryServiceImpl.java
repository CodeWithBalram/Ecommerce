package com.ecom.productservice.service.Impl;

import com.ecom.productservice.dto.CategoryRequestDto;
import com.ecom.productservice.dto.CategoryResponseDto;
import com.ecom.productservice.dto.ExtendedCategoryResponseDto;
import com.ecom.productservice.entity.Category;
import com.ecom.productservice.mapper.CategoryMapper;
import com.ecom.productservice.repository.CategoryRepository;
import com.ecom.productservice.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService
{

    private final CategoryRepository categoryRepository;

    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto) {
        Category category=new Category();
        category.setName(categoryRequestDto.getName());
        category.setDescription(categoryRequestDto.getDescription());
        Category savedCategory=categoryRepository.save(category);
        return CategoryMapper.toCategoryResponseDto(savedCategory);

    }

    @Override
    public CategoryResponseDto getCategoryId(String categoryId) {
        return null;
    }

    @Override
    public List<ExtendedCategoryResponseDto> getAllCategories() {
        List<Category> categoryList=categoryRepository.findAll();
        return List.of();
    }

    @Override
    public CategoryResponseDto updateCategory(String categoryId, CategoryRequestDto categoryRequestDto) {
        return null;
    }

    @Override
    public void deleteCategory(String categoryId) {

    }
}
