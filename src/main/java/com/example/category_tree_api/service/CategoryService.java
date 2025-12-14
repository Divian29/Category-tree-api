package com.example.category_tree_api.service;

import com.example.category_tree_api.entity.Category;
import com.example.category_tree_api.repository.CategoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@Transactional
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public Category addCategory(String name, Long parentId) {
        Category parent = null;

        if (parentId != null) {
            parent = categoryRepository.findById(parentId)
                    .orElseThrow(() -> new RuntimeException("Parent not found"));
        }

        Category category = new Category(name, parent);
        return categoryRepository.save(category);
    }

    public void removeCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        categoryRepository.delete(category);
    }

    public Category getSubtree(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    public Category moveSubtree(Long categoryId, Long newParentId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Category newParent = categoryRepository.findById(newParentId)
                .orElseThrow(() -> new RuntimeException("New parent not found"));

        if (isDescendant(category, newParent)) {
            throw new RuntimeException("Cannot move category to its descendant");
        }

        category.setParent(newParent);
        return categoryRepository.save(category);
    }

    private boolean isDescendant(Category source, Category target) {
        Category current = target;
        while (current != null) {
            if (current.getId().equals(source.getId())) {
                return true;
            }
            current = current.getParent();
        }
        return false;
    }



}
