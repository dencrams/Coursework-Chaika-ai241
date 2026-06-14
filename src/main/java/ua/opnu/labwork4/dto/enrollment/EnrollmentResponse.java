package ua.opnu.labwork4.dto.enrollment;

import ua.opnu.labwork4.entity.EnrollmentStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

public record EnrollmentResponse(

        @Schema(description = "Ідентифікатор реєстрації", example = "1")
        Long id,

        @Schema(description = "Дата реєстрації на курс", example = "2026-06-12")
        LocalDate enrollmentDate,

        @Schema(description = "Відсоток проходження курсу", example = "25")
        Integer progressPercent,

        @Schema(description = "Статус реєстрації", example = "ACTIVE")
        EnrollmentStatus status

) {
}