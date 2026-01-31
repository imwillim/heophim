package org.example.heophim.service.impl;

import org.example.heophim.dto.GetCategoriesResponseDto;
import org.example.heophim.entity.Category;
import org.example.heophim.exception.EntityExistsException;
import org.example.heophim.mapper.CategoryMapper;
import org.example.heophim.repository.CategoryRepository;
import org.example.heophim.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public void create(String name, String slug) {
        try {
            if (categoryRepository.existsCategoriesByName(name)) {
                throw new EntityExistsException("Category already exists");
            }

            Category category = new Category();

            category.setName(name);
            category.setSlug(slug);

            categoryRepository.save(category);
        } catch (DataIntegrityViolationException ex) {
            throw new EntityExistsException("Category already exists");
        }
    }

    @Override
    public List<GetCategoriesResponseDto> getAll() {
        return categoryRepository.findAllByIsDeletedIsFalse()
            .stream()
            .map(categoryMapper::toDto)
            .collect(Collectors.toList());
    }
}
