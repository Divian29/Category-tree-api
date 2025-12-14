package com.example.category_tree_api.dto.response;

import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class CategoryResponseDto {
    private Long id;
    private String name;
    private List<CategoryResponseDto> children = new ArrayList<>();

    public CategoryResponseDto(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addChild(CategoryResponseDto child) {
        this.children.add(child);
    }

}
