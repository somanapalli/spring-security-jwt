package com.example.dto;

import java.util.List;

import com.example.entity.Product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor @Data @NoArgsConstructor
public class CategoryDTO {
	private String categoryName;

    // List of product names
    private List<ProductDTO> products;
}
