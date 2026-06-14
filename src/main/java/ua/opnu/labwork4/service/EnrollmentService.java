package ua.opnu.labwork4.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork4.dto.enrollment.EnrollmentCreateRequest;
import ua.opnu.labwork4.dto.enrollment.EnrollmentResponse;
import ua.opnu.labwork4.dto.enrollment.EnrollmentUpdateRequest;
import ua.opnu.labwork4.entity.Course;
import ua.opnu.labwork4.entity.Enrollment;
import ua.opnu.labwork4.entity.EnrollmentStatus;
import ua.opnu.labwork4.entity.Student;
import ua.opnu.labwork4.exception.BusinessRuleException;
import ua.opnu.labwork4.exception.ResourceNotFoundException;
import ua.opnu.labwork4.repository.CourseRepository;
import ua.opnu.labwork4.repository.EnrollmentRepository;
import ua.opnu.labwork4.repository.StudentRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            StudentRepository studentRepository,
            CourseRepository courseRepository
    ) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public EnrollmentResponse create(EnrollmentCreateRequest request) {

        if (request.progressPercent() < 0 || request.progressPercent() > 100) {
            throw new BusinessRuleException("Progress must be between 0 and 100");
        }

        Student student = studentRepository.findById(request.studentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id: " + request.studentId())
                );

        Course course = courseRepository.findById(request.courseId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found with id: " + request.courseId())
                );

        boolean activeEnrollmentExists =
                enrollmentRepository.existsByStudentIdAndCourseIdAndStatus(
                        request.studentId(),
                        request.courseId(),
                        EnrollmentStatus.ACTIVE
                );

        if (activeEnrollmentExists) {
            throw new BusinessRuleException("Student is already actively enrolled in this course");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setEnrollmentDate(LocalDate.now());
        enrollment.setProgressPercent(request.progressPercent());
        enrollment.setStatus(EnrollmentStatus.ACTIVE);
        enrollment.setStudent(student);
        enrollment.setCourse(course);

        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);

        return toResponse(savedEnrollment);
    }

    public List<EnrollmentResponse> findAll() {
        return enrollmentRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public EnrollmentResponse findById(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Enrollment not found with id: " + id)
                );

        return toResponse(enrollment);
    }

    public EnrollmentResponse update(Long id, EnrollmentUpdateRequest request) {

        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Enrollment not found with id: " + id)
                );

        if (request.progressPercent() < 0 || request.progressPercent() > 100) {
            throw new BusinessRuleException("Progress must be between 0 and 100");
        }

        enrollment.setProgressPercent(request.progressPercent());

        if (request.progressPercent() == 100) {
            enrollment.setStatus(EnrollmentStatus.COMPLETED);
        }

        Enrollment updatedEnrollment = enrollmentRepository.save(enrollment);

        return toResponse(updatedEnrollment);
    }

    public void delete(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Enrollment not found with id: " + id)
                );

        enrollmentRepository.delete(enrollment);
    }

    private EnrollmentResponse toResponse(Enrollment enrollment) {
        return new EnrollmentResponse(
                enrollment.getId(),
                enrollment.getEnrollmentDate(),
                enrollment.getProgressPercent(),
                enrollment.getStatus()
        );
    }
}