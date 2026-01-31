package org.example.heophim.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Getter
@Setter
public class CreateFilmRequestDto {
    @NotNull
    @NotBlank
    private String title;

    @NotNull
    private String description;

    @Min(1)
    private int duration;

    @NotNull
    @NotBlank
    private String categorySlug;

    @NotNull
    @NotBlank
    private String thumbnail;

    private MultipartFile video;
}