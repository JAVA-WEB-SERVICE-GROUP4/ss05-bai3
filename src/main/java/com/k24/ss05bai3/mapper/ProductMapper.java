package com.k24.ss05bai3.mapper;

import com.k24.ss05bai3.dto.request.ProductCreateDto;
import com.k24.ss05bai3.dto.response.ProductDto;
import com.k24.ss05bai3.entity.Product;

import java.util.List;
import java.util.stream.Collectors;

public class ProductMapper {

    // Entity -> Response DTO
    public static ProductDto mapper(Product product) {
        return new ProductDto(
                product.getName(),
                product.getPrice()
        );
    }

    // List<Entity> -> List<ResponseDTO>
    public static List<ProductDto> mapper(List<Product> products) {
        return products.stream()
                .map(ProductMapper::mapper)
                .collect(Collectors.toList());
    }

    // RequestDTO -> Entity
    public static Product mapper(ProductCreateDto dto) {
        Product product = new Product();

        product.setName(dto.getName());
        product.setPrice(dto.getPrice());

        return product;
    }
}