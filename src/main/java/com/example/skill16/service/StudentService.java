package com.example.skill16.service;

import com.example.skill16.model.Student;
import com.example.skill16.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    // ✅ MUST MATCH: service.save()
    public Student save(Student s) {
        return repo.save(s);
    }

    // ✅ MUST MATCH: service.getAll()
    public List<Student> getAll() {
        return repo.findAll();
    }

    // ✅ MUST MATCH: service.getById()
    public Student getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    // ✅ MUST MATCH: service.update()
    public Student update(Long id, Student s) {
        Student existing = getById(id);
        existing.setName(s.getName());
        existing.setEmail(s.getEmail());
        existing.setCourse(s.getCourse());
        return repo.save(existing);
    }

    // ✅ MUST MATCH: service.delete()
    public void delete(Long id) {
        repo.deleteById(id);
    }
}