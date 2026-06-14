package ua.opnu.labwork4.dto.course;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;

public record CourseUpdateRequest(

        @Schema(
                description = "Назва курсу",
                example = "Java Basics",
                requiredMode = Schema.RequiredMode.REQUIRED
        )

        @NotBlank(message = "Title is required")
        String title,

        @Schema(
                description = "Опис курсу",
                example = "Базовий курс програмування мовою Java",
                requiredMode = Schema.RequiredMode.REQUIRED
        )

        @NotBlank(message = "Description is required")
        String description,

        @Schema(
                description = "Тривалість курсу у годинах",
                example = "40",
                requiredMode = Schema.RequiredMode.REQUIRED
        )

        @NotNull(message = "Duration is required")
        @Min(value = 1, message = "Duration must be greater than 0")
        Integer durationHours

) {
}