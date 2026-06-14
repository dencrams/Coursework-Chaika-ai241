package ua.opnu.labwork4.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork4.dto.course.CourseCreateRequest;
import ua.opnu.labwork4.dto.course.CourseResponse;
import ua.opnu.labwork4.dto.course.CourseUpdateRequest;
import ua.opnu.labwork4.entity.Course;
import ua.opnu.labwork4.exception.BusinessRuleException;
import ua.opnu.labwork4.exception.ResourceNotFoundException;
import ua.opnu.labwork4.repository.CourseRepository;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public CourseResponse create(CourseCreateRequest request) {
        if (request.durationHours() <= 0) {
            throw new BusinessRuleException("Course duration must be greater than 0");
        }

        Course course = new Course();
        course.setTitle(request.title());
        course.setDescription(request.description());
        course.setDurationHours(request.durationHours());

        Course savedCourse = courseRepository.save(course);

        return toResponse(savedCourse);
    }

    public List<CourseResponse> findAll() {
        return courseRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public CourseResponse findById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found with id: " + id)
                );

        return toResponse(course);
    }

    public CourseResponse update(Long id, CourseUpdateRequest request) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found with id: " + id)
                );

        if (request.durationHours() <= 0) {
            throw new BusinessRuleException("Course duration must be greater than 0");
        }

        course.setTitle(request.title());
        course.setDescription(request.description());
        course.setDurationHours(request.durationHours());

        Course updatedCourse = courseRepository.save(course);

        return toResponse(updatedCourse);
    }

    public void delete(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found with id: " + id)
                );

        if (!course.getEnrollments().isEmpty()) {
            throw new BusinessRuleException("Cannot delete course with enrollments");
        }

        courseRepository.delete(course);
    }

    private CourseResponse toResponse(Course course) {
        return new CourseResponse(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getDurationHours()
        );
    }
}