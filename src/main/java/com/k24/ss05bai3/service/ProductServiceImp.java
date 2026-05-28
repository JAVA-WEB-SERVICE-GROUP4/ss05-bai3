package com.k24.ss05bai3.service;

import com.k24.ss05bai3.dto.request.ProductCreateDto;
import com.k24.ss05bai3.dto.response.ProductDto;
import com.k24.ss05bai3.entity.Product;
import com.k24.ss05bai3.mapper.ProductMapper;
import com.k24.ss05bai3.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductServiceImp implements ProductService {

    private final ProductRepository productRepository;

    // Get All
    @Override
    public List<ProductDto> findAll() {
        return ProductMapper.mapper(productRepository.findAll());
    }

    // Get By Id
    @Override
    public ProductDto findById(long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));

        return ProductMapper.mapper(product);
    }

    // Add Product
    @Override
    public ProductDto addProduct(ProductCreateDto productCreateDto) {

        Product product = ProductMapper.mapper(productCreateDto);

        Product newProduct = productRepository.save(product);

        return ProductMapper.mapper(newProduct);
    }
}