package com.cts.service;

import com.cts.exception.DuplicateEmailException;
import com.cts.exception.StudentNotFoundException;
import com.cts.model.Student;
import com.cts.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(Student student) {
        if (studentRepository.findByEmailIgnoreCase(student.getEmail()).isPresent()) {
            throw new DuplicateEmailException(student.getEmail());
        }
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public void deleteStudent(Long id) {
        boolean deleted = studentRepository.deleteById(id);
        if (!deleted) {
            throw new StudentNotFoundException(id);
        }
    }
}
