package ua.opnu.labwork4.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.dto.enrollment.EnrollmentCreateRequest;
import ua.opnu.labwork4.dto.enrollment.EnrollmentResponse;
import ua.opnu.labwork4.dto.enrollment.EnrollmentUpdateRequest;
import ua.opnu.labwork4.service.EnrollmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
@Tag(
        name = "Реєстрації",
        description = "Операції для керування записами студентів на курси"
)
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @Operation(
            summary = "Отримати курси категорії",
            description = "Повертає список курсів, що належать до категорії."
    )

    @PostMapping
    public ResponseEntity<EnrollmentResponse> createEnrollment(
            @Valid @RequestBody EnrollmentCreateRequest request
    ) {
        return ResponseEntity.ok(enrollmentService.create(request));
    }

    @Operation(
            summary = "Отримати курси категорії",
            description = "Повертає список курсів, що належать до категорії."
    )

    @GetMapping
    public ResponseEntity<List<EnrollmentResponse>> getAllEnrollments() {
        return ResponseEntity.ok(enrollmentService.findAll());
    }

    @Operation(
            summary = "Отримати реєстрацію за ID",
            description = "Повертає інформацію про реєстрацію за її ідентифікатором."
    )

    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentResponse> getEnrollment(@PathVariable Long id) {
        return ResponseEntity.ok(enrollmentService.findById(id));
    }

    @Operation(
            summary = "Оновити реєстрацію",
            description = "Оновлює інформацію про реєстрацію."
    )

    @PutMapping("/{id}")
    public ResponseEntity<EnrollmentResponse> updateEnrollment(
            @PathVariable Long id,
            @Valid @RequestBody EnrollmentUpdateRequest request
    ) {
        return ResponseEntity.ok(enrollmentService.update(id, request));
    }
    @Operation(
            summary = "Видалити реєстрацію",
            description = "Видаляє реєстрацію з системи."
    )

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEnrollment(@PathVariable Long id) {
        enrollmentService.delete(id);
        return ResponseEntity.ok("Enrollment deleted");
    }
}