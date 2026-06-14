package ua.opnu.labwork4.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.dto.course.CourseCreateRequest;
import ua.opnu.labwork4.dto.course.CourseResponse;
import ua.opnu.labwork4.dto.course.CourseUpdateRequest;
import ua.opnu.labwork4.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/courses")
@Tag(
        name = "Курси",
        description = "Операції для керування навчальними курсами"
)
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @Operation(
            summary = "Створити курс",
            description = "Створює новий навчальний курс."
    )

    @PostMapping
    public ResponseEntity<CourseResponse> createCourse(
            @Valid @RequestBody CourseCreateRequest request
    ) {
        return ResponseEntity.ok(courseService.create(request));
    }

    @Operation(
            summary = "Отримати всі курси",
            description = "Повертає список усіх курсів."
    )

    @GetMapping
    public ResponseEntity<List<CourseResponse>> getAllCourses() {
        return ResponseEntity.ok(courseService.findAll());
    }

    @Operation(
            summary = "Отримати курс за ID",
            description = "Повертає інформацію про курс за його ідентифікатором."
    )

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponse> getCourse(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.findById(id));
    }

    @Operation(
            summary = "Оновити курс",
            description = "Оновлює дані курсу за його ID."
    )

    @PutMapping("/{id}")
    public ResponseEntity<CourseResponse> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody CourseUpdateRequest request
    ) {
        return ResponseEntity.ok(courseService.update(id, request));
    }

    @Operation(
            summary = "Видалити курс",
            description = "Видаляє курс із системи."
    )

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
        courseService.delete(id);
        return ResponseEntity.ok("Course deleted");
    }

    @Operation(
            summary = "Отримати студентів курсу",
            description = "Повертає список студентів, записаних на курс."
    )

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<CourseResponse> getCoursesByCategory(@PathVariable Long categoryId) {
        CourseResponse course = new CourseResponse(
                1L,
                "Java Basics",
                "Basic Java programming course",
                40
        );

        return ResponseEntity.ok(course);
    }
}