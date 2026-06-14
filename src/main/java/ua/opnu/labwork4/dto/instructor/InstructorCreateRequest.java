package ua.opnu.labwork4.dto.instructor;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record InstructorCreateRequest(

        @Schema(
                description = "Ім'я викладача",
                example = "Олег",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "First name is required")
        String firstName,

        @Schema(
                description = "Прізвище викладача",
                example = "Шевченко",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "Last name is required")
        String lastName,

        @Schema(
                description = "Електронна пошта викладача",
                example = "oleg@test.com",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @Email(message = "Invalid email")
        @NotBlank(message = "Email is required")
        String email,

        @Schema(
                description = "Спеціалізація викладача",
                example = "Java Development",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "Specialization is required")
        String specialization

) {
}