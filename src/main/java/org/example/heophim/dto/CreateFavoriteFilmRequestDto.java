package org.example.heophim.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Getter
@Setter
public class CreateFavoriteFilmRequestDto {
    @NotNull
    @NotBlank
    private String filmTitle;
}
