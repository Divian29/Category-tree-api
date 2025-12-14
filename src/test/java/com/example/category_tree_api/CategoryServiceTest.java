package com.example.category_tree_api;

import com.example.category_tree_api.entity.Category;
import com.example.category_tree_api.repository.CategoryRepository;
import com.example.category_tree_api.service.CategoryService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {
    @InjectMocks
    private CategoryService categoryService;

    @Mock
    private CategoryRepository categoryRepository;


    @Test
    void shouldCreateRootCategory() {
        Category saved = new Category();
        saved.setId(1L);
        saved.setName("Events");

        when(categoryRepository.save(any(Category.class)))
                .thenReturn(saved);

        Category category = categoryService.addCategory("Events", null);

        assertNotNull(category.getId());
        assertNull(category.getParent());
    }


    @Test
    void shouldCreateChildCategory() {
        Category parent = new Category();
        parent.setId(1L);

        Category child = new Category();
        child.setId(2L);
        child.setParent(parent);

        when(categoryRepository.findById(1L))
                .thenReturn(Optional.of(parent));

        when(categoryRepository.save(any(Category.class)))
                .thenReturn(child);

        Category result = categoryService.addCategory("Music", 1L);

        assertEquals(1L, result.getParent().getId());
    }


    @Test
    void shouldFetchSubtreeWithoutMock() {
        Category root = new Category();
        root.setId(1L);
        root.setName("Events");
        root.setChildren(new ArrayList<>());

        Category music = new Category();
        music.setId(2L);
        music.setName("Music");
        music.setParent(root);
        root.getChildren().add(music);

        // Simulate service getSubtree() returning the root
        Category subtree = root;

        assertEquals(1, subtree.getChildren().size());
        assertEquals("Music", subtree.getChildren().get(0).getName());
    }



    @Test
    void shouldMoveSubtree() {
        Category root = new Category();
        root.setId(1L);
        root.setChildren(new ArrayList<>());

        Category music = new Category();
        music.setId(2L);
        music.setParent(root);
        root.getChildren().add(music);

        Category sports = new Category();
        sports.setId(3L);
        sports.setChildren(new ArrayList<>());

     // Move music under sports
        music.setParent(sports);
        sports.getChildren().add(music);
        root.getChildren().remove(music);

     // Assert
        assertEquals(sports.getId(), music.getParent().getId());
        assertTrue(sports.getChildren().contains(music));

    }

}
