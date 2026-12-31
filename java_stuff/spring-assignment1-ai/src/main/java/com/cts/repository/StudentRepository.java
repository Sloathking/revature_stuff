package com.cts.repository;

import com.cts.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepository {

    private final List<Student> students = new ArrayList<>();
    private long nextId = 1;

    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    public Optional<Student> findById(Long id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst();
    }

    public Optional<Student> findByEmailIgnoreCase(String email) {
        return students.stream()
                .filter(student -> student.getEmail() != null
                        && student.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public Student save(Student student) {
        student.setId(nextId++);
        students.add(student);
        return student;
    }

    public boolean deleteById(Long id) {
        return students.removeIf(student -> student.getId().equals(id));
    }

    public void clear() {
        students.clear();
        nextId = 1;
    }
}
