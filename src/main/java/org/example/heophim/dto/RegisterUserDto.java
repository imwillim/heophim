package org.example.heophim.dto;

import javax.validation.constraints.NotBlank;

public class RegisterUserDto {
    @NotBlank
    private String email;

    @NotBlank
    private String password;
}
