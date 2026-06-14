package ua.opnu.labwork4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.opnu.labwork4.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}