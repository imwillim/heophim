package org.example.heophim.service.impl;

import org.example.heophim.dto.GetFavoriteFilmsResponseDto;
import org.example.heophim.entity.Favorite;
import org.example.heophim.entity.Film;
import org.example.heophim.entity.User;
import org.example.heophim.exception.EntityExistsException;
import org.example.heophim.exception.NotFoundException;
import org.example.heophim.repository.FavoriteRepository;
import org.example.heophim.repository.FilmRepository;
import org.example.heophim.repository.UserRepository;
import org.example.heophim.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
public class FavoriteServiceImpl implements FavoriteService {
    @Autowired
    private FavoriteRepository favoriteRepository;

    @Autowired
    private FilmRepository filmRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void addFilmToFavorite(String username, String filmTitle) {
        Film film = filmRepository.findByTitleAndIsDeletedFalse(filmTitle);
        if (film == null) {
            throw new NotFoundException("Film not found");
        }

        User user = userRepository.findUserByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }

        boolean exists = favoriteRepository.existsByUser_IdAndFilm_Id(user.getId(), film.getId());
        if (exists) {
            throw new EntityExistsException("Film already exists in favorites");
        }

        Favorite favorite = new Favorite();
        favorite.setUser(user);
        favorite.setFilm(film);

        favoriteRepository.save(favorite);
    }

    @Override
    @Transactional
    public void removeFilmFromFavorite(String username, String filmTitle) {
        User user = userRepository.findUserByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }

        Film film = filmRepository.findByTitleAndIsDeletedFalse(filmTitle);
        if (film == null) {
            throw new NotFoundException("Film not found");
        }

        favoriteRepository.deleteByUser_IdAndFilm_Id(user.getId(), film.getId());
    }

    @Override
    public List<GetFavoriteFilmsResponseDto> getFavoriteFilms(String username) {
        User user = userRepository.findUserByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }

        return favoriteRepository.getFavoriteFilms(user.getId());
    }
}

