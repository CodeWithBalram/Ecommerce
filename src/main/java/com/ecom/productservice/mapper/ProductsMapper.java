package com.ecom.productservice.mapper;

import com.ecom.productservice.dto.ProductResponseDto;
import com.ecom.productservice.entity.Product;

public class ProductsMapper
{
public static ProductResponseDto convertToDto(Product product)
{
   ProductResponseDto productResponseDto=new ProductResponseDto();
   productResponseDto.setProductId(product.getProductId());
   productResponseDto.setProductId(product.getName());
   productResponseDto.setPrice(product.getPrice());
   productResponseDto.setDescription(product.getDescription());
   productResponseDto.setStockQuantity(product.getStockQuantity());
   productResponseDto.setInStock(product.getInStock());
   productResponseDto.setCategoryName(product.getCategory().getName());
   return productResponseDto;
}

}
