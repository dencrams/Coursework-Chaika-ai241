package ua.opnu.labwork4.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork4.dto.instructor.InstructorCreateRequest;
import ua.opnu.labwork4.dto.instructor.InstructorResponse;
import ua.opnu.labwork4.dto.instructor.InstructorUpdateRequest;
import ua.opnu.labwork4.entity.Instructor;
import ua.opnu.labwork4.exception.BusinessRuleException;
import ua.opnu.labwork4.exception.DuplicateEmailException;
import ua.opnu.labwork4.exception.ResourceNotFoundException;
import ua.opnu.labwork4.repository.InstructorRepository;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    public InstructorResponse create(InstructorCreateRequest request) {
        if (instructorRepository.existsByEmail(request.email())) {
            throw new DuplicateEmailException("Instructor email already exists");
        }

        Instructor instructor = new Instructor();
        instructor.setFirstName(request.firstName());
        instructor.setLastName(request.lastName());
        instructor.setEmail(request.email());
        instructor.setSpecialization(request.specialization());

        Instructor savedInstructor = instructorRepository.save(instructor);

        return toResponse(savedInstructor);
    }

    public List<InstructorResponse> findAll() {
        return instructorRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public InstructorResponse findById(Long id) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Instructor not found with id: " + id)
                );

        return toResponse(instructor);
    }

    public InstructorResponse update(Long id, InstructorUpdateRequest request) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Instructor not found with id: " + id)
                );

        instructor.setFirstName(request.firstName());
        instructor.setLastName(request.lastName());
        instructor.setEmail(request.email());
        instructor.setSpecialization(request.specialization());

        Instructor updatedInstructor = instructorRepository.save(instructor);

        return toResponse(updatedInstructor);
    }

    public void delete(Long id) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Instructor not found with id: " + id)
                );

        if (!instructor.getCourses().isEmpty()) {
            throw new BusinessRuleException("Cannot delete instructor with courses");
        }

        instructorRepository.delete(instructor);
    }

    private InstructorResponse toResponse(Instructor instructor) {
        return new InstructorResponse(
                instructor.getId(),
                instructor.getFirstName(),
                instructor.getLastName(),
                instructor.getEmail(),
                instructor.getSpecialization()
        );
    }
}