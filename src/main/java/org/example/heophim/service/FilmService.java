package org.example.heophim.service;

import org.example.heophim.dto.CreateFilmRequestDto;
import org.example.heophim.entity.Film;
import org.springframework.data.domain.Page;

public interface FilmService {
    void upload(CreateFilmRequestDto request);

    Page<Film> search(String title, String categorySlug, int page, int size);

    
}
