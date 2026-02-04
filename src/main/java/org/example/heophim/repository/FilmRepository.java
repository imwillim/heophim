package org.example.heophim.repository;

import org.example.heophim.entity.Film;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FilmRepository extends JpaRepository<Film, Long> {
    Page<Film> findByIsDeletedFalseAndTitleAndCategory_Slug(
        String title,
        String categorySlug,
        Pageable pageable
    );

    Page<Film> findByIsDeletedFalseAndCategory_Slug(
        String categorySlug,
        Pageable pageable
    );

    Page<Film> findByIsDeletedFalseAndTitleContaining(String title, Pageable pageable);

    Page<Film> findByIsDeletedFalseAndTitle(String title, Pageable pageable);

    Page<Film> findByIsDeletedFalse(Pageable pageable);

    Film findByTitleAndIsDeletedFalse(String filmTitle);
}
