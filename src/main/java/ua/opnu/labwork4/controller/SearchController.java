package ua.opnu.labwork4.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;

@RestController
public class SearchController {

    @Operation(
            summary = "Пошук студентів",
            description = "Виконує пошук студентів за заданими критеріями."
    )

    @GetMapping("/search/courses")
    public ResponseEntity<String> searchCourses(
            @RequestParam String query
    ) {
        return ResponseEntity.ok("GET /search/courses OK");
    }

    @Operation(
            summary = "Пошук курсів",
            description = "Виконує пошук курсів за заданими критеріями."
    )

    @GetMapping("/search/students")
    public ResponseEntity<String> searchStudents(
            @RequestParam String query
    ) {
        return ResponseEntity.ok("GET /search/students OK");
    }

    @Operation(
            summary = "Пошук викладачів",
            description = "Виконує пошук викладачів за заданими критеріями."
    )

    @GetMapping("/search/instructors")
    public ResponseEntity<String> searchInstructors(
            @RequestParam String query
    ) {
        return ResponseEntity.ok("GET /search/instructors OK");
    }
}