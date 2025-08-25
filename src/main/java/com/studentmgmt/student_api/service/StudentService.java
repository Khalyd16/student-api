package com.studentmgmt.student_api.service;

import com.studentmgmt.student_api.dto.StudentDTO;
import com.studentmgmt.student_api.model.Student;
import com.studentmgmt.student_api.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Convert Entity to DTO
    private StudentDTO mapToDTO(Student student) {
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        return dto;
    }

    // Convert DTO to Entity
    private Student mapToEntity(StudentDTO dto) {
        Student student = new Student();
        student.setId(dto.getId()); // add this line to support updates
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        return student;
    }

    // Get all students
    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Get one by ID
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return mapToDTO(student);
    }

    // Create new
    public StudentDTO createStudent(StudentDTO dto) {
        Student student = mapToEntity(dto);
        Student saved = studentRepository.save(student);
        return mapToDTO(saved);
    }

    // Update existing
    public StudentDTO updateStudent(Long id, StudentDTO dto) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        Student updated = studentRepository.save(existing);
        return mapToDTO(updated);
    }

    // Delete
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
