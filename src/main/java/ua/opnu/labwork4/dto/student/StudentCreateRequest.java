package ua.opnu.labwork4.dto.student;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record StudentCreateRequest(

        @Schema(
                description = "Ім'я студента",
                example = "Іван",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "First name is required")
        String firstName,

        @Schema(
                description = "Прізвище студента",
                example = "Іванов",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "Last name is required")
        String lastName,

        @Schema(
                description = "Електронна пошта студента",
                example = "ivan@test.com",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @Email(message = "Invalid email")
        @NotBlank(message = "Email is required")
        String email

) {
}