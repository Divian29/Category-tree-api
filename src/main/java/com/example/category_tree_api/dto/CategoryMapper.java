package com.example.category_tree_api.dto;

import com.example.category_tree_api.dto.response.CategoryResponseDto;
import com.example.category_tree_api.entity.Category;

public class CategoryMapper {
    public static CategoryResponseDto toDto(Category category) {
        CategoryResponseDto dto =
                new CategoryResponseDto(category.getId(), category.getName());

        for (Category child : category.getChildren()) {
            dto.addChild(toDto(child));
        }

        return dto;
    }
}
