package com.example.category_tree_api.controller;

import com.example.category_tree_api.dto.CategoryMapper;
import com.example.category_tree_api.dto.request.CreateCategoryRequest;
import com.example.category_tree_api.dto.request.MoveCategoryRequest;
import com.example.category_tree_api.dto.response.CategoryResponseDto;
import com.example.category_tree_api.entity.Category;
import com.example.category_tree_api.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping
    public CategoryResponseDto addCategory(@RequestBody CreateCategoryRequest request) {
        Category category =
                categoryService.addCategory(request.getName(), request.getParentId());

        return CategoryMapper.toDto(category);
    }

    @DeleteMapping("/{id}")
    public void removeCategory(@PathVariable Long id) {
        categoryService.removeCategory(id);
    }

    @GetMapping("/{id}/subtree")
    public CategoryResponseDto getSubtree(@PathVariable Long id) {
        Category category = categoryService.getSubtree(id);
        return CategoryMapper.toDto(category);
    }

    @PutMapping("/{id}/move")
    public CategoryResponseDto moveSubtree(
            @PathVariable Long id,
            @RequestBody MoveCategoryRequest request) {

        Category category =
                categoryService.moveSubtree(id, request.getNewParentId());

        return CategoryMapper.toDto(category);
    }

}
