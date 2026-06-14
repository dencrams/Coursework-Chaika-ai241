package ua.opnu.labwork4.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AnalyticsController {

    @GetMapping("/analytics/courses/count")
    public ResponseEntity<String> coursesCount() {
        return ResponseEntity.ok("GET /analytics/courses/count OK");
    }

    @GetMapping("/analytics/students/count")
    public ResponseEntity<String> studentsCount() {
        return ResponseEntity.ok("GET /analytics/students/count OK");
    }

    @GetMapping("/analytics/enrollments/active")
    public ResponseEntity<String> activeEnrollments() {
        return ResponseEntity.ok("GET /analytics/enrollments/active OK");
    }

    @GetMapping("/analytics/courses/by-category")
    public ResponseEntity<String> coursesByCategory() {
        return ResponseEntity.ok("GET /analytics/courses/by-category OK");
    }

    @GetMapping("/analytics/instructors/workload")
    public ResponseEntity<String> instructorsWorkload() {
        return ResponseEntity.ok("GET /analytics/instructors/workload OK");
    }
}