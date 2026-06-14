package ua.opnu.labwork4.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork4.dto.student.StudentCreateRequest;
import ua.opnu.labwork4.dto.student.StudentResponse;
import ua.opnu.labwork4.dto.student.StudentUpdateRequest;
import ua.opnu.labwork4.entity.Student;
import ua.opnu.labwork4.exception.BusinessRuleException;
import ua.opnu.labwork4.exception.DuplicateEmailException;
import ua.opnu.labwork4.exception.ResourceNotFoundException;
import ua.opnu.labwork4.repository.StudentRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentResponse create(StudentCreateRequest request) {
        if (studentRepository.existsByEmail(request.email())) {
            throw new DuplicateEmailException("Student email already exists");
        }

        Student student = new Student();
        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email());
        student.setRegistrationDate(LocalDate.now());

        Student savedStudent = studentRepository.save(student);

        return toResponse(savedStudent);
    }

    public List<StudentResponse> findAll() {
        return studentRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public StudentResponse findById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id: " + id)
                );

        return toResponse(student);
    }

    public StudentResponse update(Long id, StudentUpdateRequest request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id: " + id)
                );

        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email());

        Student updatedStudent = studentRepository.save(student);

        return toResponse(updatedStudent);
    }

    public void delete(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id: " + id)
                );

        if (!student.getEnrollments().isEmpty()) {
            throw new BusinessRuleException("Cannot delete student with enrollments");
        }

        studentRepository.delete(student);
    }

    private StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getRegistrationDate()
        );
    }
}