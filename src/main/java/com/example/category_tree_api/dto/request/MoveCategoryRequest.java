package com.example.category_tree_api.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MoveCategoryRequest {
    private Long newParentId;
}
