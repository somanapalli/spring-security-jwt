package com.example.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.example.dto.ProductDTO;
import com.example.entity.Product;

@Component
public class ProductMapper {

    private final ModelMapper modelMapper;

    public ProductMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    // Convert Entity → DTO
    public ProductDTO toDto(Product product) {
        return modelMapper.map(product, ProductDTO.class);
    }

    // Convert DTO → Entity
    public Product toEntity(ProductDTO productDTO) {
        return modelMapper.map(productDTO, Product.class);
    }
}

