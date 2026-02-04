package org.example.heophim.service.impl;

import org.example.heophim.dto.CreateFilmRequestDto;
import org.example.heophim.entity.Category;
import org.example.heophim.entity.Film;
import org.example.heophim.exception.NotFoundException;
import org.example.heophim.exception.UploadFilmException;
import org.example.heophim.repository.CategoryRepository;
import org.example.heophim.repository.FilmRepository;
import org.example.heophim.service.FilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


@Service
public class FilmServiceImpl implements FilmService {
    @Autowired
    private FilmRepository filmRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    private static final String VIDEO_DIR = "upload/videos/";

    public void upload(CreateFilmRequestDto request) {
        Category category = categoryRepository.findBySlug(request.getCategorySlug());
        if (category == null) {
            throw new NotFoundException("Category not found");
        }

        String videoPath = saveFile(request.getVideo(), VIDEO_DIR);

        Film film = new Film();

        String normalizedTitle = request.getTitle().toLowerCase().trim();

        film.setTitle(normalizedTitle);
        film.setDescription(request.getDescription());
        film.setDuration(request.getDuration());
        film.setCategory(category);
        film.setVideoPath(videoPath);
        film.setThumbnailPath(request.getThumbnail());

        filmRepository.save(film);
    }

    private String saveFile(MultipartFile file, String dir) {
        try {
            Files.createDirectories(Paths.get(dir));

            String filename = file.getOriginalFilename();
            Path path = Paths.get(dir + filename);

            file.transferTo(path);

            return path.toString();
        } catch (IOException e) {
            throw new UploadFilmException(e.getMessage());
        }
    }

    public Page<Film> search(String title, String categorySlug, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        String normalizedTitle = normalize(title);
        if (normalizedTitle != null && categorySlug == null) {
//            return filmRepository.findByIsDeletedFalseAndTitle(normalizedTitle, pageable);
            return filmRepository.findByIsDeletedFalseAndTitleContaining(normalizedTitle, pageable);
        }

        if (normalizedTitle != null && categorySlug != null) {
            return filmRepository.findByIsDeletedFalseAndTitleAndCategory_Slug(normalizedTitle, categorySlug, pageable);
        }

        if (categorySlug != null) {
            return filmRepository.findByIsDeletedFalseAndCategory_Slug(categorySlug, pageable);
        }

        return filmRepository.findByIsDeletedFalse(pageable);
    }

    private String normalize(String input) {
        return input == null ? null : input.trim().toLowerCase();
    }
}
