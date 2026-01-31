package org.example.heophim.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetFilmsResponseDto {
    private Long id;
    private String title;
    private String thumbnailPath;
    private String videoPath;
    private String categorySlug;
    private int duration;
    private String description;
}
