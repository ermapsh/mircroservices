package com.ermapsh.ecommerce.inventoryService.service;

import com.ermapsh.ecommerce.inventoryService.dto.ProductDto;
import com.ermapsh.ecommerce.inventoryService.entity.Product;
import com.ermapsh.ecommerce.inventoryService.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    // Get all products
    public List<ProductDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(product -> modelMapper.map(product, ProductDto.class))
                .toList();
    }

    // Get product by ID
    public ProductDto getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Product not found with id: " + id
                ));

        return modelMapper.map(product, ProductDto.class);
    }
}