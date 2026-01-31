package org.example.heophim.service;

import org.example.heophim.dto.GetCategoriesResponseDto;
import org.example.heophim.entity.Category;

import java.util.List;

public interface CategoryService {
    void create(String name, String slug);
    List<GetCategoriesResponseDto> getAll();
}
