package ua.opnu.labwork4.dto.enrollment;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record EnrollmentCreateRequest(

        @Schema(
                description = "Ідентифікатор студента",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull(message = "Student id is required")
        Long studentId,

        @Schema(
                description = "Ідентифікатор курсу",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull(message = "Course id is required")
        Long courseId,

        @Schema(
                description = "Відсоток проходження курсу",
                example = "25",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull(message = "Progress is required")
        @Min(value = 0, message = "Progress cannot be less than 0")
        @Max(value = 100, message = "Progress cannot be greater than 100")
        Integer progressPercent

) {
}