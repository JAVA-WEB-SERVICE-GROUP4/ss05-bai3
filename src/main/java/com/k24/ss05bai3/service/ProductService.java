package com.k24.ss05bai3.service;

import com.k24.ss05bai3.dto.request.ProductCreateDto;
import com.k24.ss05bai3.dto.response.ProductDto;

import java.util.List;

public interface ProductService {
    //    GetAll
    List<ProductDto> findAll();
    //    GetById
    ProductDto findById(long id);
    //    Post
    ProductDto addProduct(ProductCreateDto productCreateDto);
}