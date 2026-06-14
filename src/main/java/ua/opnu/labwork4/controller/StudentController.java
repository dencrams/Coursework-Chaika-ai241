package ua.opnu.labwork4.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.dto.course.CourseResponse;
import ua.opnu.labwork4.dto.student.StudentCreateRequest;
import ua.opnu.labwork4.dto.student.StudentResponse;
import ua.opnu.labwork4.dto.student.StudentUpdateRequest;
import ua.opnu.labwork4.service.StudentService;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/students")
@Tag(
        name = "Студенти",
        description = "Операції для керування студентами платформи онлайн-курсів"
)
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @Operation(
            summary = "Створити студента",
            description = "Створює нового студента в системі. Email повинен бути унікальним."
    )

    @PostMapping
    public ResponseEntity<StudentResponse> createStudent(
            @Valid @RequestBody StudentCreateRequest request
    ) {
        return ResponseEntity.ok(studentService.create(request));
    }

    @Operation(
            summary = "Отримати всіх студентів",
            description = "Повертає список усіх студентів, зареєстрованих у системі."
    )

    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAllStudents() {
        return ResponseEntity.ok(studentService.findAll());
    }

    @Operation(
            summary = "Отримати студента за ID",
            description = "Повертає інформацію про студента за його ідентифікатором."
    )

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudent(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.findById(id));
    }

    @Operation(
            summary = "Оновити студента",
            description = "Оновлює інформацію про студента за його ID."
    )

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentUpdateRequest request
    ) {
        return ResponseEntity.ok(studentService.update(id, request));
    }

    @Operation(
            summary = "Видалити студента",
            description = "Видаляє студента з системи за його ID."
    )

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.ok("Student deleted");
    }

    @Operation(
            summary = "Отримати курси студента",
            description = "Повертає список курсів, на які записаний студент."
    )

    @GetMapping("/{id}/courses")
    public ResponseEntity<CourseResponse> getStudentCourses(@PathVariable Long id) {
        CourseResponse course = new CourseResponse(
                1L,
                "Java Basics",
                "Basic Java course",
                40
        );

        return ResponseEntity.ok(course);
    }
}