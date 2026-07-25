package com.ecom.productservice.dto;

import java.util.List;

public class ExtendedCategoryResponseDto extends CategoryResponseDto
{
    List<CategoryResponseDto> extendedCategories;

    public ExtendedCategoryResponseDto(String categoryId,String name,String description,List<CategoryResponseDto> extendedCategories)
    {
        super(categoryId,name,description);
        this.extendedCategories=extendedCategories;
    }
}
