package com.example.mapper;



import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.example.dto.CategoryDTO;
import com.example.entity.Category;

@Component
public class CategoryMapper {

    private final ModelMapper modelMapper;

    public CategoryMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    // Convert Entity → DTO
    public CategoryDTO toDto(Category category) {
        return modelMapper.map(category, CategoryDTO.class);
    }

    // Convert DTO → Entity
    public Category toEntity(CategoryDTO categoryDTO) {
        return modelMapper.map(categoryDTO, Category.class);
    }
}

