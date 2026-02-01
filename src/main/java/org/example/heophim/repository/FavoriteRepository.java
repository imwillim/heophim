package org.example.heophim.repository;

import org.example.heophim.dto.GetFavoriteFilmsResponseDto;
import org.example.heophim.dto.GetFilmsResponseDto;
import org.example.heophim.entity.Favorite;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    boolean existsByUser_IdAndFilm_Id(Long userId, Long filmId);

    void deleteByUser_IdAndFilm_Id(Long userId, Long filmId);

    @Query("select f "
        + "from Favorite f "
        + "join fetch f.film "
        + "where f.user.id = :userId"
    )
    List<Favorite> findByUserIdWithFilm(@Param("userId") Long userId);

    @Query("select new org.example.heophim.dto.GetFavoriteFilmsResponseDto(" +
        "   film.id, " +
        "   film.title, " +
        "   film.duration, " +
        "   film.thumbnailPath, " +
        "   c.slug, " +
        "   c.name" +
        ") " +
        "from Favorite f " +
        "join f.film film " +
        "join film.category c " +
        "where f.user.id = :userId")
    List<GetFavoriteFilmsResponseDto> getFavoriteFilms(@Param("userId") Long userId);
}
