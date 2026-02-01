package org.example.heophim.service;

import org.example.heophim.dto.GetFavoriteFilmsResponseDto;
import org.example.heophim.entity.Favorite;
import org.example.heophim.entity.Film;

import java.util.List;

public interface FavoriteService {
    void addFilmToFavorite(String userName, String filmTitle);

    void removeFilmFromFavorite(String userName, String filmTitle);

    List<GetFavoriteFilmsResponseDto> getFavoriteFilms(String username);
}
