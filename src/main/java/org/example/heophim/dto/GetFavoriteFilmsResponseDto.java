package org.example.heophim.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class GetFavoriteFilmsResponseDto {
    private Long id;
    private String title;
    private int duration;
    private String thumbnailPath;
    private String categorySlug;
    private String categoryName;
}
