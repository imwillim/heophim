package org.example.heophim.mapper;

import org.example.heophim.dto.GetCategoriesResponseDto;
import org.example.heophim.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public GetCategoriesResponseDto toDto(Category entity) {
        if (entity == null) {
            return null;
        }

        GetCategoriesResponseDto dto = new GetCategoriesResponseDto();

        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setSlug(entity.getSlug());

        return dto;
    }
}

