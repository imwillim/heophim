package org.example.heophim.repository;

import org.example.heophim.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsCategoriesByName(String name);

    Category findBySlug(String slug);

    List<Category>findAllByIsDeletedIsFalse();
}
