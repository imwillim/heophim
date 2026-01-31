package org.example.heophim.controller;

import org.example.heophim.dto.CreateFilmRequestDto;
import org.example.heophim.entity.Film;
import org.example.heophim.service.FilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.validation.Valid;
import java.util.Map;

@RequestMapping("api/v1/films")
@Controller
public class FilmController {
    @Autowired
    private FilmService filmService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> upload(@Valid @ModelAttribute CreateFilmRequestDto request) {
        filmService.upload(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "Created"));
    }

    @GetMapping
    public ResponseEntity<?> filterFilms(
        @RequestParam(required = false) String title, @RequestParam(required = false) String categorySlug,
        @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size
    ) {
        if (page < 0 || size <= 0) {
            return ResponseEntity.badRequest().build();
        }

        Page<Film> data = filmService.search(title, categorySlug, page, size);
        return ResponseEntity.ok(Map.of("data", data));
    }
}
