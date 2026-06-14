package ua.opnu.labwork4.dto.category;

import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;

public record CategoryUpdateRequest(

        @Schema(
                description = "Назва категорії",
                example = "Програмування",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "Name is required")
        String name,

        @Schema(
                description = "Назва категорії",
                example = "Програмування",
                requiredMode = Schema.RequiredMode.REQUIRED
        )

        String description

) {
}