package ua.opnu.labwork4.dto.course;

import io.swagger.v3.oas.annotations.media.Schema;

public record CourseResponse(

        @Schema(description = "Ідентифікатор курсу", example = "1")
        Long id,

        @Schema(description = "Назва курсу", example = "Java Basics")
        String title,

        @Schema(description = "Опис курсу", example = "Базовий курс програмування мовою Java")
        String description,

        @Schema(description = "Тривалість курсу у годинах", example = "40")
        Integer durationHours

) {
}