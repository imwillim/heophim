package org.example.heophim.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCategoryRequestDto {
    private String name;
    private String slug;
    private boolean isDeleted;
}
