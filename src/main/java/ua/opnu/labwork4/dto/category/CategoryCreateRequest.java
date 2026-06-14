package ua.opnu.labwork4.dto.category;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record CategoryCreateRequest(

        @Schema(
                description = "Назва категорії",
                example = "Програмування",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "Name is required")
        String name,

        @Schema(
                description = "Опис категорії",
                example = "Курси з програмування та розробки програмного забезпечення"
        )
        String description

) {
}
