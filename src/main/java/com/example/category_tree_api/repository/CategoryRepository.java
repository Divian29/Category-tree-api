package com.example.category_tree_api.repository;

import com.example.category_tree_api.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long>  {
}
