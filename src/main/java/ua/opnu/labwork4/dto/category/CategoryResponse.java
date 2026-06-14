package ua.opnu.labwork4.dto.category;

import io.swagger.v3.oas.annotations.media.Schema;

public record CategoryResponse(

        @Schema(description = "Ідентифікатор категорії", example = "1")
        Long id,

        @Schema(description = "Назва категорії", example = "Програмування")
        String name,

        @Schema(description = "Опис категорії", example = "Курси з програмування та розробки програмного забезпечення")
        String description

) {
}