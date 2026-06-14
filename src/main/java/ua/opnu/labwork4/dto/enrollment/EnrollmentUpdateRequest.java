package ua.opnu.labwork4.dto.enrollment;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;

public record EnrollmentUpdateRequest(

        @Schema(
                description = "Відсоток проходження курсу",
                example = "50",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull(message = "Progress is required")
        @Min(value = 0, message = "Progress cannot be less than 0")
        @Max(value = 100, message = "Progress cannot be greater than 100")
        Integer progressPercent

) {
}