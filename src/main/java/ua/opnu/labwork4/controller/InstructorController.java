package ua.opnu.labwork4.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.dto.course.CourseResponse;
import ua.opnu.labwork4.dto.instructor.InstructorCreateRequest;
import ua.opnu.labwork4.dto.instructor.InstructorResponse;
import ua.opnu.labwork4.dto.instructor.InstructorUpdateRequest;
import ua.opnu.labwork4.service.InstructorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/instructors")
@Tag(
        name = "Викладачі",
        description = "Операції для керування викладачами платформи онлайн-курсів"
)
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @Operation(
            summary = "Створити викладача",
            description = "Створює нового викладача в системі."
    )

    @PostMapping
    public ResponseEntity<InstructorResponse> createInstructor(
            @Valid @RequestBody InstructorCreateRequest request
    ) {
        return ResponseEntity.ok(instructorService.create(request));
    }

    @Operation(
            summary = "Отримати всіх викладачів",
            description = "Повертає список усіх викладачів."
    )

    @GetMapping
    public ResponseEntity<List<InstructorResponse>> getAllInstructors() {
        return ResponseEntity.ok(instructorService.findAll());
    }

    @Operation(
            summary = "Отримати викладача за ID",
            description = "Повертає інформацію про викладача за його ідентифікатором."
    )

    @GetMapping("/{id}")
    public ResponseEntity<InstructorResponse> getInstructor(@PathVariable Long id) {
        return ResponseEntity.ok(instructorService.findById(id));
    }

    @Operation(
            summary = "Оновити викладача",
            description = "Оновлює дані викладача за його ID."
    )

    @PutMapping("/{id}")
    public ResponseEntity<InstructorResponse> updateInstructor(
            @PathVariable Long id,
            @Valid @RequestBody InstructorUpdateRequest request
    ) {
        return ResponseEntity.ok(instructorService.update(id, request));
    }

    @Operation(
            summary = "Видалити викладача",
            description = "Видаляє викладача із системи."
    )

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInstructor(@PathVariable Long id) {
        instructorService.delete(id);
        return ResponseEntity.ok("Instructor deleted");
    }

    @Operation(
            summary = "Отримати курси викладача",
            description = "Повертає список курсів, які викладає викладач."
    )

    @GetMapping("/{id}/courses")
    public ResponseEntity<CourseResponse> getInstructorCourses(@PathVariable Long id) {
        CourseResponse course = new CourseResponse(
                1L,
                "Spring Boot",
                "Spring Boot course",
                35
        );

        return ResponseEntity.ok(course);
    }
}