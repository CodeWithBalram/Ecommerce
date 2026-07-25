package com.ecom.productservice.controller;

import com.ecom.productservice.dto.CategoryRequestDto;
import com.ecom.productservice.dto.CategoryResponseDto;
import com.ecom.productservice.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController
{
    private CategoryService categoryService;

    public CategoryController(  CategoryService categoryService)
    {
        this.categoryService=categoryService;
    }

    @PostMapping
    public CategoryResponseDto createCategory(@RequestBody CategoryRequestDto categoryRequestDto)
    {
        return categoryService.createCategory(categoryRequestDto);
    }


    @GetMapping
    public List<CategoryResponseDto> getAllCategories()
    {
        return categoryService.getAllCategories();
    }


}
