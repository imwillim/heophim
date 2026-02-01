package org.example.heophim.controller;

import com.sun.security.auth.UserPrincipal;
import org.example.heophim.dto.CreateFavoriteFilmRequestDto;
import org.example.heophim.entity.User;
import org.example.heophim.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.validation.Valid;
import java.util.Map;

@Controller
@RequestMapping("api/v1/favorites")
public class FavoriteController {
    @Autowired
    private FavoriteService favoriteService;

    @PostMapping
    public ResponseEntity<?> addFavorite(Authentication authentication, @Valid @RequestBody CreateFavoriteFilmRequestDto request) {
        favoriteService.addFilmToFavorite(authentication.getName(), request.getFilmTitle());

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "Created"));
    }

    @PostMapping("remove")
    public ResponseEntity<?> removeFavorite(Authentication authentication, @Valid @RequestBody CreateFavoriteFilmRequestDto request) {
        favoriteService.removeFilmFromFavorite(authentication.getName(), request.getFilmTitle());

        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<?> getFavorites(Authentication authentication) {
        Map<String, Object> response = Map.of("message", "Success", "data", favoriteService.getFavoriteFilms(authentication.getName()));

        return ResponseEntity.ok(response);
    }
}

