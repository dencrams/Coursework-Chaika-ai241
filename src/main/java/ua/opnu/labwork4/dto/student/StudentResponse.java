package ua.opnu.labwork4.dto.student;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;

public record StudentResponse(

        @Schema(
                description = "Ідентифікатор студента",
                example = "1"
        )
        Long id,

        @Schema(
                description = "Ім'я студента",
                example = "Іван"
        )
        String firstName,

        @Schema(
                description = "Прізвище студента",
                example = "Іванов"
        )
        String lastName,

        @Schema(
                description = "Електронна пошта студента",
                example = "ivan@test.com"
        )
        String email,

        @Schema(
                description = "Дата реєстрації студента",
                example = "2026-06-12"
        )
        LocalDate registrationDate

) {
}