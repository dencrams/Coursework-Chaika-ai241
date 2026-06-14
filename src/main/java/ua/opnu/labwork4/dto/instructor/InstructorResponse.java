package ua.opnu.labwork4.dto.instructor;

import io.swagger.v3.oas.annotations.media.Schema;

public record InstructorResponse(

        @Schema(description = "Ідентифікатор викладача", example = "1")
        Long id,

        @Schema(description = "Ім'я викладача", example = "Олег")
        String firstName,

        @Schema(description = "Прізвище викладача", example = "Шевченко")
        String lastName,

        @Schema(description = "Електронна пошта викладача", example = "oleg@test.com")
        String email,

        @Schema(description = "Спеціалізація викладача", example = "Java Development")
        String specialization

) {
}